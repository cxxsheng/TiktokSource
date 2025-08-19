package X;

import com.bytedance.android.window.shop.widget.popup.WindowPopupWindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nt8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C612270Nt8 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[WindowPopupWindowManager.PopupPosition.values().length];
        try {
            iArr[WindowPopupWindowManager.PopupPosition.ABOVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.wi.sho1.w.po.WindowPopupWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[WindowPopupWindowManager.PopupPosition.BELOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.wi.sho1.w.po.WindowPopupWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
