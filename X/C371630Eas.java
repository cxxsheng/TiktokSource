package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.compose.notification.PopupState;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Eas, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public /* synthetic */ class C371630Eas {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[PopupState.values().length];
        try {
            iArr[PopupState.Init.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.com28.no.DuxBasicPopupKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopupState.Show.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.com28.no.DuxBasicPopupKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PopupState.Hide.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.com28.no.DuxBasicPopupKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
