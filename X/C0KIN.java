package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;

/* renamed from: X.0KIN, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KIN {
    public static C1205480hMl LIZ(FragmentActivity fragmentActivity) {
        boolean z;
        if (fragmentActivity != null) {
            z = true;
            if (fragmentActivity.isFinishing()) {
            }
            return (C1205480hMl) ViewModelProviders.of(fragmentActivity).get(C1205480hMl.class);
        }
        z = false;
        if (z) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        if (fragmentActivity == null) {
            return null;
        }
        return (C1205480hMl) ViewModelProviders.of(fragmentActivity).get(C1205480hMl.class);
    }
}
