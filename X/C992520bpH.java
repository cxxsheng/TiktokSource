package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bpH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C992520bpH {
    public static C999310c0E LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C999310c0E) ViewModelProviders.of(fragment).get(C999310c0E.class);
    }
}
