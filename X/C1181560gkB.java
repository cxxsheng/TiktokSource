package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gkB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1181560gkB {
    public static C1199050hCO LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1199050hCO) ViewModelProviders.of(activity).get(C1199050hCO.class);
    }
}
