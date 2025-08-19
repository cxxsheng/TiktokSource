package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lBC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1352070lBC {
    public static C2201871Azm LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C2201871Azm) ViewModelProviders.of(fragment).get(C2201871Azm.class);
    }
}
