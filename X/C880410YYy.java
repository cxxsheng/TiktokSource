package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.0YYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C880410YYy {
    public static C880420YYz LIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        return (C880420YYz) ViewModelProviders.of(fragment).get(C880420YYz.class);
    }
}
