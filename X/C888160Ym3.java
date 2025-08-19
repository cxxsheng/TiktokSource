package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.crash.Ensure;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ym3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C888160Ym3 {
    public static C1204920hLr LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity.isFinishing()) {
            Ensure.ensureNotReachHere("activity is finishing");
            return null;
        }
        return (C1204920hLr) ViewModelProviders.of(activity).get(C1204920hLr.class);
    }
}
