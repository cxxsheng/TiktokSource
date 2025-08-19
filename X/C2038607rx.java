package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.07rx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2038607rx {
    @JvmStatic
    public static C1174780gZF LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C1174780gZF) ViewModelProviders.of(fragment).get(C1174780gZF.class);
        }
        return null;
    }
}
