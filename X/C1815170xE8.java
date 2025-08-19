package X;

import com.bytedance.android.xr.fusion.feedshare.FeedShareRoomABInfo;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareRoomABExpr;
import com.bytedance.android.xr.fusion.feedshare.XrFeedShareSceneManager;

/* renamed from: X.0xE8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1815170xE8 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(FeedShareRoomABInfo feedShareRoomABInfo) {
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJIIJ()) {
            return false;
        }
        if (feedShareRoomABInfo == null) {
            return XrFeedShareRoomABExpr.LJ;
        }
        Integer supportLongVideoScroll = feedShareRoomABInfo.getSupportLongVideoScroll();
        if (supportLongVideoScroll == null || supportLongVideoScroll.intValue() != 1) {
            return false;
        }
        return true;
    }

    public static boolean LIZIZ(FeedShareRoomABInfo feedShareRoomABInfo) {
        XrFeedShareSceneManager.a.getClass();
        if (!XrFeedShareSceneManager.LJJIIJ()) {
            return false;
        }
        if (feedShareRoomABInfo == null) {
            return XrFeedShareRoomABExpr.LIZLLL;
        }
        Integer supportLongVideoTab = feedShareRoomABInfo.getSupportLongVideoTab();
        if (supportLongVideoTab == null || supportLongVideoTab.intValue() != 1) {
            return false;
        }
        return true;
    }
}
