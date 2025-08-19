package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fhu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141710fhu {
    @JvmStatic
    public static C1141720fhv LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1141720fhv) ViewModelProviders.of(activity).get(C1141720fhv.class);
    }
}
