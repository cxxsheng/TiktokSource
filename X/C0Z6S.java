package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z6S, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z6S {
    public static C1201890hGy LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1201890hGy) ViewModelProviders.of(activity).get(C1201890hGy.class);
    }
}
