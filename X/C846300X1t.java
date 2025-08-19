package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0X1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846300X1t {
    public static C846290X1s LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C846290X1s) ViewModelProviders.of(fragmentActivity).get(C846290X1s.class);
    }
}
