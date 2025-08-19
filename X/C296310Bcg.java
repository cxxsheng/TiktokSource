package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;

/* renamed from: X.0Bcg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296310Bcg {
    public static final /* synthetic */ int LIZ = 0;

    public static AbstractDraweeController LIZ(IImageModel iImageModel) {
        if (UtilityKotlinExtentionsKt.LJIILJJIL(iImageModel)) {
            return null;
        }
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(LiveImageUtils.LIZIZ(-1, iImageModel));
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setAutoPlayAnimations(true);
        return pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build();
    }
}
