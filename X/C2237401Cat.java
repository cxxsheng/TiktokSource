package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cat, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237401Cat {
    public static final Map<String, C2237421Cav> LIZ = new LinkedHashMap();
    public static final C2237421Cav LIZIZ = new C2237421Cav();

    public static void LJ(C1695330u6q c1695330u6q, String str) {
        String str2;
        long jLongValue;
        long jLongValue2;
        long jLongValue3;
        long jLongValue4;
        long jLongValue5;
        long jLongValue6;
        String str3;
        if (str != null && (!TextUtils.isEmpty(str)) && c1695330u6q != null && (str2 = c1695330u6q.LIZ) != null && (!TextUtils.isEmpty(str2))) {
            String strLIZJ = LIZJ(str, str2, false);
            Map<String, C2237421Cav> map = LIZ;
            C2237421Cav c2237421Cav = (C2237421Cav) ((LinkedHashMap) map).get(strLIZJ);
            if (c2237421Cav == null) {
                return;
            }
            Long lValueOf = Long.valueOf(c2237421Cav.LJI - c2237421Cav.LJFF);
            long jLongValue7 = lValueOf.longValue();
            if (0 <= jLongValue7 && jLongValue7 < 20001) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = -1;
            }
            Long lValueOf2 = Long.valueOf(c2237421Cav.LJII - c2237421Cav.LJFF);
            long jLongValue8 = lValueOf2.longValue();
            if (0 <= jLongValue8 && jLongValue8 < 20001) {
                jLongValue2 = lValueOf2.longValue();
            } else {
                jLongValue2 = -1;
            }
            Long lValueOf3 = Long.valueOf(c2237421Cav.LJIIIIZZ - c2237421Cav.LJFF);
            long jLongValue9 = lValueOf3.longValue();
            if (0 <= jLongValue9 && jLongValue9 < 20001) {
                jLongValue3 = lValueOf3.longValue();
            } else {
                jLongValue3 = -1;
            }
            Long lValueOf4 = Long.valueOf(c2237421Cav.LJIIIZ - c2237421Cav.LJFF);
            long jLongValue10 = lValueOf4.longValue();
            if (0 <= jLongValue10 && jLongValue10 < 20001) {
                jLongValue4 = lValueOf4.longValue();
            } else {
                jLongValue4 = -1;
            }
            Long lValueOf5 = Long.valueOf(c2237421Cav.LJIIJ - c2237421Cav.LJFF);
            long jLongValue11 = lValueOf5.longValue();
            if (0 <= jLongValue11 && jLongValue11 < 20001) {
                jLongValue5 = lValueOf5.longValue();
            } else {
                jLongValue5 = -1;
            }
            Long lValueOf6 = Long.valueOf(c2237421Cav.LJIIJJI - c2237421Cav.LJFF);
            long jLongValue12 = lValueOf6.longValue();
            if (0 <= jLongValue12 && jLongValue12 < 20001) {
                jLongValue6 = lValueOf6.longValue();
            } else {
                jLongValue6 = -1;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c2237421Cav.LIZJ);
            linkedHashMap.put("aweme_id", c2237421Cav.LIZLLL);
            linkedHashMap.put("previous_page", c2237421Cav.LIZ);
            linkedHashMap.put("enter_from", c2237421Cav.LIZIZ);
            if (c2237421Cav.LJ) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("with_preload", str3);
            linkedHashMap.put("sdk_load_ad_success", String.valueOf(jLongValue));
            linkedHashMap.put("sdk_show_ad_start", String.valueOf(jLongValue3));
            linkedHashMap.put("sdk_show_ad_success", String.valueOf(jLongValue4));
            linkedHashMap.put("sdk_show_ad_on_show", String.valueOf(jLongValue6));
            if (jLongValue2 != -1) {
                linkedHashMap.put("sdk_load_ad_fail", String.valueOf(jLongValue2));
                linkedHashMap.put("error_code", String.valueOf(c2237421Cav.LJIIL));
                linkedHashMap.put("error_msg", c2237421Cav.LJIILIIL);
            }
            if (jLongValue5 != -1) {
                linkedHashMap.put("sdk_show_ad_fail", String.valueOf(jLongValue5));
                linkedHashMap.put("error_code", String.valueOf(c2237421Cav.LJIIL));
                linkedHashMap.put("error_msg", c2237421Cav.LJIILIIL);
            }
            C1697090u9g.LJIILJJIL(c2237421Cav.LIZIZ, "ad_charge_performance_monitor", linkedHashMap, null, c1695330u6q);
            map.remove(strLIZJ);
        }
    }

    public static String LIZJ(String str, String str2, boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        sb.append('_');
        sb.append(z);
        return StringBuilderCache.release(sb);
    }

    public static C2237421Cav LIZIZ(String str, String str2, boolean z) {
        if (str != null && (!TextUtils.isEmpty(str))) {
            if (str2 != null && (!TextUtils.isEmpty(str2))) {
                C2237421Cav c2237421Cav = (C2237421Cav) ((LinkedHashMap) LIZ).get(LIZJ(str, str2, z));
                if (c2237421Cav == null) {
                    return LIZIZ;
                }
                return c2237421Cav;
            }
            return LIZIZ;
        }
        return LIZIZ;
    }

    public static void LIZLLL(String str, C1695330u6q c1695330u6q, boolean z) {
        String str2;
        long jLongValue;
        long jLongValue2;
        String str3;
        if (str != null && (!TextUtils.isEmpty(str)) && c1695330u6q != null && (str2 = c1695330u6q.LIZ) != null && (!TextUtils.isEmpty(str2))) {
            String strLIZJ = LIZJ(str, str2, z);
            Map<String, C2237421Cav> map = LIZ;
            C2237421Cav c2237421Cav = (C2237421Cav) ((LinkedHashMap) map).get(strLIZJ);
            if (c2237421Cav == null) {
                return;
            }
            Long lValueOf = Long.valueOf(c2237421Cav.LJI - c2237421Cav.LJFF);
            long jLongValue3 = lValueOf.longValue();
            if (0 <= jLongValue3 && jLongValue3 < 20001) {
                jLongValue = lValueOf.longValue();
            } else {
                jLongValue = -1;
            }
            Long lValueOf2 = Long.valueOf(c2237421Cav.LJII - c2237421Cav.LJFF);
            long jLongValue4 = lValueOf2.longValue();
            if (0 <= jLongValue4 && jLongValue4 < 20001) {
                jLongValue2 = lValueOf2.longValue();
            } else {
                jLongValue2 = -1;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(c2237421Cav.LIZJ);
            linkedHashMap.put("aweme_id", c2237421Cav.LIZLLL);
            linkedHashMap.put("previous_page", c2237421Cav.LIZ);
            linkedHashMap.put("enter_from", c2237421Cav.LIZIZ);
            linkedHashMap.put("sdk_load_ad_success", String.valueOf(jLongValue));
            if (z) {
                str3 = ProfileManager.VERSION;
            } else {
                str3 = "0";
            }
            linkedHashMap.put("is_preload", str3);
            if (jLongValue2 != -1) {
                linkedHashMap.put("sdk_load_ad_fail", String.valueOf(jLongValue2));
                linkedHashMap.put("error_code", String.valueOf(c2237421Cav.LJIIL));
                linkedHashMap.put("error_msg", c2237421Cav.LJIILIIL);
            }
            C1697090u9g.LJIILJJIL(c2237421Cav.LIZIZ, "ad_load_performance_monitor", linkedHashMap, null, c1695330u6q);
            if (z) {
                map.remove(strLIZJ);
            } else {
                if (jLongValue2 == -1) {
                    return;
                }
                LJ(c1695330u6q, str);
            }
        }
    }

    public static C2237421Cav LIZ(String str, String str2, Map logMap, boolean z) {
        Intrinsics.checkNotNullParameter(logMap, "logMap");
        if (str != null && (!TextUtils.isEmpty(str))) {
            if (str2 != null && (!TextUtils.isEmpty(str2))) {
                String strLIZJ = LIZJ(str, str2, z);
                Map<String, C2237421Cav> map = LIZ;
                if (((LinkedHashMap) map).get(strLIZJ) != null) {
                    map.remove(strLIZJ);
                }
                C2237421Cav c2237421Cav = new C2237421Cav();
                c2237421Cav.LIZIZ = str;
                c2237421Cav.LIZLLL = str2;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.putAll(logMap);
                c2237421Cav.LIZJ = linkedHashMap;
                map.put(strLIZJ, c2237421Cav);
                return c2237421Cav;
            }
            return LIZIZ;
        }
        return LIZIZ;
    }
}
