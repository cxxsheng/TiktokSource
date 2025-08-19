package X;

import com.bytedance.android.ec.store.window.popup.ShopPopupWindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Nxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public /* synthetic */ class C615060Nxd {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ShopPopupWindowManager.PopupPosition.values().length];
        try {
            iArr[ShopPopupWindowManager.PopupPosition.ABOVE.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.sto.wi.po.ShopPopupWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ShopPopupWindowManager.PopupPosition.BELOW.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.e.sto.wi.po.ShopPopupWindowManager$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
