package X;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0mO9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1398540mO9 {
    @JvmStatic
    public static C1399130mP6 LIZIZ(FragmentActivity fragmentActivity) {
        return (C1399130mP6) ViewModelProviders.of(fragmentActivity).get(C1399130mP6.class);
    }

    @JvmStatic
    public static C1399130mP6 LIZ(Fragment fragment) {
        if (fragment == null || !fragment.isAdded() || fragment.getActivity() == null) {
            return null;
        }
        return (C1399130mP6) ViewModelProviders.of(fragment).get(C1399130mP6.class);
    }
}
