package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;

/* renamed from: X.0Yuk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C893550Yuk {
    public static C1203740hJx LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            return (C1203740hJx) ViewModelProviders.of(fragmentActivity).get(C1203740hJx.class);
        }
        Ensure.ensureNotReachHere("activity is finishing");
        return null;
    }
}
