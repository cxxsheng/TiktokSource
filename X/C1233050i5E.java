package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0i5E, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233050i5E {
    public static C1654650t3E LIZ(Fragment fragment) {
        if (fragment.getActivity() == null) {
            return new C1654650t3E();
        }
        return (C1654650t3E) ViewModelProviders.of(fragment).get(C1654650t3E.class);
    }
}
