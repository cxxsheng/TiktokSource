package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;

@ABKey("search_poi_native_anchor_migrate_enable")
/* renamed from: X.0Y1D, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0Y1D {
    public static final boolean LIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_poi_native_anchor_migrate_enable", 31744, 1);
        if (!SearchVideoCardPerformanceOptimize.LIZ() ? ABManager.getInstance().getIntValue(true, "search_poi_native_anchor_migrate_enable", 31744, 1) != 1 : intValue != 1) {
            z = false;
        }
        LIZ = z;
    }
}
