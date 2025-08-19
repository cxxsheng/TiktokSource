package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lBy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352550lBy {
    public static C1377880lqp LIZ(ViewModelProvider viewModelProvider, FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (viewModelProvider == null) {
            viewModelProvider = ViewModelProviders.of(activity);
        }
        return (C1377880lqp) viewModelProvider.get(C1377880lqp.class);
    }
}
