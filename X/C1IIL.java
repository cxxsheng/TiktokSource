package X;

import Y.AObjectS140S0000000_50;
import Y.AObjectS142S0000000_52;
import Y.AObjectS53S0000000_52;
import com.GlobalProxyLancet;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.Random;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* renamed from: X.1IIL, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IIL {
    public static Keva LJ;
    public static final String LIZ = (String) AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(11));
    public static boolean LIZIZ = true;
    public static Integer LIZJ = null;
    public static boolean LIZLLL = false;
    public static final Keva LJFF = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepoSync("ab_repo_cold_boot", 1);
    public static boolean LJI = false;
    public static boolean LJII = false;

    public static boolean LJ() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(6))).booleanValue();
    }

    public static boolean LJFF() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS140S0000000_50(5))).booleanValue();
    }

    public static boolean LJI() {
        return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(2))).booleanValue();
    }

    public static boolean LJIIIIZZ() {
        if (LJII()) {
            return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(9))).booleanValue();
        }
        return false;
    }

    public static boolean LJIIJ() {
        if (LJII()) {
            return ((Boolean) AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(10))).booleanValue();
        }
        return false;
    }

    public static boolean LJIIJJI() {
        if (LJII()) {
            final int iLIZJ = LIZJ();
            return ((Boolean) AwemePaasTargetUtilsKt.call(new Function1() { // from class: X.1IIM
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    final int i = iLIZJ;
                    CallScope callScope = (CallScope) obj;
                    callScope.on(5, new Function0() { // from class: X.1IIN
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            boolean z;
                            int i2 = i;
                            if (i2 != 2 && i2 != 3) {
                                z = false;
                            } else {
                                z = true;
                            }
                            return Boolean.valueOf(z);
                        }
                    });
                    return callScope.onDefault(new AObjectS53S0000000_52(15));
                }
            })).booleanValue();
        }
        return false;
    }

    public static void LIZ() {
        int i = LJFF.getInt(LIZ, -1);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(8));
                        return;
                    }
                    return;
                }
                AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(7));
                return;
            }
            AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(6));
            return;
        }
        AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(5));
    }

    public static void LIZIZ() {
        int i = LJFF.getInt("key_jx_exp_opt_25_q2", -1);
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i == 3) {
                        AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(4));
                        return;
                    }
                    return;
                }
                AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(3));
                return;
            }
            AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(1));
            return;
        }
        AwemePaasTargetUtilsKt.call(new AObjectS142S0000000_52(0));
    }

    public static int LIZJ() {
        if (!LIZLLL) {
            Integer numLIZLLL = LIZLLL();
            LIZJ = numLIZLLL;
            if (numLIZLLL != null) {
                LJFF.storeInt(LIZ, numLIZLLL.intValue());
            }
            LIZLLL = true;
        }
        Integer num = LIZJ;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public static Integer LIZLLL() {
        int iNextInt = new Random().nextInt(1000);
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
        return null;
    }

    public static boolean LJII() {
        Keva repo = LJ;
        if (repo == null) {
            repo = Keva.getRepo("ab_repo_cold_boot");
            LJ = repo;
        }
        boolean zBooleanValue = false;
        if (repo.getInt("new_user_first_install", 0) == 0 && !(zBooleanValue = Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue())) {
            repo.storeInt("new_user_first_install", 1);
        }
        return zBooleanValue;
    }

    public static Boolean LJIIIZ() {
        if (LJII()) {
            boolean z = false;
            LJII = false;
            if (!LJI) {
                Integer numLIZLLL = LIZLLL();
                if (numLIZLLL != null) {
                    LJFF.storeInt("key_jx_exp_opt_25_q2", numLIZLLL.intValue());
                }
                if (numLIZLLL != null && (numLIZLLL.intValue() == 2 || numLIZLLL.intValue() == 3)) {
                    z = true;
                }
                LJII = z;
                LJI = true;
            }
            return Boolean.valueOf(LJII);
        }
        return null;
    }
}
