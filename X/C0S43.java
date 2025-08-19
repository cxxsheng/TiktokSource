package X;

import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.nle.editor_jni.NLEImageTemplateEffectUtil;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.editmodel.SlideImageTemplateModel;
import com.ss.android.ugc.aweme.shortvideo.util.PublishExtractCoverManager;
import com.ss.android.ugc.aweme.shortvideo.vechoosecover.crop.ChooseCoverVideoPlayerController;
import com.ss.android.ugc.aweme.shortvideo.widget.VEVideoPublishPreviewSurfaceView;
import kotlin.jvm.internal.ALambdaS291S0300000_17;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S43, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0S43 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(FragmentActivity fragmentActivity, VideoPublishEditModel editModel, C530470KkU callback) {
        Intrinsics.checkNotNullParameter(editModel, "editModel");
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (fragmentActivity == null) {
            callback.LIZIZ(PublishExtractCoverManager.LoadCoverError.VECompileContextNullError.INSTANCE);
            return;
        }
        ChooseCoverVideoPlayerController chooseCoverVideoPlayerController = new ChooseCoverVideoPlayerController(ChooseCoverVideoPlayerController.InitFrom.COVER_GENERATOR);
        chooseCoverVideoPlayerController.LJ(fragmentActivity, fragmentActivity, editModel);
        chooseCoverVideoPlayerController.LJIIIZ().LIZJ(fragmentActivity, fragmentActivity, new VEVideoPublishPreviewSurfaceView(fragmentActivity));
        SlideImageTemplateModel slideImageTemplateModel = editModel.getSlideImageTemplateModel();
        if (slideImageTemplateModel != null && slideImageTemplateModel.getUseImageTemplate()) {
            C1766520vxf.LIZ.LIZ();
            NLEImageTemplateEffectUtil.LIZ(C772280UBb.LIZLLL);
        }
        chooseCoverVideoPlayerController.LJIIJ = new ALambdaS291S0300000_17(editModel, chooseCoverVideoPlayerController, callback, 4);
    }
}
