package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0tmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682680tmR {
    public static C1BI0 LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new C1BI0();
        }
        return (C1BI0) ViewModelProviders.of(fragmentActivity).get(C1BI0.class);
    }
}
