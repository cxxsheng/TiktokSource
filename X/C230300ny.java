package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("enable_poi_search_anniex_preload_model_async")
/* renamed from: X.00ny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C230300ny {
    public static final boolean LIZ;

    static {
        boolean z = true;
        if (!ABManager.getInstance().getBooleanValue(true, "enable_poi_search_anniex_preload_model_async", 31744, true)) {
            z = false;
        }
        LIZ = z;
    }
}
