package X;

import android.net.Uri;
import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.common.utility.StringUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;

/* renamed from: X.0L54, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L54 {
    public static void LIZ(SimpleDraweeView simpleDraweeView, ImageModel imageModel) {
        ImageRequest[] imageRequestArr;
        if (simpleDraweeView != null && imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
            if (imageModel.getUrls() != null && imageModel.getUrls().size() != 0) {
                ArrayList arrayList = new ArrayList();
                for (String str : imageModel.getUrls()) {
                    if (!StringUtils.isEmpty(str)) {
                        arrayList.add(ImageRequestBuilder.newBuilderWithSource(Uri.parse(str)).build());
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
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                simpleDraweeView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
            }
        }
    }
}
