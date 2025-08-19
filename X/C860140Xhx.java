package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;

@ABKey("search_ui_quality_upgrade")
/* renamed from: X.0Xhx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C860140Xhx {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "search_ui_quality_upgrade", 31744, 0);

    public static boolean LIZ() {
        if (SearchVideoCardPerformanceOptimize.LIZ()) {
            if (LIZ != 1) {
                return false;
            }
        } else if (ABManager.getInstance().getIntValue(true, "search_ui_quality_upgrade", 31744, 0) != 1) {
            return false;
        }
        return true;
    }
}
