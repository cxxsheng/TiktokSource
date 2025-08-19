package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Y3n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C872240Y3n {
    public static C866750Xsc LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C866750Xsc) new ViewModelProvider(activity).get(C866750Xsc.class);
    }
}
