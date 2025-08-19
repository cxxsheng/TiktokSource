package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;

@ABKey("general_search_float_red_bold")
/* renamed from: X.0XjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C861060XjR {
    public static final boolean LIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "general_search_float_red_bold", 31744, 0);
        if (!SearchVideoCardPerformanceOptimize.LIZ() ? ABManager.getInstance().getIntValue(true, "general_search_float_red_bold", 31744, 0) != 1 : intValue != 1) {
            z = false;
        }
        LIZ = z;
    }
}
