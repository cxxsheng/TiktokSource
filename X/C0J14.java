package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.lynx.VerticalPosition;

/* renamed from: X.0J14, reason: invalid class name */
/* loaded from: classes4.dex */
public /* synthetic */ class C0J14 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[VerticalPosition.values().length];
        try {
            iArr[VerticalPosition.TOP.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.mi.ly.v.MiniGameBulletCard$showCardInner$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalPosition.BOTTOM.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.mi.ly.v.MiniGameBulletCard$showCardInner$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[VerticalPosition.TOP_BOTTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.bd.ap.mi.ly.v.MiniGameBulletCard$showCardInner$1$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
