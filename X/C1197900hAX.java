package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hAX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1197900hAX {
    public static C1197790hAM LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1197790hAM) ViewModelProviders.of(activity).get(C1197790hAM.class);
    }
}
