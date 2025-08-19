package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.05fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1454305fu {
    public static C1454705fy LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            try {
                return (C1454705fy) ViewModelProviders.of(fragmentActivity).get(C1454705fy.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com6.pro1.tee83.gu.vie1.tee70", "gvmod", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
