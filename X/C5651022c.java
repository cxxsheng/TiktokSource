package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.bullet.preloadv2.PreloadV2;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.util.List;

/* renamed from: X.022c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C5651022c {
    public static volatile boolean LIZ;
    public static volatile boolean LIZIZ;
    public static List<C5652022d> LIZJ;
    public static final Keva LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("gold_booster_preload", 1);
    public static final Gson LJ = new Gson();

    public static void LIZJ() {
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        callScope.getCallResult();
    }

    public static void LJFF() {
        List<C5652022d> list;
        String strLIZJ;
        if (LIZ && !LIZIZ && (list = LIZJ) != null && (!list.isEmpty())) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tryPreLoad: ");
            sb.append(FormatExtensionKtKt.toJSONString(LIZJ));
            ALog.i("GoldBoosterPreloadManager", StringBuilderCache.release(sb));
            List<C5652022d> list2 = LIZJ;
            if (list2 != null) {
                for (C5652022d c5652022d : list2) {
                    Integer numLIZLLL = c5652022d.LIZLLL();
                    if (numLIZLLL != null && numLIZLLL.intValue() == 0 && (strLIZJ = c5652022d.LIZJ()) != null && strLIZJ.length() != 0) {
                        PreloadV2.LIZ.getClass();
                        PreloadV2.LJFF(strLIZJ, "BDUG_BID");
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("preload schema:");
                        sb2.append(strLIZJ);
                        ALog.i("GoldBoosterPreloadManager", StringBuilderCache.release(sb2));
                    }
                }
            }
            LIZIZ = true;
        }
    }

    public static long LIZ(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("expire_time_");
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        return LIZLLL.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static String LIZIZ(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        long jLIZ = LIZ(str);
        long jLIZ2 = C1114080ezL.LIZ() / 1000;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request_info_");
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        String strRelease = StringBuilderCache.release(sb);
        if (jLIZ2 >= jLIZ) {
            return null;
        }
        return LIZLLL.getString(strRelease, null);
    }

    public static long LJ(String str) {
        String curUserId = AccountProxyService.userService().getCurUserId();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_expire_time_");
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        return LIZLLL.getLong(StringBuilderCache.release(sb), 0L);
    }

    public static Boolean LIZLLL(String str) {
        if (str == null) {
            return null;
        }
        String curUserId = AccountProxyService.userService().getCurUserId();
        if (C1114080ezL.LIZ() / 1000 >= LJ(str)) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("status_");
        sb.append(str);
        sb.append('_');
        sb.append(curUserId);
        return Boolean.valueOf(LIZLLL.getBoolean(StringBuilderCache.release(sb), false));
    }
}
