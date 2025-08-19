package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ad.feed.VideoViewHolderRootView;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.IFeedSlideMobService;
import com.ss.android.ugc.aweme.feed.adapter.slide_mob.FeedSlideMobImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.042m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10757042m {
    public static volatile float LIZ;
    public static volatile float LIZIZ;
    public static volatile float LIZJ;
    public static volatile float LIZLLL;
    public static volatile boolean LJ;

    public static void LIZIZ(MotionEvent ev, VerticalViewPager verticalViewPager) {
        IFeedSlideMobService feedSlideMobImpl;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(verticalViewPager, "verticalViewPager");
        float rawX = ev.getRawX();
        float rawY = ev.getRawY();
        Object currentPositionItem = verticalViewPager.getCurrentPositionItem();
        if (currentPositionItem instanceof VideoViewHolderRootView) {
            Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IFeedSlideMobService.class, false);
            if (serviceFromMap != null) {
                feedSlideMobImpl = (IFeedSlideMobService) serviceFromMap;
            } else {
                feedSlideMobImpl = new FeedSlideMobImpl();
            }
            Rect rectLIZ = feedSlideMobImpl.LIZ((ViewGroup) currentPositionItem);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("DownPos=(");
            sb.append(rawX);
            sb.append(", ");
            sb.append(rawY);
            sb.append("), getRightArea=");
            sb.append(rectLIZ);
            ALog.i("FeedSlideMobHelper", StringBuilderCache.release(sb));
            if (rectLIZ != null && rectLIZ.contains((int) rawX, (int) rawY)) {
                LJ = true;
                LIZJ = (rawX - rectLIZ.left) / (rectLIZ.right - r2);
                LIZLLL = (rectLIZ.bottom - rawY) / (r2 - rectLIZ.top);
                LIZ = rawX;
                LIZIZ = rawY;
                return;
            }
            LJ = false;
        }
    }

    public static void LIZ(MotionEvent ev, String enterFrom, Aweme aweme) {
        String aid;
        String authorUid;
        Intrinsics.checkNotNullParameter(ev, "ev");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (!LJ) {
            return;
        }
        float rawX = ev.getRawX();
        float rawY = ev.getRawY();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
        String str = "";
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        if (aweme != null && (authorUid = aweme.getAuthorUid()) != null) {
            str = authorUid;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", str);
        eventMapBuilderNewBuilder.appendParam("slide_range", "interaction");
        eventMapBuilderNewBuilder.appendParam("x_slide_distance", UnitUtils.px2dp(rawX - LIZ));
        eventMapBuilderNewBuilder.appendParam("y_slide_distance", UnitUtils.px2dp(LIZIZ - rawY));
        eventMapBuilderNewBuilder.appendParam("x_from_slide_pt", Float.valueOf(LIZJ));
        eventMapBuilderNewBuilder.appendParam("y_from_slide_pt", Float.valueOf(LIZLLL));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("homepage_slide_up", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.utils.FeedSlideMobHelper", "com.ss.android.ugc.aweme.feed.utils.FeedSlideMobHelper", "mobRightMenuSlideIfNeed", "(Landroid/view/MotionEvent;Ljava/lang/String;Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", "0");
    }
}
