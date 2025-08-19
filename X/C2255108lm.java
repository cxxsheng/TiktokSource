package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08lm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2255108lm {
    @JvmStatic
    public static C202386140v LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C202386140v) ViewModelProviders.of(activity).get(C202386140v.class);
    }
}
