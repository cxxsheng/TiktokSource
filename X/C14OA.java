package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.14OA, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C14OA {
    public static C20317114Va LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C20317114Va) ViewModelProviders.of(fragmentActivity).get(C20317114Va.class);
    }
}
