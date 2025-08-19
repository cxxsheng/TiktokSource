package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lB9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352040lB9 {
    public static C1352050lBA LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1352050lBA) ViewModelProviders.of(activity).get(C1352050lBA.class);
    }
}
