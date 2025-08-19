package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201920hH1 {
    public static C1203050hIq LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1203050hIq) ViewModelProviders.of(activity).get(C1203050hIq.class);
    }
}
