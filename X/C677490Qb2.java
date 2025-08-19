package X;

import android.graphics.Bitmap;
import android.net.Uri;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptions;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qb2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C677490Qb2 {
    public static void LIZ(SimpleDraweeView simpleDraweeView, String str) {
        boolean z;
        ImageRequest[] imageRequestArr;
        if (simpleDraweeView != null && str != null) {
            Priority priority = Priority.MEDIUM;
            Bitmap.Config config = Bitmap.Config.RGB_565;
            ArrayList arrayList = new ArrayList();
            if (str.length() == 0) {
                z = true;
            } else {
                z = false;
            }
            if (z) {
                imageRequestArr = new ImageRequest[0];
            } else {
                ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                imageDecodeOptionsBuilder.setBitmapConfig(config);
                imageDecodeOptionsBuilder.setPreDecodeFrameCount(1);
                imageDecodeOptionsBuilder.setDecodeAllFrames(false);
                ImageDecodeOptions imageDecodeOptions = new ImageDecodeOptions(imageDecodeOptionsBuilder);
                ImageRequestBuilder imageRequestBuilderNewBuilderWithSource = ImageRequestBuilder.newBuilderWithSource(Uri.parse(str));
                imageRequestBuilderNewBuilderWithSource.setRequestPriority(priority);
                imageRequestBuilderNewBuilderWithSource.setImageDecodeOptions(imageDecodeOptions);
                ImageRequest imageRequestBuild = imageRequestBuilderNewBuilderWithSource.build();
                Intrinsics.checkNotNullExpressionValue(imageRequestBuild, "builder.build()");
                arrayList.add(imageRequestBuild);
                if (arrayList.size() == 0) {
                    imageRequestArr = new ImageRequest[0];
                } else {
                    arrayList.size();
                    Object[] array = arrayList.toArray(new ImageRequest[0]);
                    if (array != null) {
                        imageRequestArr = (ImageRequest[]) array;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
                    }
                }
            }
            if (imageRequestArr.length != 0) {
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(simpleDraweeView.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "builder.build()");
                simpleDraweeView.setController(abstractDraweeControllerBuild);
            }
        }
    }
}
