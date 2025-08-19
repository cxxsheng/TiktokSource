package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.visualsearch.ui.DrawCircleView;

/* renamed from: X.0h7H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1195880h7H {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DrawCircleView.PopupType.values().length];
        try {
            iArr[DrawCircleView.PopupType.ALERT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.vis1.ui.DrawCircleView$tryPerformPopup$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[DrawCircleView.PopupType.COPY.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sea.vis1.ui.DrawCircleView$tryPerformPopup$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
