package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13I1, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13I1 {
    public static C13I8 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C13I8) ViewModelProviders.of(fragment).get(C13I8.class);
    }
}
