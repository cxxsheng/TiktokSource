package X;

import android.text.TextUtils;
import android.util.Pair;
import androidx.arch.core.util.Function;
import com.byted.cast.common.CommonOptionConstants;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ad.splash.core.event.SplashMonitorEventManager;
import com.ss.android.ad.splash.utils.NetworkUtils;
import com.ss.android.ad.splash.utils.SplashAdLogger;
import java.util.Calendar;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.18WT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18WT {
    public static void LIZ(C18YD c18yd) {
        C21353218ad c21353218ad;
        C18YK c18yk;
        C21363818cL c21363818cL = c18yd.p;
        if (c21363818cL != null) {
            C21368618d7 c21368618d7 = c21363818cL.LJIIL;
            if (((c21368618d7 != null && (c18yk = c21368618d7.LIZLLL) != null && c18yk.LIZ == 1) || (((c21353218ad = c21363818cL.LJIJI) != null && c21353218ad.LIZ == 1) || c21363818cL.LIZ == 9999)) && C18WZ.LJIJ == 1 && C18WZ.LJJIJIL != null) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                SplashAdLogger.PICK.aLogI("splashDisplayManager", "check and make sure lynx env init", 0L);
                ((C18ON) C18WZ.LJJIJIL).LIZ();
                Lazy<SplashMonitorEventManager> lazy = SplashMonitorEventManager.LJ;
                C21331618Tf.LIZ().getClass();
                HashMap map = new HashMap();
                map.put("duration", Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis)));
                SplashMonitorEventManager.LIZ("bdas_lynx_initialize_sdk_monitor", map);
            }
        }
    }

    public static boolean LIZLLL(final C18YD c18yd) {
        if (c18yd.LJJJJI()) {
            final C18TM c18tm = C18WZ.LJIILLIIL;
            if (c18tm != null && !TextUtils.isEmpty(c18yd.M)) {
                if (((Boolean) C18XD.LIZ("service_splash_origin_operation", "duration_is_origin_splash_ad_play_ready", new Function<Object, Boolean>() { // from class: X.18Vz
                    @Override // androidx.arch.core.util.Function
                    public final Boolean apply(Object obj) {
                        if (C18WZ.LIZLLL().LJIJJ) {
                            return Boolean.valueOf(((C18TL) c18tm).LIZ(c18yd));
                        }
                        c18tm.getClass();
                        return Boolean.FALSE;
                    }
                })).booleanValue()) {
                    C18W1.LIZIZ().LIZ(2009, c18yd.k);
                    SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "端上确认可以展示原生开屏广告", c18yd.k);
                    return true;
                }
                C18W1.LIZIZ().LIZ(2010, c18yd.k);
            } else {
                SplashAdLogger.DEFAULT.w("SplashAdDisplayCommonUtil", "不支持原生开屏或原生开屏数据缺少 splash_ad_id");
            }
            SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "端上拒绝展示原生开屏广告", c18yd.k);
            return false;
        }
        if (C21342318Xi.LJJII(c18yd)) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "普通广告资源已存在且数据合法，可以用来展示", c18yd.k);
            return true;
        }
        SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "普通广告资源不存在或数据不合，不能用来展示", c18yd.k);
        C18W1.LIZIZ().LIZ(2011, c18yd.k);
        return false;
    }

    public static Pair<Boolean, Integer> LIZIZ(C18YD c18yd, boolean z) {
        int i;
        int iLIZ;
        int i2;
        String[] strArrLJIIIIZZ;
        int i3 = c18yd.p2;
        if (i3 != 0) {
            if (C18WZ.LJIILL) {
                if (i3 != 1) {
                    return new Pair<>(Boolean.FALSE, Integer.valueOf(CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED));
                }
            } else if (i3 != 2) {
                return new Pair<>(Boolean.FALSE, Integer.valueOf(CommonOptionConstants.OPTION_SET_FILE_LOG_ENABLED));
            }
        }
        if (C18WZ.LIZLLL().LJJ && (strArrLJIIIIZZ = C18WR.LJII().LJIIIIZZ()) != null) {
            for (String str : strArrLJIIIIZZ) {
                if (str != null && str.equals(c18yd.N)) {
                    SplashAdLogger splashAdLogger = SplashAdLogger.PICK;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(str);
                    sb.append("广告重复展示");
                    splashAdLogger.aLogI("SplashAdDisplayCommonUtil", StringBuilderCache.release(sb), 0L);
                    return new Pair<>(Boolean.FALSE, 10027);
                }
            }
        }
        if (!c18yd.LJJJJJL()) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "广告数据不合法", 0L);
            return new Pair<>(Boolean.FALSE, 10004);
        }
        int i4 = c18yd.H0;
        if (i4 != 0 && c18yd.L0 >= i4) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "广告展示超过单个广告最大次数", 0L);
            return new Pair<>(Boolean.FALSE, 10005);
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (c18yd.LJIIZILJ() > jCurrentTimeMillis) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "广告未到展示时间", c18yd.k);
            i2 = 10009;
        } else if (c18yd.LJJIL() < jCurrentTimeMillis) {
            SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "广告已过期", c18yd.k);
            i2 = 10008;
        } else {
            List<Long> list = c18yd.A;
            if (list != null && list.size() > 0) {
                int i5 = Calendar.getInstance().get(11);
                for (int i6 = 0; i6 < list.size(); i6++) {
                    long jLongValue = list.get(i6).longValue();
                    long j = i5;
                    if (jLongValue >= 0 && jLongValue < 24 && j == jLongValue) {
                        SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "在指定时间段内需要被屏蔽", c18yd.k);
                        i2 = 10021;
                    }
                }
            }
            InterfaceC21334018Ud interfaceC21334018Ud = C18WZ.LJJIIJZLJL;
            if (interfaceC21334018Ud != null) {
                C21333918Uc c21333918Uc = (C21333918Uc) interfaceC21334018Ud;
                c21333918Uc.LIZIZ.getClass();
                c21333918Uc.LIZIZ.getClass();
            }
            InterfaceC21334018Ud interfaceC21334018Ud2 = C18WZ.LJJIIJZLJL;
            if (interfaceC21334018Ud2 != null && !((C21333918Uc) interfaceC21334018Ud2).LIZ()) {
                SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "业务方拦截了这个广告", c18yd.k);
                return new Pair<>(Boolean.FALSE, 10006);
            }
            if (!LIZLLL(c18yd)) {
                if (!c18yd.LJJJJI() && z && c18yd.H1 && (iLIZ = NetworkUtils.LIZ(C18WZ.LJII)) != 0) {
                    SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "开始实时加载素材", c18yd.k);
                    C18XQ.LJI().getClass();
                    C18XQ.LJ(c18yd, iLIZ);
                    if (LIZLLL(c18yd)) {
                        c18yd.L1 = true;
                        C18WP.LIZ().LIZJ.put("is_rt_creative", 1);
                        return new Pair<>(Boolean.TRUE, 0);
                    }
                }
                SplashAdLogger.PICK.aLogI("SplashAdDisplayCommonUtil", "普通开屏数据不存在或者原生开屏不合符展示条件", 0L);
                if (c18yd.LJJJJI()) {
                    i = 10015;
                } else {
                    i = 10010;
                }
                return new Pair<>(Boolean.FALSE, Integer.valueOf(i));
            }
            if (z) {
                C18WP.LIZ().LIZJ.put("is_rt_creative", 0);
            }
            c18yd.L1 = false;
            return new Pair<>(Boolean.TRUE, 0);
        }
        return new Pair<>(Boolean.FALSE, Integer.valueOf(i2));
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00b3 A[Catch: NumberFormatException -> 0x00be, TRY_LEAVE, TryCatch #0 {NumberFormatException -> 0x00be, blocks: (B:11:0x0040, B:13:0x0061, B:15:0x0069, B:17:0x006c, B:18:0x0086, B:20:0x0089, B:22:0x008e, B:28:0x00a4, B:31:0x00b3, B:27:0x00a1), top: B:54:0x0040 }] */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00d7 A[EDGE_INSN: B:57:0x00d7->B:35:0x00d7 BREAK  A[LOOP:0: B:7:0x0028->B:59:0x0028], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.util.Pair LIZJ(long r18, java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 334
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C18WT.LIZJ(long, java.util.Map):android.util.Pair");
    }
}
