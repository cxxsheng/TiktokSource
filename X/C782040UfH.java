package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UfH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782040UfH {
    public static final C773360UFf LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C773360UFf) ViewModelProviders.of(activity).get(C773360UFf.class);
    }
}
