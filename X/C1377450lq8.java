package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1377450lq8 {
    public static C1377430lq6 LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C1377430lq6) ViewModelProviders.of(fragment).get(C1377430lq6.class);
    }
}
