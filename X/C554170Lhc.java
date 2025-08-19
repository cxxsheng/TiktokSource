package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lhc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C554170Lhc {
    @JvmStatic
    public static C547910LUc LIZ(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return (C547910LUc) new ViewModelProvider(fragment, new ViewModelProvider.NewInstanceFactory()).get(C547910LUc.class);
    }
}
