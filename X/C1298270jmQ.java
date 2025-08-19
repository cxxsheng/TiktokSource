package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jmQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298270jmQ {
    @JvmStatic
    public static C1298280jmR LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1298280jmR) ViewModelProviders.of(activity).get("ProfileGuideFillFlowLocationViewModel", C1298280jmR.class);
    }
}
