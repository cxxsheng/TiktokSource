package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205030hM2 {
    public static C1205020hM1 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1205020hM1) ViewModelProviders.of(activity).get(C1205020hM1.class);
    }
}
