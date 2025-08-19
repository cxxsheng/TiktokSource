package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298290jmS {
    @JvmStatic
    public static C1298300jmT LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1298300jmT) ViewModelProviders.of(activity).get("FansDetailViewModel", C1298300jmT.class);
    }
}
