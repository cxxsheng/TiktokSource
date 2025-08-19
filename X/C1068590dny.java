package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1068590dny {
    public static C1068530dns LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1068530dns) ViewModelProviders.of(activity).get(C1068530dns.class);
    }
}
