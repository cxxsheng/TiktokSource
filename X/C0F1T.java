package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.compose.notification.PopupPosition;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0F1T, reason: invalid class name */
/* loaded from: classes54.dex */
public /* synthetic */ class C0F1T {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PopupPosition.values().length];
        try {
            iArr[PopupPosition.Top.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.com28.no.RootOffsetPositionProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopupPosition.Center.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.com28.no.RootOffsetPositionProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopupPosition.Bottom.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.com28.no.RootOffsetPositionProvider$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
