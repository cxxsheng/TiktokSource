package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.FeedViewSignal;

/* renamed from: X.0Z6F, reason: invalid class name */
/* loaded from: classes15.dex */
public /* synthetic */ class C0Z6F {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[FeedViewSignal.values().length];
        try {
            iArr[FeedViewSignal.ON_REFRESH_VIEW_DRAW_END.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchGeneralOutFeedClientAiModule$onAllModulesAttached$4$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
