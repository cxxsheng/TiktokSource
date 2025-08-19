package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeBitrateMode;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeProfile;
import com.bytedance.creativex.litecam.constant.LiteCamEncodeStandard;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0w0n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public /* synthetic */ class C1768460w0n {
    public static final /* synthetic */ int[] LIZ;
    public static final /* synthetic */ int[] LIZIZ;
    public static final /* synthetic */ int[] LIZJ;

    static {
        int[] iArr = new int[LiteCamEncodeProfile.values().length];
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_UNKNOWN.ordinal()] = 1;
        } catch (NoSuchFieldError e) {
            CatcherTrace.reportThrowable(e, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_BASELINE.ordinal()] = 2;
        } catch (NoSuchFieldError e2) {
            CatcherTrace.reportThrowable(e2, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_MAIN.ordinal()] = 3;
        } catch (NoSuchFieldError e3) {
            CatcherTrace.reportThrowable(e3, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr[LiteCamEncodeProfile.LITECAM_ENCODE_PROFILE_HIGH.ordinal()] = 4;
        } catch (NoSuchFieldError e4) {
            CatcherTrace.reportThrowable(e4, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZ = iArr;
        int[] iArr2 = new int[LiteCamEncodeStandard.values().length];
        try {
            iArr2[LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_H264.ordinal()] = 1;
        } catch (NoSuchFieldError e5) {
            CatcherTrace.reportThrowable(e5, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_ByteVC1.ordinal()] = 2;
        } catch (NoSuchFieldError e6) {
            CatcherTrace.reportThrowable(e6, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr2[LiteCamEncodeStandard.LITECAM_ENCODE_STANDARD_MPEG4.ordinal()] = 3;
        } catch (NoSuchFieldError e7) {
            CatcherTrace.reportThrowable(e7, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZIZ = iArr2;
        int[] iArr3 = new int[LiteCamEncodeBitrateMode.values().length];
        try {
            iArr3[LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_ABR.ordinal()] = 1;
        } catch (NoSuchFieldError e8) {
            CatcherTrace.reportThrowable(e8, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_CRF.ordinal()] = 2;
        } catch (NoSuchFieldError e9) {
            CatcherTrace.reportThrowable(e9, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_QP.ordinal()] = 3;
        } catch (NoSuchFieldError e10) {
            CatcherTrace.reportThrowable(e10, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        try {
            iArr3[LiteCamEncodeBitrateMode.LITECAM_ENCODE_BITRATE_VBR.ordinal()] = 4;
        } catch (NoSuchFieldError e11) {
            CatcherTrace.reportThrowable(e11, "c.b.cre.litecam.con55.LiteCamEncodeParamsKt$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
        }
        LIZJ = iArr3;
    }
}
