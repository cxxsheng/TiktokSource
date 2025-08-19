package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0dko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1066630dko {
    @JvmStatic
    public static C1034450cuu LIZ(Fragment fragment) {
        if (fragment == null || fragment.getHost() == null) {
            return null;
        }
        return (C1034450cuu) ViewModelProviders.of(fragment).get(C1034450cuu.class);
    }
}
