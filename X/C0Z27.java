package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_commodity_refresh_show_performance_optimize")
/* renamed from: X.0Z27, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Z27 {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_commodity_refresh_show_performance_optimize", 31744, true);
        LIZ = booleanValue;
        LIZIZ = !booleanValue;
    }
}
