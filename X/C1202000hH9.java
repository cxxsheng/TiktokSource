package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hH9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202000hH9 {
    public static C1202010hHA LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1202010hHA) ViewModelProviders.of(activity).get(C1202010hHA.class);
    }
}
