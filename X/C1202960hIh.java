package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hIh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1202960hIh {
    public static C1204110hKY LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1204110hKY) ViewModelProviders.of(activity).get(C1204110hKY.class);
    }
}
