package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZAT, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0ZAT {
    public static C1203750hJy LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (fragment.getActivity() == null) {
            Ensure.ensureNotReachHere("fragment is detached");
            return null;
        }
        FragmentActivity activity = fragment.getActivity();
        if (activity != null && !activity.isFinishing()) {
            return (C1203750hJy) ViewModelProviders.of(fragment).get(C1203750hJy.class);
        }
        Ensure.ensureNotReachHere("activity is finishing");
        return null;
    }
}
