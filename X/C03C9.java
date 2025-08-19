package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.03C9, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03C9 {
    public static C09DU LIZ(FragmentActivity fragmentActivity) {
        try {
            return (C09DU) ViewModelProviders.of(fragmentActivity).get(C09DU.class);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.FeedFirstFrameViewModel$Companion", "g", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
