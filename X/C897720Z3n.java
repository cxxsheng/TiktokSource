package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897720Z3n {
    public static C1203130hIy LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1203130hIy) ViewModelProviders.of(activity).get(C1203130hIy.class);
    }
}
