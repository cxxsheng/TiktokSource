package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.03XT, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03XT {
    public static C03XW LIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return (C03XW) ViewModelProviders.of(fragment).get(C03XW.class);
    }
}
