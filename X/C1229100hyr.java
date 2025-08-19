package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.pause.view.DetailPagePausePanelLayout;

/* renamed from: X.0hyr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1229100hyr {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPagePausePanelLayout.DetailPagePausePanelState.values().length];
        try {
            iArr[DetailPagePausePanelLayout.DetailPagePausePanelState.STATE_HIDDEN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.pau1.q.DPPC2FeedPresenter$onSyncBind$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
