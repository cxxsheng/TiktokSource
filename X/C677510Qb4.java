package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.views.CircleDraweeView;
import com.ss.android.ugc.tools.image.AVFrescoHelper;

/* renamed from: X.0Qb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677510Qb4 {
    public static void LIZ(CircleDraweeView circleDraweeView, ImageRequest[] imageRequestArr) {
        if (imageRequestArr == null) {
            AVFrescoHelper.bindDrawableResource(circleDraweeView, R.drawable.__res_0x7f085f0b);
            return;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(circleDraweeView.getController());
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
        circleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
    }

    public static void LIZIZ(CircleDraweeView circleDraweeView, String str, Bitmap.Config config) {
        ImageRequest[] imageRequestArr;
        if (circleDraweeView == null) {
            return;
        }
        if (!TextUtils.isEmpty(str)) {
            ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
            imageDecodeOptionsBuilder.setBitmapConfig(config);
            imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
            imageDecodeOptionsBuilder.setDecodeAllFrames(false);
            ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
            imageRequestArr = new ImageRequest[]{imageRequestBuilderNewBuilderWithSource.build()};
        } else {
            imageRequestArr = null;
        }
        LIZ(circleDraweeView, imageRequestArr);
    }
}
