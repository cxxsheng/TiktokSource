package X;

import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.locallife.dito.common.data.UrlModel;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.common.ResizeOptions;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;

/* renamed from: X.0Qb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677520Qb5 {
    public static void LIZ(SimpleDraweeView simpleDraweeView, UrlModel urlModel) {
        ImageRequest[] imageRequestArr;
        if (simpleDraweeView != null && urlModel != null && urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
            Priority priority = Priority.MEDIUM;
            Bitmap.Config config = Bitmap.Config.RGB_565;
            if (urlModel.getUrlList() != null && urlModel.getUrlList().size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : urlModel.getUrlList()) {
                    if (!StringUtils.isEmpty(str)) {
                        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                        imageDecodeOptionsBuilder.setBitmapConfig(config);
                        imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                        imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                        ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                        imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
                        imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
                        arrayList.add(imageRequestBuilderNewBuilderWithSource.build());
                    }
                }
                if (arrayList.size() == 0) {
                    imageRequestArr = new ImageRequest[0];
                } else {
                    imageRequestArr = (ImageRequest[]) arrayList.toArray(new ImageRequest[arrayList.size()]);
                    if (imageRequestArr == null) {
                        return;
                    }
                }
            } else {
                imageRequestArr = new ImageRequest[0];
            }
            if (imageRequestArr.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) "");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }

    public static void LIZIZ(SimpleDraweeView simpleDraweeView, String str, int i, int i2) {
        ResizeOptions resizeOptions;
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        if (simpleDraweeView != null && !TextUtils.isEmpty(str)) {
            if (i > 0 && i2 > 0) {
                resizeOptions = new ResizeOptions(i, i2);
            } else {
                resizeOptions = null;
            }
            ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
            if (resizeOptions != null) {
                imageRequestBuilderNewBuilderWithSource.setResizeOptions(resizeOptions);
            }
            if (config != null) {
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(config);
                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(new ImageDecodeOptions(imageDecodeOptionsBuilder));
            }
            ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(null);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) null);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuild);
            simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        }
    }
}
