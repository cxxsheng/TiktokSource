package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07uH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2053007uH {
    @JvmStatic
    public static C2053107uI LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null && !fragmentActivity.isFinishing()) {
            return (C2053107uI) ViewModelProviders.of(fragmentActivity).get(C2053107uI.class);
        }
        return null;
    }
}
