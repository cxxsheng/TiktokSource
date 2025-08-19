package X;

import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0ghj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180040ghj {
    @JvmStatic
    public static C1180050ghk LIZ(Fragment fragment) {
        if (fragment != null && !fragment.isDetached() && fragment.getActivity() != null) {
            return (C1180050ghk) ViewModelProviders.of(fragment).get(C1180050ghk.class);
        }
        return null;
    }
}
