package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.RotationOptions;
import com.facebook.imagepipeline.core.ImagePipeline;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.io.File;
import java.util.HashMap;

/* renamed from: X.0z4D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1885900z4D implements InterfaceC1214770hbk {
    @Override // X.InterfaceC1214770hbk
    public final void LJIIIZ() {
        Fresco.getImagePipeline().clearDiskCaches();
    }

    @Override // X.InterfaceC1214770hbk
    public final void LJIILL() {
        Fresco.getImagePipeline().clearMemoryCaches();
    }

    @Override // X.InterfaceC1214770hbk
    public final void LJFF() {
        Fresco.getImagePipeline().getBitmapMemoryCache().removeAll(new InterfaceC1885200z35<CacheKey>() { // from class: X.0z4E
            @Override // X.InterfaceC1885200z35
            public final /* bridge */ /* synthetic */ boolean apply(CacheKey cacheKey) {
                return true;
            }
        });
    }

    @Override // X.InterfaceC1214770hbk
    public final void LIZLLL(Uri uri) {
        Fresco.getImagePipeline().evictFromCache(uri);
    }

    @Override // X.InterfaceC1214770hbk
    public final void LIZ(Uri uri) {
        if (uri == null) {
            return;
        }
        try {
            if (TextUtils.isEmpty("hotspot_image_cache")) {
                LIZLLL(uri);
                return;
            }
            ImagePipeline imagePipeline = Fresco.getImagePipeline();
            if (imagePipeline == null) {
                return;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(uri);
            imageRequestBuilderNewBuilderWithSource.setCustomCacheName("hotspot_image_cache");
            imagePipeline.evictFromDiskCache(imageRequestBuilderNewBuilderWithSource.build());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lig21.loa.FrescoCache", "evictFromCache", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1214770hbk
    public final File LJII(Uri uri) {
        File file;
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null);
        BinaryResource resource = Fresco.getImagePipelineFactory().getMainFileCache().getResource(encodedCacheKey);
        if (resource == null) {
            resource = Fresco.getImagePipelineFactory().getSmallImageFileCache().getResource(encodedCacheKey);
        }
        if (!(resource instanceof FileBinaryResource) || (file = ((FileBinaryResource) resource).getFile()) == null || !file.exists()) {
            return null;
        }
        return file;
    }

    @Override // X.InterfaceC1214770hbk
    public final boolean LJIIIIZZ(Uri uri) {
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null);
        if (!ImagePipelineFactory.getInstance().getMainFileCache().hasKey(encodedCacheKey) && !ImagePipelineFactory.getInstance().getSmallImageFileCache().hasKey(encodedCacheKey)) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC1214770hbk
    public final Bitmap LIZJ(Uri uri) {
        CacheKey c1888460z8L;
        if (C1891750zDe.LIZLLL()) {
            c1888460z8L = DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(ImageRequest.fromUri(uri), null);
        } else {
            c1888460z8L = new C1888460z8L(uri.toString(), null, RotationOptions.autoRotate(), ImageDecodeOptions.defaults(), null, null, null);
        }
        CloseableReference<CloseableImage> closeableReference = Fresco.getImagePipelineFactory().getBitmapMemoryCache().get(c1888460z8L);
        if (closeableReference == null) {
            return null;
        }
        return ((CloseableBitmap) closeableReference.get()).getUnderlyingBitmap();
    }

    @Override // X.InterfaceC1214770hbk
    public final void LJ(Bitmap bitmap, Uri uri) {
        Fresco.getImagePipelineFactory().getBitmapMemoryCache().cache(DefaultCacheKeyFactory.getInstance().getBitmapCacheKey(ImageRequest.fromUri(uri), null), CloseableReference.of(new CloseableStaticBitmap(bitmap, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0)));
    }

    @Override // X.InterfaceC1214770hbk
    public final boolean LJI(Uri uri, String str) {
        FileCache fileCache;
        if (uri == null) {
            return false;
        }
        if (TextUtils.isEmpty(str)) {
            return LJIIIIZZ(uri);
        }
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null);
        HashMap<String, FileCache> customImageFileCacheMap = Fresco.getImagePipelineFactory().getCustomImageFileCacheMap();
        if (customImageFileCacheMap == null || !customImageFileCacheMap.containsKey(str) || (fileCache = customImageFileCacheMap.get(str)) == null) {
            return false;
        }
        return fileCache.hasKey(encodedCacheKey);
    }

    @Override // X.InterfaceC1214770hbk
    public final File LIZIZ(Uri uri, String str) {
        FileCache fileCache;
        File file;
        if (uri == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return LJII(uri);
        }
        CacheKey encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(ImageRequest.fromUri(uri), null);
        HashMap<String, FileCache> customImageFileCacheMap = Fresco.getImagePipelineFactory().getCustomImageFileCacheMap();
        if (customImageFileCacheMap == null || !customImageFileCacheMap.containsKey(str) || (fileCache = customImageFileCacheMap.get(str)) == null) {
            return null;
        }
        BinaryResource resource = fileCache.getResource(encodedCacheKey);
        if (!(resource instanceof FileBinaryResource) || (file = ((FileBinaryResource) resource).getFile()) == null || !file.exists()) {
            return null;
        }
        return file;
    }
}
