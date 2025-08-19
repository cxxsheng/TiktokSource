package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.minigame_impl.merge.feed.directplay.FeedInnerLandscapeAnimEvent;

/* renamed from: X.0tc5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public /* synthetic */ class C1676260tc5 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedInnerLandscapeAnimEvent.values().length];
        try {
            iArr[FeedInnerLandscapeAnimEvent.ENTER_ANIM_START_EVENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPresenter$onEnterGameClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedInnerLandscapeAnimEvent.ENTER_ANIM_END_EVENT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPresenter$onEnterGameClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[FeedInnerLandscapeAnimEvent.EXIT_ANIM_END_EVENT.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.min3.me.f.dir.FeedDirectPlayCardPresenter$onEnterGameClick$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
