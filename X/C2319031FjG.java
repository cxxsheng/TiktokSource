package X;

import Y.AObjectS140S0000000_50;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.experiment.LaunchCostOptAB;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;

/* renamed from: X.1FjG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2319031FjG {
    public static final AtomicBoolean LIZ = new AtomicBoolean(false);
    public static Integer LIZIZ = null;
    public static final Keva LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);

    public static boolean LIZLLL() {
        if (!LJ() && !LJFF()) {
            return false;
        }
        return true;
    }

    public static boolean LJ() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(43))).booleanValue();
    }

    public static boolean LJFF() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(44))).booleanValue();
    }

    public static Integer LIZJ() {
        int iNextInt = new SecureRandom().nextInt(1000);
        int i = (int) (0 + 250.0f);
        if (iNextInt < i) {
            return 0;
        }
        int i2 = (int) (i + 250.0f);
        if (iNextInt < i2) {
            return 1;
        }
        int i3 = (int) (i2 + 250.0f);
        if (iNextInt < i3) {
            return 2;
        }
        if (iNextInt < ((int) (i3 + 250.0f))) {
            return 3;
        }
        return -1;
    }

    public static void LIZ() {
        Keva keva = LIZJ;
        int i = keva.getInt("key_new_user_settings_fix_2024_q2", -1);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i <= -1) {
                            return;
                        }
                    } else {
                        AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(48));
                    }
                } else {
                    AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(47));
                }
            } else {
                AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(46));
            }
        } else {
            AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(45));
        }
        Lazy lazy = LaunchCostOptAB.LIZ;
        if ((((Number) lazy.getValue()).intValue() & 1) > 0 && (((Number) lazy.getValue()).intValue() & 2) > 0) {
            keva.storeInt("key_new_user_settings_fix_2024_q2", -2);
        }
    }

    public static int LIZIZ() {
        boolean z;
        if ((((Number) LaunchCostOptAB.LIZ.getValue()).intValue() & 1) > 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Keva keva = LIZJ;
            Integer numValueOf = Integer.valueOf(keva.getInt("key_new_user_settings_fix_2024_q2", -1));
            LIZIZ = numValueOf;
            if (-1 == numValueOf.intValue() && LIZ.compareAndSet(false, true)) {
                if (C1020003s3.LIZIZ(DeviceidManager.INSTANCE.tryGetDeviceId())) {
                    Integer numLIZJ = LIZJ();
                    LIZIZ = numLIZJ;
                    keva.storeInt("key_new_user_settings_fix_2024_q2", numLIZJ.intValue());
                } else {
                    keva.storeInt("key_new_user_settings_fix_2024_q2", -2);
                }
            }
            return LIZIZ.intValue();
        }
        if (LIZIZ == null) {
            if (!C1020003s3.LIZIZ(DeviceidManager.INSTANCE.tryGetDeviceId())) {
                LIZIZ = -1;
            } else {
                Keva keva2 = LIZJ;
                Integer numValueOf2 = Integer.valueOf(keva2.getInt("key_new_user_settings_fix_2024_q2", -1));
                LIZIZ = numValueOf2;
                if (numValueOf2.intValue() == -1 && LIZ.compareAndSet(false, true)) {
                    Integer numLIZJ2 = LIZJ();
                    LIZIZ = numLIZJ2;
                    keva2.storeInt("key_new_user_settings_fix_2024_q2", numLIZJ2.intValue());
                }
                C997103oM.LIZ.LIZIZ("get_did_no_did", Boolean.TRUE);
            }
        }
        Integer num = LIZIZ;
        if (num == null) {
            return -1;
        }
        return num.intValue();
    }
}
