package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201960hH5 {
    public static C1209880hTr LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1209880hTr) ViewModelProviders.of(activity).get(C1209880hTr.class);
    }
}
