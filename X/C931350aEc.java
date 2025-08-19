package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0aEc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C931350aEc {
    @JvmStatic
    public static C1657050t76 LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            try {
                return (C1657050t76) ViewModelProviders.of(fragmentActivity).get("activity_vm_slides_photos", C1657050t76.class);
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.vie1.pho63", "c", "java/lang/IllegalStateException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return null;
            }
        }
        return null;
    }
}
