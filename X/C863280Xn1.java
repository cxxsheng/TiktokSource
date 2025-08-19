package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.search.abtest.experiment.SearchVideoCardPerformanceOptimize;

@ABKey("search_video_full_text")
/* renamed from: X.0Xn1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C863280Xn1 {
    public static final boolean LIZ;

    static {
        boolean z = true;
        int intValue = ABManager.getInstance().getIntValue(true, "search_video_full_text", 31744, 0);
        if (!SearchVideoCardPerformanceOptimize.LIZ() ? ABManager.getInstance().getIntValue(true, "search_video_full_text", 31744, 0) != 1 : intValue != 1) {
            z = false;
        }
        LIZ = z;
    }
}
