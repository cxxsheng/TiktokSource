package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("nearby_feed_item_expose_poi_info")
/* renamed from: X.0113, reason: invalid class name */
/* loaded from: classes.dex */
public final class AnonymousClass0113 {
    public static final int LIZ;
    public static final boolean LIZIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "nearby_feed_item_expose_poi_info", 31744, 0);
        LIZ = intValue;
        if (intValue <= 0) {
            z = false;
        }
        LIZIZ = z;
    }
}
