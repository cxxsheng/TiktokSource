package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233060i5F {
    @JvmStatic
    public static C1355480lGh LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1355480lGh) ViewModelProviders.of(activity).get(C1355480lGh.class);
    }
}
