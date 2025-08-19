package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0juM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1303190juM {
    @JvmStatic
    public static C1657080t79 LIZ(Fragment fragment) {
        if (fragment != null) {
            try {
                if (fragment.getActivity() != null) {
                    return (C1657080t79) ViewModelProviders.of(fragment).get("feed_slides_photos", C1657080t79.class);
                }
                return null;
            } catch (IllegalStateException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hor.f.vie1.fee343", "c", "java/lang/IllegalStateException", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e);
                return null;
            }
        }
        return null;
    }
}
