package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.dialog.base.AbstractDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.18M0, reason: invalid class name */
/* loaded from: classes40.dex */
public /* synthetic */ class C18M0 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[AbstractDialog.CloseIconStyle.values().length];
        try {
            iArr[AbstractDialog.CloseIconStyle.DARK.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.du.di.ba.AbstractDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbstractDialog.CloseIconStyle.LIGHT.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.du.di.ba.AbstractDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[AbstractDialog.CloseIconStyle.CUSTOM.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.du.di.ba.AbstractDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
