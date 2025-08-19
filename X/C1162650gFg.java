package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0gFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1162650gFg {
    @JvmStatic
    public static C1162640gFf LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new C1162640gFf();
        }
        return (C1162640gFf) ViewModelProviders.of(fragmentActivity).get(C1162640gFf.class);
    }
}
