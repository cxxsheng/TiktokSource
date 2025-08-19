package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301550jri {
    public static C1301560jrj LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!(!activity.isDestroyed())) {
            return null;
        }
        return (C1301560jrj) ViewModelProviders.of(activity).get(C1301560jrj.class);
    }
}
