package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.executors.UiThreadImmediateExecutorService;
import com.facebook.common.references.CloseableReference;
import com.facebook.datasource.BaseDataSubscriber;
import com.facebook.datasource.DataSource;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.album.utils.AlbumBitmapProcessors;
import com.ss.android.ugc.aweme.property.AlbumImportConfig;
import com.ss.android.ugc.aweme.property.EditBasicUEI;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0yu4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879610yu4 {
    public static final C1879610yu4 LIZ = new C1879610yu4();

    /* JADX WARN: Multi-variable type inference failed */
    public final Bitmap LIZ(String fileUriPath) {
        Intrinsics.checkNotNullParameter(fileUriPath, "fileUriPath");
        DataSource<CloseableReference<CloseableImage>> dataSourceFetchDecodedImage = Fresco.getImagePipeline().fetchDecodedImage(ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(fileUriPath)).build(), this);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        C418110GKw c418110GKw = C418110GKw.LIZIZ;
        C1G59.LJIILIIL(c418110GKw, "fetchDecodedBitmap start");
        boolean z = true;
        final CountDownLatch countDownLatch = new CountDownLatch(1);
        dataSourceFetchDecodedImage.subscribe(new BaseDataSubscriber<CloseableReference<CloseableImage>>() { // from class: X.0yqk
            @Override // com.facebook.datasource.BaseDataSubscriber
            public final void onFailureImpl(DataSource<CloseableReference<CloseableImage>> dataSource) {
                countDownLatch.countDown();
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:30:0x00fc  */
            @Override // com.facebook.datasource.BaseDataSubscriber
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onNewResultImpl(com.facebook.datasource.DataSource<com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage>> r15) {
                /*
                    Method dump skipped, instructions count: 322
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1877550yqk.onNewResultImpl(com.facebook.datasource.DataSource):void");
            }
        }, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newCachedThreadPool());
        countDownLatch.await();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchDecodedBitmap bitmap fetch success: ");
        if (objectRef.element == 0) {
            z = false;
        }
        sb.append(z);
        C1G59.LJIILIIL(c418110GKw, StringBuilderCache.release(sb));
        return (Bitmap) objectRef.element;
    }

    public static void LIZJ(boolean z, int i, int i2, String fileUriPath, BaseDataSubscriber baseDataSubscriber) {
        String str;
        Intrinsics.checkNotNullParameter(fileUriPath, "fileUriPath");
        if (z) {
            str = "video/";
        } else {
            str = "image/";
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(fileUriPath));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        imageRequestBuilderNewBuilderWithSource.setMimeType(str);
        imageRequestBuilderNewBuilderWithSource.setLoadThumbnailOnly(FileAdapterUtils.LJIL());
        imageRequestBuilderNewBuilderWithSource.setPostprocessor(new C1776430wDe(new C1775860wCj(null)));
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(C673410QMu.LIZIZ(i, i2, z));
        Fresco.getImagePipeline().prefetchToBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null).subscribe(baseDataSubscriber, UiThreadImmediateExecutorService.getInstance());
    }

    public static Bitmap LIZIZ(int i, String fileUriPath, int i2, int i3, boolean z, String str) {
        Intrinsics.checkNotNullParameter(fileUriPath, "fileUriPath");
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(fileUriPath));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        if (!EditBasicUEI.LIZ()) {
            imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        }
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(C673410QMu.LIZIZ(i, i2, z));
        imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE);
        if (!TextUtils.isEmpty(str) && i3 > 0) {
            Set setLIZ = AlbumImportConfig.LIZ();
            if (str == null) {
                str = "";
            }
            if (setLIZ.contains(str)) {
                imageRequestBuilderNewBuilderWithSource.setRotationOptions(RotationOptions.forceRotation(0));
                imageRequestBuilderNewBuilderWithSource.setPostprocessor(AlbumBitmapProcessors.LIZ(i3));
            }
        }
        CloseableReference closeableReference = (CloseableReference) C1880780yvx.LIZIZ(Fresco.getImagePipeline().fetchImageFromBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null));
        if (closeableReference == null || closeableReference.get() == null || !(closeableReference.get() instanceof CloseableBitmap)) {
            return null;
        }
        C1879660yu9.LIZ("Tarot", "fetchDecodedBitmapCache hit bitmap cache");
        Object obj = closeableReference.get();
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.facebook.imagepipeline.image.CloseableBitmap");
        Bitmap underlyingBitmap = ((CloseableBitmap) obj).getUnderlyingBitmap();
        return underlyingBitmap.copy(Bitmap.Config.ARGB_8888, underlyingBitmap.isMutable());
    }
}
