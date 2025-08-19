package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_poi_search_updatedata_sync_flush")
/* renamed from: X.00fv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C180400fv {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_poi_search_updatedata_sync_flush", 31744, false)) {
            z = false;
        }
        LIZ = z;
    }
}
