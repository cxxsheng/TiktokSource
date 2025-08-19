package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeProfile;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0w0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1768480w0p {
    public static final /* synthetic */ int[] LIZ;

    static {
        int[] iArr = new int[LiteCamEncodeProfile.values().length];
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.litecam.con55.LiteCamEncodeProfile$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_BASELINE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.litecam.con55.LiteCamEncodeProfile$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_MAIN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.litecam.con55.LiteCamEncodeProfile$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_HIGH.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cre.litecam.con55.LiteCamEncodeProfile$Companion$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
    }
}
