package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1477805jh {
    @JvmStatic
    public static C1477905ji LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1477905ji) ViewModelProviders.of(activity).get(C1477905ji.class);
    }
}
