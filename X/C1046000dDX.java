package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dDX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1046000dDX {
    public static C1046010dDY LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1046010dDY) ViewModelProviders.of(activity).get(C1046010dDY.class);
    }
}
