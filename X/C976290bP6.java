package X;

import androidx.lifecycle.ViewModelProviders;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0bP6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C976290bP6 {
    @JvmStatic
    public static C973980bLN LIZ(C1B2O c1b2o) {
        if (c1b2o != null && c1b2o.getActivity() != null) {
            return (C973980bLN) ViewModelProviders.of(c1b2o).get("groupon_tab_performance", C973980bLN.class);
        }
        return null;
    }
}
