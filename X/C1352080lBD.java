package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lBD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352080lBD {
    public static C1354110lEU LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1354110lEU) ViewModelProviders.of(activity).get(C1354110lEU.class);
    }
}
