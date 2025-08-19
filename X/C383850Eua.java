package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eua, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C383850Eua {
    public static C374600Eff LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C374600Eff) ViewModelProviders.of(activity).get(C374600Eff.class);
    }
}
