package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KFx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C518740KFx {
    public static C518750KFy LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C518750KFy) ViewModelProviders.of(activity).get(C518750KFy.class);
    }
}
