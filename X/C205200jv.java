package X;

import com.bytedance.ies.abmock.ABManager;

/* renamed from: X.00jv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C205200jv {
    public static final Boolean LIZ;

    static {
        Boolean boolValueOf;
        if (C2319031FjG.LJ()) {
            boolValueOf = Boolean.TRUE;
        } else {
            boolValueOf = Boolean.valueOf(ABManager.getInstance().getBooleanValue(true, "multidimensional_bitrate_filter_switch", 31744, false));
        }
        LIZ = boolValueOf;
    }
}
