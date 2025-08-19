package X;

import com.bytedance.bdp.app.interactgame.biz.control.InteractControlViewManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0BL9, reason: invalid class name */
/* loaded from: classes52.dex */
public /* synthetic */ class C0BL9 {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[InteractControlViewManager.CertificateGuideDialogType.values().length];
        try {
            iArr[InteractControlViewManager.CertificateGuideDialogType.DEFAULT.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.int4.biz.con7.di.CertificateGuideDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[InteractControlViewManager.CertificateGuideDialogType.WITH_MARKETING.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.bd.ap.int4.biz.con7.di.CertificateGuideDialog$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
