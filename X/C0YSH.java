package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0YSH, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YSH {
    public static C0Z14 LIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return (C0Z14) ViewModelProviders.of(fragment).get(C0Z14.class);
    }
}
