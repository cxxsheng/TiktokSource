package X;

import com.bytedance.android.gamecp.common.ui.popup.manager.LivePopupInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.1FXN, reason: invalid class name */
/* loaded from: classes47.dex */
public /* synthetic */ class C1FXN {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LivePopupInfo.State.values().length];
        try {
            iArr[LivePopupInfo.State.SHOWING.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ui.po.man.LivePopupInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePopupInfo.State.WAITING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.g.com.ui.po.man.LivePopupInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LivePopupInfo.State.DISMISSED.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.g.com.ui.po.man.LivePopupInfo$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
