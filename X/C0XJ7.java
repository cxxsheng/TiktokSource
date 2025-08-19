package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.timemanager.TimeManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.SettingRedDotFrequencyControlExp;
import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XJ7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XJ7 {
    public static final Keva LIZ = Keva.getRepo("hp_side_bar_setting_manager");
    public static final Map<String, Integer> LIZIZ = new LinkedHashMap();
    public static final Map<String, Long> LIZJ = new LinkedHashMap();

    public static long LIZIZ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            TimeManager.INSTANCE.LIZ(AppContextManager.INSTANCE.getApplicationContext());
            serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        }
        if (serverTime <= 0) {
            C1BQX c1bqx = C1BQX.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("server time is ");
            sb.append(serverTime);
            sb.append(", use local time");
            c1bqx.LIZ("SettingFrequencyControlKeva", StringBuilderCache.release(sb));
            return System.currentTimeMillis();
        }
        return serverTime * 1000;
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("last_show_time_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("show_times_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static int LJ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Map<String, Integer> map = LIZIZ;
        Integer num = (Integer) ((LinkedHashMap) map).get(businessId);
        if (num != null) {
            return num.intValue();
        }
        int i = LIZ.getInt(LIZLLL(businessId), 0);
        map.put(businessId, Integer.valueOf(i));
        return i;
    }

    public static void LJFF(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        int iLJ = LJ(businessId) + 1;
        LIZIZ.put(businessId, Integer.valueOf(iLJ));
        Keva keva = LIZ;
        keva.storeInt(LIZLLL(businessId), iLJ);
        keva.storeLong(LIZJ(businessId), LIZIZ());
    }

    public static boolean LIZ(String businessId) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        int iLJ = LJ(businessId);
        Lazy lazy = SettingRedDotFrequencyControlExp.LIZJ;
        C0XJA c0xja = (C0XJA) lazy.getValue();
        if (c0xja == null) {
            c0xja = SettingRedDotFrequencyControlExp.LIZ;
        }
        if (iLJ < c0xja.LIZIZ()) {
            return true;
        }
        Map<String, Long> map = LIZJ;
        Long lValueOf = (Long) ((LinkedHashMap) map).get(businessId);
        if (lValueOf == null) {
            long j = LIZ.getLong(LIZJ(businessId), 0L);
            long jLIZ = SettingRedDotFrequencyControlExp.LIZIZ;
            if (jLIZ < 0) {
                C0XJA c0xja2 = (C0XJA) lazy.getValue();
                if (c0xja2 == null) {
                    c0xja2 = SettingRedDotFrequencyControlExp.LIZ;
                }
                jLIZ = c0xja2.LIZ();
                SettingRedDotFrequencyControlExp.LIZIZ = jLIZ;
            }
            lValueOf = Long.valueOf(j + jLIZ);
            map.put(businessId, lValueOf);
        }
        if (LIZIZ() < lValueOf.longValue()) {
            return false;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("canShow: true, because out of time, businessId: ");
        sb.append(businessId);
        c1bqx.LIZLLL("SettingFrequencyControlKeva", StringBuilderCache.release(sb));
        LIZIZ.remove(businessId);
        map.remove(businessId);
        Keva keva = LIZ;
        keva.erase(LIZLLL(businessId));
        keva.erase(LIZJ(businessId));
        return true;
    }
}
