package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce.sdk.eckolvideo.head.page.KolBottomPanelStyle;

/* renamed from: X.149Q, reason: invalid class name */
/* loaded from: classes36.dex */
public /* synthetic */ class C149Q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[KolBottomPanelStyle.values().length];
        try {
            iArr[KolBottomPanelStyle.COMMENT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.eck.hea5.w.KolBottomBarLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KolBottomPanelStyle.HORIZONTAL_BAR.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com2.sd.eck.hea5.w.KolBottomBarLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KolBottomPanelStyle.NONE.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com2.sd.eck.hea5.w.KolBottomBarLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[KolBottomPanelStyle.LOADING.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.com2.sd.eck.hea5.w.KolBottomBarLayout$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
