package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07uL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2053407uL {
    @JvmStatic
    public static C1182720gm3 LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C1182720gm3) ViewModelProviders.of(fragment).get(C1182720gm3.class);
        }
        return null;
    }
}
