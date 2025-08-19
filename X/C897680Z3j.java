package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897680Z3j {
    public static C897690Z3k LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C897690Z3k) ViewModelProviders.of(activity).get(C897690Z3k.class);
    }
}
