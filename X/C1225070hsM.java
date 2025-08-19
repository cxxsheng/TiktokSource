package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.detail_page_panel.constant.DetailPagePanelLifecycle;

/* renamed from: X.0hsM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1225070hsM {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DetailPagePanelLifecycle.values().length];
        try {
            iArr[DetailPagePanelLifecycle.HIDING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.det4.q.pre.aiparse.DPPAIParseContentPresenter$onSyncBind$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
