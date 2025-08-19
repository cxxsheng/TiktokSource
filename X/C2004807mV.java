package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.07mV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2004807mV {
    public static C2004707mU LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity != null) {
            return (C2004707mU) ViewModelProviders.of(fragmentActivity).get(C2004707mU.class);
        }
        return null;
    }
}
