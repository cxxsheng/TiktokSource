package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xhw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860130Xhw {
    public static C860420XiP LIZ(FragmentActivity fragmentActivity) {
        Intrinsics.checkNotNullParameter(fragmentActivity, "fragmentActivity");
        return (C860420XiP) ViewModelProviders.of(fragmentActivity).get(C860420XiP.class);
    }
}
