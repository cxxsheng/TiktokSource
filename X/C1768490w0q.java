package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeStandard;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0w0q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1768490w0q {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiteCamEncodeStandard.values().length];
        try {
            iArr[LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_H264.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.litecam.con55.LiteCamEncodeStandard$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_ByteVC1.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.litecam.con55.LiteCamEncodeStandard$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_MPEG4.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.litecam.con55.LiteCamEncodeStandard$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
