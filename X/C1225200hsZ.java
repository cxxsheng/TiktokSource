package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;

/* renamed from: X.0hsZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1225200hsZ {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPagePanelLifecycle.values().length];
        try {
            iArr[DetailPagePanelLifecycle.SHOW.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.beh.DPPVideoTransPresenter$onSyncBind$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DetailPagePanelLifecycle.HIDDEN.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.det4.q.pre.beh.DPPVideoTransPresenter$onSyncBind$7$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
