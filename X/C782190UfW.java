package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0UfW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C782190UfW {
    public static C782180UfV LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C782180UfV) ViewModelProviders.of(fragmentActivity).get(C782180UfV.class);
    }
}
