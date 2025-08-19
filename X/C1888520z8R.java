package X;

import android.content.ContentResolver;
import android.database.Cursor;
import android.graphics.Bitmap;
import android.media.MediaMetadataRetriever;
import android.media.ThumbnailUtils;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.os.ParcelFileDescriptor;
import android.provider.DocumentsContract;
import android.provider.MediaStore;
import android.util.Size;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.binaryresource.BinaryResource;
import com.facebook.binaryresource.FileBinaryResource;
import com.facebook.cache.common.CacheKey;
import com.facebook.cache.disk.FileCache;
import com.facebook.common.internal.ImmutableMap;
import com.facebook.common.internal.Preconditions;
import com.facebook.common.logging.FLog;
import com.facebook.common.references.CloseableReference;
import com.facebook.common.util.UriUtil;
import com.facebook.imagepipeline.bitmaps.SimpleBitmapReleaser;
import com.facebook.imagepipeline.cache.DefaultCacheKeyFactory;
import com.facebook.imagepipeline.core.ImagePipelineConfig;
import com.facebook.imagepipeline.core.ImagePipelineFactory;
import com.facebook.imagepipeline.image.CloseableImage;
import com.facebook.imagepipeline.image.CloseableStaticBitmap;
import com.facebook.imagepipeline.image.ImmutableQualityInfo;
import com.facebook.imagepipeline.producers.Consumer;
import com.facebook.imagepipeline.producers.ProducerContext;
import com.facebook.imagepipeline.producers.ProducerListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.Executor;

/* renamed from: X.0z8R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1888520z8R implements InterfaceC1887230z6M<CloseableReference<CloseableImage>> {
    public final Executor LIZ;
    public final Executor LIZIZ;
    public final ContentResolver LIZJ;

    public boolean useNewProducer() {
        if (!ImagePipelineFactory.getInstance().isNewLocalVideoThumbnailOptEnabled() && !ImagePipelineConfig.getInstance().isNewLocalVideoThumbnailOptEnabled()) {
            return false;
        }
        return true;
    }

    public static int LIZ(ImageRequest imageRequest) {
        if (imageRequest.getPreferredWidth() <= 96 && imageRequest.getPreferredHeight() <= 96) {
            return 3;
        }
        return 1;
    }

    public final String LIZIZ(ImageRequest imageRequest) {
        String str;
        String[] strArr;
        Uri sourceUri = imageRequest.getSourceUri();
        if (UriUtil.isLocalFileUri(sourceUri)) {
            return imageRequest.getSourceFile().getPath();
        }
        if (UriUtil.isLocalContentUri(sourceUri)) {
            if ("com.android.providers.media.documents".equals(sourceUri.getAuthority())) {
                String documentId = DocumentsContract.getDocumentId(sourceUri);
                sourceUri = MediaStore.Video.Media.EXTERNAL_CONTENT_URI;
                strArr = new String[]{documentId.split(Constants.COLON_SEPARATOR)[1]};
                str = "_id=?";
            } else {
                str = null;
                strArr = null;
            }
            Cursor cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query(this.LIZJ, sourceUri, new String[]{"_data"}, str, strArr, null);
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
                try {
                    if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.moveToFirst()) {
                        return cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getString(cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.getColumnIndexOrThrow("_data"));
                    }
                } finally {
                    cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query.close();
                }
            }
            if (cursorCom_ss_android_ugc_aweme_lancet_FileLancet_query_com_bytedance_alliance_lancet_AllianceProcessIsolateLancet_query != null) {
            }
        }
        return null;
    }

    public Bitmap getCachedBitmapFromFile(ImageRequest imageRequest) {
        CacheKey encodedCacheKey;
        BinaryResource resource;
        File file;
        try {
            if (imageRequest.isResizedImageDiskCacheActuallyEnabled()) {
                encodedCacheKey = DefaultCacheKeyFactory.getInstance().getResizedImageCacheKey(imageRequest, null);
            } else {
                encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest, null);
            }
            if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.CUSTOM) {
                FileCache fileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequest.getCustomCacheName());
                if (fileCache != null) {
                    resource = fileCache.getResource(encodedCacheKey);
                } else {
                    resource = null;
                }
            } else if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.SMALL) {
                resource = ImagePipelineFactory.getInstance().getSmallImageFileCache().getResource(encodedCacheKey);
            } else {
                resource = ImagePipelineFactory.getInstance().getMainFileCache().getResource(encodedCacheKey);
            }
            if ((resource instanceof FileBinaryResource) && (file = ((FileBinaryResource) resource).getFile()) != null && file.exists()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_decodeFile(file.getAbsolutePath());
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getCachedBitmapFromFile ");
            sb.append(e);
            FLog.e("VideoThumbnailProducer", StringBuilderCache.release(sb));
        }
        return null;
    }

    public CloseableReference<CloseableImage> getResultOld(ImageRequest imageRequest) throws IOException {
        String strLIZIZ = LIZIZ(imageRequest);
        if (strLIZIZ == null) {
            return null;
        }
        Bitmap cachedBitmapFromFile = getCachedBitmapFromFile(imageRequest);
        if (Build.VERSION.SDK_INT >= 29 && !Environment.isExternalStorageLegacy() && UriUtil.isLocalContentUri(imageRequest.getSourceUri())) {
            cachedBitmapFromFile = this.LIZJ.loadThumbnail(imageRequest.getSourceUri(), new Size(imageRequest.getPreferredWidth(), imageRequest.getPreferredHeight()), null);
        }
        if (cachedBitmapFromFile == null) {
            cachedBitmapFromFile = ThumbnailUtils.createVideoThumbnail(strLIZIZ, LIZ(imageRequest));
            if (cachedBitmapFromFile == null) {
                return null;
            }
            if (imageRequest.isResizedImageDiskCacheActuallyEnabled() && cachedBitmapFromFile.getHeight() != 0 && imageRequest.getResizeOptions().height != 0) {
                float width = cachedBitmapFromFile.getWidth() / cachedBitmapFromFile.getHeight();
                int i = imageRequest.getResizeOptions().width;
                int i2 = imageRequest.getResizeOptions().height;
                float f = i;
                float f2 = i2;
                if (f / f2 > width) {
                    i2 = (int) (f / width);
                } else {
                    i = (int) (f2 * width);
                }
                cachedBitmapFromFile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(cachedBitmapFromFile, i, i2, true);
            }
            cacheBitmapToFile(imageRequest, cachedBitmapFromFile);
        }
        return CloseableReference.of(new CloseableStaticBitmap(cachedBitmapFromFile, SimpleBitmapReleaser.getInstance(), ImmutableQualityInfo.FULL_QUALITY, 0));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x00b6 A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.facebook.common.references.CloseableReference<com.facebook.imagepipeline.image.CloseableImage> getResultNew(final com.facebook.imagepipeline.request.ImageRequest r11) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 376
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1888520z8R.getResultNew(com.facebook.imagepipeline.request.ImageRequest):com.facebook.common.references.CloseableReference");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0z7o, java.lang.Runnable] */
    @Override // X.InterfaceC1887230z6M
    public void produceResults(final Consumer<CloseableReference<CloseableImage>> consumer, ProducerContext producerContext) {
        final ProducerListener listener = producerContext.getListener();
        final String id = producerContext.getId();
        final ImageRequest imageRequest = producerContext.getImageRequest();
        final ?? r1 = new AbstractC1888120z7n<CloseableReference<CloseableImage>>(consumer, listener, id) { // from class: X.0z7o
            public CallbackRunnable _d_p;

            @Override // X.AbstractRunnableC1238520iE3
            public final Object LIZIZ() {
                if (this.i.useNewProducer()) {
                    return this.i.getResultNew(imageRequest);
                }
                return this.i.getResultOld(imageRequest);
            }

            @Override // X.AbstractRunnableC1238520iE3
            public final void LIZ(Object obj) {
                CloseableReference.closeSafely((CloseableReference<?>) obj);
            }

            @Override // X.AbstractC1888120z7n, X.AbstractRunnableC1238520iE3
            public final void LIZLLL(Exception exc) {
                super.LIZLLL(exc);
                listener.onUltimateProducerReached(id, "VideoThumbnailProducer", false);
            }

            @Override // X.AbstractC1888120z7n
            public final Map LJI(CloseableReference<CloseableImage> closeableReference) {
                boolean z;
                if (closeableReference != null) {
                    z = true;
                } else {
                    z = false;
                }
                return ImmutableMap.of("createdThumbnail", String.valueOf(z));
            }

            @Override // X.AbstractC1888120z7n, X.AbstractRunnableC1238520iE3
            public final void LJ(Object obj) {
                boolean z;
                super.LJ(obj);
                ProducerListener producerListener = listener;
                String str = id;
                if (obj != null) {
                    z = true;
                } else {
                    z = false;
                }
                producerListener.onUltimateProducerReached(str, "VideoThumbnailProducer", z);
            }
        };
        producerContext.addCallbacks(new C1887250z6O() { // from class: X.0z7t
            @Override // X.InterfaceC1885640z3n
            public void onCancellationRequested() {
                r1.cancel();
            }
        });
        this.LIZ.execute(r1);
    }

    public void cacheBitmapToFile(ImageRequest imageRequest, final Bitmap bitmap) {
        CacheKey encodedCacheKey;
        FileCache mainFileCache;
        try {
            final boolean zIsResizedImageDiskCacheActuallyEnabled = imageRequest.isResizedImageDiskCacheActuallyEnabled();
            if (zIsResizedImageDiskCacheActuallyEnabled) {
                encodedCacheKey = DefaultCacheKeyFactory.getInstance().getResizedImageCacheKey(imageRequest, null);
            } else {
                encodedCacheKey = DefaultCacheKeyFactory.getInstance().getEncodedCacheKey(imageRequest, null);
            }
            if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.CUSTOM) {
                mainFileCache = ImagePipelineFactory.getInstance().getCustomImageFileCacheMap().get(imageRequest.getCustomCacheName());
            } else if (imageRequest.getCacheChoice() == ImageRequest.CacheChoice.SMALL) {
                mainFileCache = ImagePipelineFactory.getInstance().getSmallImageFileCache();
            } else {
                mainFileCache = ImagePipelineFactory.getInstance().getMainFileCache();
            }
            if (mainFileCache != null) {
                mainFileCache.insert(encodedCacheKey, new InterfaceC1891090zCa() { // from class: X.0z8W
                    @Override // X.InterfaceC1891090zCa
                    public void write(OutputStream outputStream) {
                        Bitmap.CompressFormat compressFormat;
                        int i;
                        if (zIsResizedImageDiskCacheActuallyEnabled) {
                            compressFormat = Bitmap.CompressFormat.JPEG;
                            i = 85;
                        } else {
                            compressFormat = Bitmap.CompressFormat.PNG;
                            i = 100;
                        }
                        bitmap.compress(compressFormat, i, outputStream);
                    }
                });
            }
        } catch (Exception e) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cacheBitmapToFile ");
            sb.append(e);
            FLog.e("VideoThumbnailProducer", StringBuilderCache.release(sb));
        }
    }

    public C1888520z8R(Executor executor, Executor executor2, ContentResolver contentResolver) {
        this.LIZ = executor;
        this.LIZIZ = executor2;
        this.LIZJ = contentResolver;
    }

    public void writeToDiskCache(ImageRequest imageRequest, Bitmap bitmap, String str) {
        if (imageRequest.isResizedImageDiskCacheActuallyEnabled() && bitmap.getHeight() != 0 && imageRequest.getResizeOptions().height != 0) {
            float width = bitmap.getWidth() / bitmap.getHeight();
            int i = imageRequest.getResizeOptions().width;
            int i2 = imageRequest.getResizeOptions().height;
            float f = i;
            float f2 = i2;
            if (f / f2 > width) {
                i2 = (int) (f / width);
            } else {
                i = (int) (f2 * width);
            }
            bitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(bitmap, i, i2, true);
        }
        FLog.d("VideoThumbnailProducer", str);
        cacheBitmapToFile(imageRequest, bitmap);
    }

    public static Bitmap fetchFirstFrameThumbnail(ContentResolver contentResolver, String str, ImageRequest imageRequest) {
        Bitmap frameAtTime;
        MediaMetadataRetriever mediaMetadataRetriever;
        if (Build.VERSION.SDK_INT >= 29) {
            File file = new File(str);
            Size size = new Size(imageRequest.getPreferredWidth(), imageRequest.getPreferredHeight());
            boolean zIsLocalVideoThumbOpt = C1889150z9S.isLocalVideoThumbOpt();
            if (zIsLocalVideoThumbOpt) {
                mediaMetadataRetriever = C1888560z8V.getRetriever();
            } else {
                mediaMetadataRetriever = new MediaMetadataRetriever();
            }
            try {
                mediaMetadataRetriever.setDataSource(file.getAbsolutePath());
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 18);
                Objects.requireNonNull(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                int i = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata);
                String strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata(mediaMetadataRetriever, 19);
                Objects.requireNonNull(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                int i2 = Integer.parseInt(strCom_ss_android_ugc_aweme_lancet_FileLancet_extractMetadata2);
                if (size.getWidth() > i && size.getHeight() > i2) {
                    frameAtTime = mediaMetadataRetriever.getFrameAtTime(0L, 2);
                    Objects.requireNonNull(frameAtTime);
                } else {
                    frameAtTime = mediaMetadataRetriever.getScaledFrameAtTime(0L, 2, size.getWidth(), size.getHeight());
                    Objects.requireNonNull(frameAtTime);
                }
            } catch (Throwable th) {
                try {
                    FLog.e("VideoThumbnailProducer", th, "fetchFirstFrameThumbnail 1", new Object[0]);
                    if (!zIsLocalVideoThumbOpt) {
                        C1888560z8V.release(mediaMetadataRetriever);
                    }
                } finally {
                    if (!zIsLocalVideoThumbOpt) {
                        C1888560z8V.release(mediaMetadataRetriever);
                    }
                }
            }
        } else {
            frameAtTime = null;
        }
        Uri sourceUri = imageRequest.getSourceUri();
        if (frameAtTime == null) {
            MediaMetadataRetriever mediaMetadataRetriever2 = new MediaMetadataRetriever();
            try {
                ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(sourceUri, "r");
                Preconditions.checkNotNull(parcelFileDescriptorOpenFileDescriptor);
                mediaMetadataRetriever2.setDataSource(parcelFileDescriptorOpenFileDescriptor.getFileDescriptor());
                frameAtTime = mediaMetadataRetriever2.getFrameAtTime(0L);
            } catch (Throwable th2) {
                try {
                    FLog.e("VideoThumbnailProducer", th2, "fetchFirstFrameThumbnail 2", new Object[0]);
                } finally {
                    if (C1889150z9S.isLocalVideoThumbOpt()) {
                        C1888560z8V.release(mediaMetadataRetriever2);
                    }
                }
            }
            if (C1889150z9S.isLocalVideoThumbOpt()) {
            }
        }
        if (frameAtTime == null) {
            FLog.e("VideoThumbnailProducer", "fetchFirstFrameThumbnail failed");
            return frameAtTime;
        }
        FLog.d("VideoThumbnailProducer", "fetchFirstFrameThumbnail success");
        return frameAtTime;
    }
}
