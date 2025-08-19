package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;

/* renamed from: X.0Yav, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881260Yav {
    public static C1190490gya LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        if (fragmentActivity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1190490gya) ViewModelProviders.of(fragmentActivity).get(C1190490gya.class);
    }
}
