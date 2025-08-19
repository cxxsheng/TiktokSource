package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.motion.MotionSensitivity;
import com.bytedance.ies.motion.SensitivityParam;
import com.bytedance.ies.motion.UTurnParam;
import com.bytedance.ies.motion.config.MotionGlobalAlgorithmSetting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HQV, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HQV {
    public static MotionGlobalAlgorithmSetting LIZ;
    public static boolean LIZIZ;
    public static final MotionGlobalAlgorithmSetting LIZJ = new MotionGlobalAlgorithmSetting();

    public static MotionGlobalAlgorithmSetting LIZIZ() {
        if (!LIZIZ) {
            C2361851HQu.LIZLLL.getClass();
            String strLIZ = C2361851HQu.LIZJ.LIZ();
            if (strLIZ != null && strLIZ.length() != 0) {
                LIZIZ = true;
                try {
                    LIZ = (MotionGlobalAlgorithmSetting) new Gson().fromJson(strLIZ, MotionGlobalAlgorithmSetting.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.motion.ConfigCenter", "getGlobalAlgorithmSetting", "java/lang/Exception", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
        }
        return LIZ;
    }

    public static SensitivityParam LIZ(MotionSensitivity sensitivity, boolean z) {
        Pair pair;
        Intrinsics.checkNotNullParameter(sensitivity, "sensitivity");
        SensitivityParam sensitivityParam = new SensitivityParam();
        switch (C1HQW.LIZ[sensitivity.ordinal()]) {
            case 1:
                if (z) {
                    pair = TuplesKt.to(14, 3);
                    break;
                } else {
                    pair = TuplesKt.to(16, 0);
                    break;
                }
            case 2:
                if (z) {
                    pair = TuplesKt.to(13, 3);
                    break;
                } else {
                    pair = TuplesKt.to(15, 0);
                    break;
                }
            case 3:
                if (z) {
                    pair = TuplesKt.to(12, 3);
                    break;
                } else {
                    pair = TuplesKt.to(14, 0);
                    break;
                }
            case 4:
                if (z) {
                    pair = TuplesKt.to(11, 3);
                    break;
                } else {
                    pair = TuplesKt.to(13, 0);
                    break;
                }
            case 5:
                if (z) {
                    pair = TuplesKt.to(12, 2);
                    break;
                } else {
                    pair = TuplesKt.to(13, 0);
                    break;
                }
            case 6:
                if (z) {
                    pair = TuplesKt.to(11, 1);
                    break;
                } else {
                    pair = TuplesKt.to(11, 0);
                    break;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        sensitivityParam.setAccelerationThreshold(iIntValue);
        UTurnParam uTurnParam = new UTurnParam();
        uTurnParam.setUTurnThreshold(iIntValue2);
        sensitivityParam.setUTurnParam(uTurnParam);
        if (sensitivity == MotionSensitivity.MOST_EASY) {
            sensitivityParam.setMaxWindowSize(500L);
        }
        sensitivityParam.setOriginSensitivity$motionkit_release(sensitivity.getKey());
        return sensitivityParam;
    }
}
