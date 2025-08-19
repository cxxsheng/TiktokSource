package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0mTy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1402150mTy {
    public static C1402160mTz LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C1402160mTz) ViewModelProviders.of(fragmentActivity).get(C1402160mTz.class);
    }
}
