package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.closefriends.service.MomentVersionScene;

/* renamed from: X.0wXm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1788910wXm {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[MomentVersionScene.values().length];
        try {
            iArr[MomentVersionScene.PATH_CF_FEED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.clo.mom.ut.MomentVersionHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentVersionScene.PATH_UC_COLOR_RING_REQUEST.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.clo.mom.ut.MomentVersionHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentVersionScene.PATH_IM_USER_FRIEND_RECOMMEND.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.clo.mom.ut.MomentVersionHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[MomentVersionScene.PATH_AWEME_V1_SOCIAL_COUNT.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.clo.mom.ut.MomentVersionHelper$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
