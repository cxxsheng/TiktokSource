package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978300bSL {
    public static C984000bbX LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C984000bbX) ViewModelProviders.of(fragment).get(C984000bbX.class);
    }
}
