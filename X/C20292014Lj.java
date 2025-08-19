package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14Lj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20292014Lj {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HangoutFeedRequestParam.PullType.values().length];
        try {
            iArr[HangoutFeedRequestParam.PullType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.api.HangoutFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HangoutFeedRequestParam.PullType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.f.api.HangoutFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HangoutFeedRequestParam.PullType.DETAIL_REFRESH.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.ie.u.aw.han.f.api.HangoutFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HangoutFeedRequestParam.PullType.DETAIL_LOAD_MORE.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.ie.u.aw.han.f.api.HangoutFeedRequestParam$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
