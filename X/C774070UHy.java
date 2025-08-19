package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lvideo.theater.newui.feed.LoadType;

/* renamed from: X.0UHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C774070UHy {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LoadType.values().length];
        try {
            iArr[LoadType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.lv.th.new5.f.TheaterFeedViewModel$loadAwemeFromServer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LoadType.LOADDOWNWARD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.lv.th.new5.f.TheaterFeedViewModel$loadAwemeFromServer$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
