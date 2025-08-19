package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C895680YyB {
    public static C1200530hEm LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1200530hEm) ViewModelProviders.of(activity).get(C1200530hEm.class);
    }
}
