package X;

import com.bytedance.android.window.shop.widget.popup.entity.WindowPopupActionType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Ny7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C615360Ny7 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowPopupActionType.values().length];
        try {
            iArr[WindowPopupActionType.OPEN_SCHEMA.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.po.ent1.WindowPopupAction$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowPopupActionType.CLOSE_SELF.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.w.po.ent1.WindowPopupAction$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowPopupActionType.DELAYED_CLOSE_SELF.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.wi.sho1.w.po.ent1.WindowPopupAction$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
