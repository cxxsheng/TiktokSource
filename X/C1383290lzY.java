package X;

import android.view.View;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import java.lang.ref.WeakReference;

/* renamed from: X.0lzY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383290lzY {
    public static int LIZ;
    public static final EventMapBuilder LIZIZ = new EventMapBuilder();
    public static WeakReference<View> LIZJ;

    public static void LIZ() {
        if (LIZ == 14) {
            int[] screenSize = ScreenUtils.getScreenSize();
            if (screenSize[1] / screenSize[0] > 1.7777777777777777d) {
                LIZIZ.appendParam("feed_framework_status_bar_up_16_9", StatusBarUtil.getStatusBarHeight());
            } else {
                LIZIZ.appendParam("feed_framework_status_bar_low_16_9", StatusBarUtil.getStatusBarHeight());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("device_feed_framework_size", LIZIZ.builder(), "com.ss.android.ugc.aweme.utils.FeedComponentInfoReportHelper", "com.ss.android.ugc.aweme.utils.FeedComponentInfoReportHelper", "reportCold", "()V", "0");
        }
    }
}
