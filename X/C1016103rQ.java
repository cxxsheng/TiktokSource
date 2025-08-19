package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03rQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1016103rQ {
    public static C1068390dne LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1068390dne) ViewModelProviders.of(activity).get(C1068390dne.class);
    }
}
