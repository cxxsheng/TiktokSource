package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("search_commodity_refresh_show_ui_optimize")
/* renamed from: X.0ZOQ, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZOQ {
    public static final boolean LIZ;
    public static final boolean LIZIZ;

    static {
        boolean booleanValue = ABManager.getInstance().getBooleanValue(true, "search_commodity_refresh_show_ui_optimize", 31744, true);
        LIZ = booleanValue;
        LIZIZ = !booleanValue;
    }
}
