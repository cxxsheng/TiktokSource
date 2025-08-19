package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uhz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783720Uhz {
    @JvmStatic
    public static C783730Ui0 LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C783730Ui0) ViewModelProviders.of(activity).get(C783730Ui0.class);
    }
}
