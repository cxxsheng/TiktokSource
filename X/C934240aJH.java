package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aJH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C934240aJH {
    public static C1009230cGE LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1009230cGE) ViewModelProviders.of(fragment).get(C1009230cGE.class);
    }
}
