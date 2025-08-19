package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;

/* renamed from: X.0V94, reason: invalid class name */
/* loaded from: classes13.dex */
public /* synthetic */ class C0V94 {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;

    static {
        int[] iArr = new int[PrivacyDialogShowScene.values().length];
        try {
            iArr[PrivacyDialogShowScene.LOGIN_BUTTON.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.qrs1.new62.AccountQrSmsLoginContainerFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivacyDialogShowScene.THIRD_PARTY_BUTTON.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.qrs1.new62.AccountQrSmsLoginContainerFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[PrivacyDialogShowScene.SMS_CODE_SEND_BUTTON.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.ac.bu.qrs1.new62.AccountQrSmsLoginContainerFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[QrCodeStatus.values().length];
        try {
            iArr2[QrCodeStatus.SCANNED.ordinal()] = 1;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.s.a.u.aw.ac.bu.qrs1.new62.AccountQrSmsLoginContainerFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[QrCodeStatus.CONFIRMED.ordinal()] = 2;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.s.a.u.aw.ac.bu.qrs1.new62.AccountQrSmsLoginContainerFragment$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
    }
}
