package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KJ3, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KJ3 {
    public static C0KJ4 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C0KJ4) ViewModelProviders.of(activity).get(C0KJ4.class);
    }
}
