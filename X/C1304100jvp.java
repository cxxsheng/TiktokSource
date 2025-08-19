package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0jvp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1304100jvp {
    @JvmStatic
    public static C1311360k7X LIZ(Fragment fragment) {
        if (fragment != null) {
            return (C1311360k7X) ViewModelProviders.of(fragment).get(C1311360k7X.class);
        }
        return null;
    }
}
