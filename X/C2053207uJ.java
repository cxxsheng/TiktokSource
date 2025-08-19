package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07uJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2053207uJ {
    @JvmStatic
    public static C2053307uK LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            return (C2053307uK) ViewModelProviders.of(fragmentActivity).get(C2053307uK.class);
        }
        return null;
    }
}
