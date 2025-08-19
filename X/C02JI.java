package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.ClientExpManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.security.SecureRandom;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.02JI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02JI {
    public static Integer LIZ;
    public static final Keva LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("ab_repo_cold_boot", 1);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public static void LIZ() {
        int i = LIZIZ.getInt("pad_new_user_performance_optimize", -1);
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ABManager.getInstance().getIntValue(true, "pad_new_user_performance_optimize_2", ClientExpManager.pad_new_user_performance_optimize_2());
                    return;
                }
                return;
            }
            ABManager.getInstance().getIntValue(true, "pad_new_user_performance_optimize_1", ClientExpManager.pad_new_user_performance_optimize_1());
            return;
        }
        ABManager.getInstance().getIntValue(true, "pad_new_user_performance_optimize_0", ClientExpManager.pad_new_user_performance_optimize_0());
    }

    public static boolean LIZJ() {
        Integer num = LIZ;
        if (num == null) {
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (IPadCommonServiceDelegate.INSTANCE.LJIIL() && LIZIZ() == 2) {
                return true;
            }
            return false;
        }
        if (num.intValue() == 2) {
            return true;
        }
        return false;
    }

    public static int LIZIZ() {
        Integer num;
        Keva keva = LIZIZ;
        Integer numValueOf = Integer.valueOf(keva.getInt("pad_new_user_performance_optimize", -1));
        LIZ = numValueOf;
        if (-1 == numValueOf.intValue() && LIZJ.compareAndSet(false, true)) {
            if (TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId())) {
                int iNextInt = new SecureRandom().nextInt(1000);
                int i = (int) (0 + 333.33334f);
                if (iNextInt < i) {
                    num = 0;
                } else {
                    int i2 = (int) (i + 333.33334f);
                    if (iNextInt < i2) {
                        num = 1;
                    } else if (iNextInt < ((int) (i2 + 333.33334f))) {
                        num = 2;
                    } else {
                        num = -1;
                    }
                }
                LIZ = num;
                keva.storeInt("pad_new_user_performance_optimize", num.intValue());
            } else {
                keva.storeInt("pad_new_user_performance_optimize", -2);
            }
        }
        return LIZ.intValue();
    }
}
