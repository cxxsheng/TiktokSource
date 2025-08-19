package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.ss.com.vboost.CapabilityScheduler;
import android.ss.com.vboost.IImageThumbFetch;
import com.bytedance.lighten.core.Lighten;
import com.facebook.common.references.CloseableReference;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.image.CloseableBitmap;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import dmt.av.video.SingleImageCoverBitmapData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TkY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759830TkY {
    public static Bitmap LIZ(SingleImageCoverBitmapData singleImageCoverBitmapData) {
        boolean z;
        Bitmap underlyingBitmap;
        CloseableBitmap closeableBitmap;
        if (singleImageCoverBitmapData == null || singleImageCoverBitmapData.fromGLCache()) {
            return null;
        }
        if (singleImageCoverBitmapData.getPreviewBitmapUri() != null) {
            C519800KJz.LIZ("provideBitmapCache", "success from Lighten Cache");
            return Lighten.LIZ().LIZJ(Uri.parse(singleImageCoverBitmapData.getPreviewBitmapUri()));
        }
        if (singleImageCoverBitmapData.getItemCoverWidth() <= 0) {
            return null;
        }
        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(FileAdapterUtils.LJII(singleImageCoverBitmapData.getSourcePath()));
        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.RGB_565);
        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
        int i = 1;
        if (singleImageCoverBitmapData.getMediaType() == 4) {
            z = true;
        } else {
            z = false;
        }
        int srcWidth = singleImageCoverBitmapData.getSrcWidth();
        int srcHeight = singleImageCoverBitmapData.getSrcHeight();
        singleImageCoverBitmapData.getItemCoverWidth();
        imageRequestBuilderNewBuilderWithSource.setResizeOptions(C673410QMu.LIZIZ(srcWidth, srcHeight, z));
        imageRequestBuilderNewBuilderWithSource.setLowestPermittedRequestLevel(ImageRequest.RequestLevel.BITMAP_MEMORY_CACHE);
        CloseableReference closeableReference = (CloseableReference) C1880780yvx.LIZIZ(Fresco.getImagePipeline().fetchImageFromBitmapCache(imageRequestBuilderNewBuilderWithSource.build(), null));
        if (closeableReference != null && (closeableBitmap = (CloseableBitmap) closeableReference.get()) != null) {
            underlyingBitmap = closeableBitmap.getUnderlyingBitmap();
        } else {
            underlyingBitmap = null;
        }
        C519800KJz.LIZ("provideBitmapCache", "success from Local File");
        if (underlyingBitmap == null) {
            if (1 != singleImageCoverBitmapData.getMediaType()) {
                i = 3;
            }
            IImageThumbFetch.Fetcher fetcherRequestImageThumbFetcher = CapabilityScheduler.requestImageThumbFetcher();
            if (fetcherRequestImageThumbFetcher == null) {
                return null;
            }
            return fetcherRequestImageThumbFetcher.getThumbnail(singleImageCoverBitmapData.getId(), singleImageCoverBitmapData.getDate(), i, 2, null);
        }
        return underlyingBitmap;
    }

    public static final void LIZIZ(C0S1H ve, SingleImageCoverBitmapData singleImageCoverBitmapData) {
        Bitmap bitmapLIZ;
        Intrinsics.checkNotNullParameter(ve, "ve");
        if (singleImageCoverBitmapData != null && singleImageCoverBitmapData.getItemCoverWidth() > 0 && (bitmapLIZ = LIZ(singleImageCoverBitmapData)) != null) {
            C519800KJz.LIZ("setPreviewSurfaceBitmap", "success");
            ve.LJLJL(bitmapLIZ);
        }
    }
}
