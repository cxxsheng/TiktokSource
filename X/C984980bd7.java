package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0bd7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C984980bd7 {
    @JvmStatic
    public static C984690bce LIZ(FragmentActivity fragmentActivity) {
        if (fragmentActivity == null) {
            return null;
        }
        return (C984690bce) ViewModelProviders.of(fragmentActivity).get(C984690bce.class);
    }
}
