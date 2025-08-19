package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C830390Wb4 {
    public static C830470WbC LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C830470WbC) new ViewModelProvider(activity).get(C830470WbC.class);
    }
}
