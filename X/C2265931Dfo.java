package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.1Dfo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2265931Dfo {
    public static C2265891Dfk LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C2265891Dfk) ViewModelProviders.of(fragmentActivity).get(C2265891Dfk.class);
    }
}
