package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KIM, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KIM {
    public static C1201570hGS LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1201570hGS) ViewModelProviders.of(activity).get(C1201570hGS.class);
    }
}
