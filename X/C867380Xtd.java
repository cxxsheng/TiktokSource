package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Xtd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C867380Xtd {
    public static C867740XuD LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C867740XuD) ViewModelProviders.of(fragment).get(C867740XuD.class);
    }
}
