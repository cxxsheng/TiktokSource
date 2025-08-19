package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KCU, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KCU {
    public static C1068380dnd LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1068380dnd) ViewModelProviders.of(activity).get(C1068380dnd.class);
    }
}
