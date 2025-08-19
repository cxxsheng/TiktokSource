package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0Yr0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C891230Yr0 {
    @JvmStatic
    public static C896120Yyt LIZ(Fragment fragment) {
        if (fragment != null && fragment.getActivity() != null) {
            return (C896120Yyt) ViewModelProviders.of(fragment).get(C896120Yyt.class);
        }
        return null;
    }
}
