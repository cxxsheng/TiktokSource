package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.qrcode.handler.ScanFrom;

/* renamed from: X.0RMP, reason: invalid class name */
/* loaded from: classes9.dex */
public /* synthetic */ class C0RMP {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[ScanFrom.values().length];
        try {
            iArr[ScanFrom.SCAN_ALBUM.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.sca.qr.SimpleIScanViewImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[ScanFrom.SCAN_CAMERA.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.sho.sca.qr.SimpleIScanViewImpl$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
