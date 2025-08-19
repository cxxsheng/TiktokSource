package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.config.FeedScene;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.14M7, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C14M7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedScene.ID.values().length];
        try {
            iArr[FeedScene.ID.LEARNING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.han.ut.HangoutMob$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedScene.ID.HOMEPAGE_HANGOUT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.ie.u.aw.han.ut.HangoutMob$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
