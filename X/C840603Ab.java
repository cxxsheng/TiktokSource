package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;

/* renamed from: X.03Ab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C840603Ab {
    public static C2377209Db LIZ(Fragment fragment) {
        if (fragment != null && fragment.isAdded()) {
            return (C2377209Db) ViewModelProviders.of(fragment).get(C2377209Db.class);
        }
        return new C2377209Db();
    }
}
