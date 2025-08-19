package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i4j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1232740i4j {
    public static C1232750i4k LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1232750i4k) ViewModelProviders.of(activity).get(C1232750i4k.class);
    }
}
