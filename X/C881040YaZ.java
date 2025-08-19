package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YaZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881040YaZ {
    @JvmStatic
    public static C1189990gxm LIZ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return (C1189990gxm) ViewModelProviders.of(activity).get(C1189990gxm.class);
    }
}
