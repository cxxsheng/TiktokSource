package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1361130lPo {
    public static C1361140lPp LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1361140lPp) ViewModelProviders.of(activity).get(C1361140lPp.class);
    }
}
