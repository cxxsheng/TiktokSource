package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.data.TargetFragment;

/* renamed from: X.0hrD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public /* synthetic */ class C1224360hrD {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[TargetFragment.values().length];
        try {
            iArr[TargetFragment.SCAN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.qr.v.QRCodeScanActivity$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
