package X;

import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.03DM, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03DM {
    @JvmStatic
    public static C968603jl LIZ(C1025120cfr c1025120cfr) {
        if (c1025120cfr == null || !c1025120cfr.isAdded() || c1025120cfr.getActivity() == null) {
            return null;
        }
        return (C968603jl) ViewModelProviders.of(c1025120cfr).get(C968603jl.class);
    }
}
