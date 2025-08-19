package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.story.shootvideo.nle.IMRecognizeSenseNLEModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0K57, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0K57 {
    public static IMRecognizeSenseNLEModel LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        try {
            return (IMRecognizeSenseNLEModel) new ViewModelProvider(fragment).get(IMRecognizeSenseNLEModel.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sto2.sho9.nl.imr12", "g", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZLLL("ImLog_Recognize_Sense", "get IMRecognizeSenseNLEModel error", e);
            return null;
        }
    }
}
