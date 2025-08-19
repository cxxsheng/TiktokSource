package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popupNotice.DuxPopupNotice;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Xb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public /* synthetic */ class C855870Xb4 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[DuxPopupNotice.HideReason.values().length];
        try {
            iArr[DuxPopupNotice.HideReason.HIDE_MANUAL.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.pin_tab.PinTopTabSnackBar$show$1$4$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
