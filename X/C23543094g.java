package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.094g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23543094g {
    @JvmStatic
    public static C23542094f LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNull(fragmentActivity);
        return (C23542094f) ViewModelProviders.of(fragmentActivity).get(C23542094f.class);
    }
}
