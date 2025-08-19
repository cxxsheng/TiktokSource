package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07yQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2078707yQ {
    @JvmStatic
    public static C2078807yR LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C2078807yR) ViewModelProviders.of(activity).get(C2078807yR.class);
    }
}
