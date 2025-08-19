package X;

import O.O;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.draft.repository.DraftResourceType;
import com.ss.android.ugc.aweme.shortvideo.ui.TimeSpeedModelExtension;
import com.ss.android.ugc.aweme.sticker.model.BackgroundVideo;
import com.ss.android.ugc.tools.utils.FileUtils;
import java.util.List;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0RUV, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RUV {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZ(String str) {
        return C2268221DjV.LIZ().LJJIJL().LIZIZ(str, DraftResourceType.BACKGROUND_VIDEO);
    }

    @JvmStatic
    public static final void LIZIZ(List<TimeSpeedModelExtension> list) {
        BackgroundVideo backgroundVideo;
        for (TimeSpeedModelExtension timeSpeedModelExtension : list) {
            if (timeSpeedModelExtension != null && (backgroundVideo = timeSpeedModelExtension.getBackgroundVideo()) != null) {
                LIZJ(backgroundVideo.getVideoPath(), backgroundVideo.getAudioPath());
            }
        }
    }

    @JvmStatic
    public static final void LIZJ(String str, String str2) {
        try {
            FileUtils.LJIJI(str);
            FileUtils.LJIJI(str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.ty.ar.bac9.bac17", "remfi", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJI(C418520GMl.LIZIZ, O.C("Delete BGV failed, videoPath: ", str, " audioPath: ", str2, " error: ", e.getMessage()));
        }
    }
}
