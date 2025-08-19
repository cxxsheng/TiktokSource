package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07h2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1970907h2 {
    public static C2001707m0 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C2001707m0) ViewModelProviders.of(activity).get(C2001707m0.class);
    }
}
