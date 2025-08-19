package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.08hi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2229908hi {
    @JvmStatic
    public static C2230008hj LIZ(Fragment fragment) {
        if (fragment == null) {
            return new C2230008hj();
        }
        if (!fragment.isDetached() && fragment.getActivity() != null) {
            return (C2230008hj) ViewModelProviders.of(fragment).get(C2230008hj.class);
        }
        return new C2230008hj();
    }
}
