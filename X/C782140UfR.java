package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782140UfR {
    @JvmStatic
    public static C20192613sv LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C20192613sv) ViewModelProviders.of(activity).get(C20192613sv.class);
    }
}
