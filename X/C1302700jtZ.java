package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jtZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1302700jtZ {
    @JvmStatic
    public static C1AW9 LIZ(Fragment fragment) {
        if (fragment != null) {
            try {
                return (C1AW9) ViewModelProviders.of(fragment).get("GoldLikeViewModel", C1AW9.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.inc1.gol6.vie1.gol26", "g", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }
}
