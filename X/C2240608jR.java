package X;

import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.08jR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2240608jR {
    public static C2240708jS LIZ(C1025120cfr c1025120cfr) {
        if (c1025120cfr == null) {
            return new C2240708jS();
        }
        if (!c1025120cfr.isDetached() && c1025120cfr.isAdded()) {
            return (C2240708jS) ViewModelProviders.of(c1025120cfr).get(C2240708jS.class);
        }
        return new C2240708jS();
    }
}
