package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.HangoutFeedRequestParam;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14Lk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public /* synthetic */ class C20292114Lk {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[HangoutFeedRequestParam.PullType.values().length];
        try {
            iArr[HangoutFeedRequestParam.PullType.REFRESH.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.f.c2.flo.ha.HangoutCommonFeatureHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[HangoutFeedRequestParam.PullType.LOAD_MORE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.f.c2.flo.ha.HangoutCommonFeatureHandler$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
