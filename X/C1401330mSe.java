package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0mSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1401330mSe {
    public static C1401370mSi LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C1401370mSi) ViewModelProviders.of(fragmentActivity).get(C1401370mSi.class);
    }
}
