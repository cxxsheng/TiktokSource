package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.PreloadAction;

/* renamed from: X.1B6S, reason: invalid class name */
/* loaded from: classes42.dex */
public /* synthetic */ class C1B6S {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PreloadAction.ActionType.values().length];
        try {
            iArr[PreloadAction.ActionType.PRELOAD_COVER_AND_VIDEO.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$observeRefreshAction$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadAction.ActionType.PRELOAD_COVER.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$observeRefreshAction$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadAction.ActionType.CANCEL_PRELOAD.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$observeRefreshAction$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PreloadAction.ActionType.CLEAR_PRELOAD_IMAGES.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.c2p.im.new8.com3.C2FeedComponent$observeRefreshAction$5$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
