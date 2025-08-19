package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.SearchGeneralOutFeedRerankDepend;

/* renamed from: X.0hYw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1213030hYw {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[SearchGeneralOutFeedRerankDepend.ActionType.values().length];
        try {
            iArr[SearchGeneralOutFeedRerankDepend.ActionType.ADD.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchGeneralOutFeedRerankDepend$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[SearchGeneralOutFeedRerankDepend.ActionType.DELETE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchGeneralOutFeedRerankDepend$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
