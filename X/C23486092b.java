package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.092b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23486092b {
    public static C23485092a LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return new C23485092a();
        }
        return (C23485092a) ViewModelProviders.of(fragmentActivity).get(C23485092a.class);
    }
}
