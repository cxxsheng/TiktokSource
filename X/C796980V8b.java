package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.qrcode.QrCodeStatus;

/* renamed from: X.0V8b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public /* synthetic */ class C796980V8b {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[QrCodeStatus.values().length];
        try {
            iArr[QrCodeStatus.SCANNED.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.qr.AccountQrCodeLoginContainerFragment$initQrCode$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[QrCodeStatus.CONFIRMED.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ac.bu.qr.AccountQrCodeLoginContainerFragment$initQrCode$2$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
