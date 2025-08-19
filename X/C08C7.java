package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.08C7, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08C7 {
    public static C1308050k2C LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            try {
                return (C1308050k2C) ViewModelProviders.of(fragmentActivity).get(C1308050k2C.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.te.pr.int14.vie1.tee70", "gvmod", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
