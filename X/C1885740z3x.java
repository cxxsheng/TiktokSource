package X;

import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.SimpleThreadFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.cache.common.CacheKey;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.cache.InstrumentedMemoryCache;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import java.util.concurrent.Executor;

/* renamed from: X.0z3x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885740z3x {
    public static final Executor LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor(new SimpleThreadFactory("fresco_download_image"));

    public static boolean LIZIZ(Uri uri) {
        if (uri == null) {
            return false;
        }
        return ImagePipelineFactory.getInstance().getMainFileCache().hasKey(DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null));
    }

    public static ImageRequest[] LIZ(ImageModel imageModel) {
        if (imageModel != null && imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
            ArrayList arrayList = new ArrayList();
            C1885690z3s c1885690z3s = new C1885690z3s();
            for (String str : imageModel.getUrls()) {
                if (!StringUtils.isEmpty(str)) {
                    ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                    c1885690z3s.LIZIZ++;
                    imageRequestBuilderNewBuilderWithSource.setRequestListener(c1885690z3s);
                    arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                }
            }
            if (arrayList.size() == 0) {
                return new ImageRequest[0];
            }
            return (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
        }
        return new ImageRequest[0];
    }

    public static void LIZJ(String str, final C1604790rko c1604790rko) {
        if (str == null || str.isEmpty() || LIZIZ(Uri.parse(str))) {
            return;
        }
        ImageRequest imageRequestFromUri = ImageRequest.fromUri(str);
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequestFromUri, null);
        InstrumentedMemoryCache<CacheKey, PooledByteBuffer> encodedMemoryCache = ImagePipelineFactory.getInstance().getEncodedMemoryCache();
        if (encodedMemoryCache.get(encodedCacheKey) != null) {
            encodedMemoryCache.removeAll(new InterfaceC1885200z35() { // from class: X.0z3z
                @Override // X.InterfaceC1885200z35
                public final boolean apply(Object obj) {
                    CacheKey cacheKey = (CacheKey) obj;
                    return cacheKey.getUriString().equals(cacheKey.getUriString());
                }
            });
        }
        ImagePipelineFactory.getInstance().getImagePipeline().prefetchToDiskCache(imageRequestFromUri, null).subscribe(new BaseDataSubscriber<Void>() { // from class: X.0rkq
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<Void> dataSource) {
                InterfaceC1604800rkp interfaceC1604800rkp = c1604790rko;
                if (interfaceC1604800rkp != null) {
                    C1604790rko c1604790rko2 = (C1604790rko) interfaceC1604800rkp;
                    C1604760rkl c1604760rkl = c1604790rko2.LIZJ;
                    if (!c1604760rkl.b) {
                        c1604760rkl.b = true;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("download image failed, model=");
                        sb.append(c1604790rko2.LIZIZ);
                        ALogger.e("ImageDownloader", StringBuilderCache.release(sb));
                        QmiHandler.removeMessages2(c1604790rko2.LIZJ.c, 1);
                        c1604790rko2.LIZJ.c.sendEmptyMessage(3);
                    }
                }
            }

            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onNewResultImpl(DataSource<Void> dataSource) {
                InterfaceC1604800rkp interfaceC1604800rkp = c1604790rko;
                if (interfaceC1604800rkp != null) {
                    C1604790rko c1604790rko2 = (C1604790rko) interfaceC1604800rkp;
                    C1604760rkl c1604760rkl = c1604790rko2.LIZJ;
                    if (!c1604760rkl.b) {
                        int i = c1604760rkl.a + 1;
                        c1604760rkl.a = i;
                        if (i == c1604790rko2.LIZ.size()) {
                            QmiHandler.removeMessages2(c1604790rko2.LIZJ.c, 1);
                            c1604790rko2.LIZJ.c.sendEmptyMessage(2);
                        }
                    }
                }
            }
        }, LIZ);
    }
}
