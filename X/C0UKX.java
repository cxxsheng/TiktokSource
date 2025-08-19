package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.rank.ListChangeAction;

/* renamed from: X.0UKX, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0UKX {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ListChangeAction.Type.values().length];
        try {
            iArr[ListChangeAction.Type.DELETE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchMixOutFeedRankModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ListChangeAction.Type.ADD.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.ui.fee1.mod1.pag.mod.ra.SearchMixOutFeedRankModule$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
