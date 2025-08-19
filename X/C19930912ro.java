package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.portrait.api.PortraitSrcType;
import com.ss.android.portrait.api.PortraitType;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12ro, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19930912ro {
    public static boolean LIZ;
    public static boolean LJIIJJI;
    public static boolean LJIIL;
    public static boolean LJIILIIL;
    public static JSONObject LJIILL;
    public static String LJIILLIIL;
    public static C19930412rj LIZIZ = new C19930412rj();
    public static HashMap<String, HashSet<String>> LIZJ = new HashMap<>();
    public static HashMap<String, HashSet<String>> LIZLLL = new HashMap<>();
    public static HashMap<String, HashSet<String>> LJ = new HashMap<>();
    public static HashMap<String, HashSet<String>> LJFF = new HashMap<>();
    public static HashMap<String, HashSet<String>> LJI = new HashMap<>();
    public static final ConcurrentHashMap<String, AtomicInteger> LJII = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LJIIIIZZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, AtomicInteger> LJIIIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, Boolean> LJIIJ = new ConcurrentHashMap<>();
    public static final String LJIILJJIL = "portrait_usage_save_data_last";

    public static void LIZLLL() {
        String strLIZIZ;
        JSONObject jSONObjectLIZJ;
        if (LJIIL) {
            return;
        }
        LJIIL = true;
        try {
            HashMap<String, HashSet<String>> map = new HashMap<>();
            C19930612rl c19930612rlLIZ = C19930712rm.LIZ();
            LIZIZ.getClass();
            C1760580vo5 c1760580vo5LIZJ = c19930612rlLIZ.LIZJ(PortraitType.USER, "__src_config", "default", null);
            if (c1760580vo5LIZJ != null && (strLIZIZ = c1760580vo5LIZJ.LIZIZ()) != null && (jSONObjectLIZJ = C1760160vnP.LIZJ(strLIZIZ)) != null) {
                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String producer = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObjectLIZJ.optJSONArray(producer);
                    if (jSONArrayOptJSONArray != null) {
                        HashSet<String> hashSet = new HashSet<>();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            hashSet.add(jSONArrayOptJSONArray.optString(i));
                        }
                        Intrinsics.checkNotNullExpressionValue(producer, "producer");
                        map.put(producer, hashSet);
                    }
                }
            }
            LJFF = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.por.api.con7.PortraitControlHelper", "checkAndUpdateSrc", "java/lang/Throwable", ProfileManager.VERSION);
            LJFF = new HashMap<>();
        }
    }

    public static void LJ() {
        String strLIZIZ;
        JSONObject jSONObjectLIZJ;
        if (LJIILIIL) {
            return;
        }
        LJIILIIL = true;
        try {
            HashMap<String, HashSet<String>> map = new HashMap<>();
            C19930612rl c19930612rlLIZ = C19930712rm.LIZ();
            LIZIZ.getClass();
            C1760580vo5 c1760580vo5LIZJ = c19930612rlLIZ.LIZJ(PortraitType.USER, "__type_config", "default", null);
            if (c1760580vo5LIZJ != null && (strLIZIZ = c1760580vo5LIZJ.LIZIZ()) != null && (jSONObjectLIZJ = C1760160vnP.LIZJ(strLIZIZ)) != null) {
                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String type = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObjectLIZJ.optJSONArray(type);
                    if (jSONArrayOptJSONArray != null) {
                        HashSet<String> hashSet = new HashSet<>();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            hashSet.add(jSONArrayOptJSONArray.optString(i));
                        }
                        Intrinsics.checkNotNullExpressionValue(type, "type");
                        map.put(type, hashSet);
                    }
                }
            }
            LJI = map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.por.api.con7.PortraitControlHelper", "checkAndUpdateType", "java/lang/Throwable", ProfileManager.VERSION);
            LJI = new HashMap<>();
        }
    }

    public static void LIZIZ() throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
        Keva kevaLIZ;
        Keva kevaLIZ2;
        if (!LIZIZ.LIZIZ) {
            return;
        }
        LJIILLIIL = new SimpleDateFormat("yyyyMMdd", Locale.getDefault()).format(new Date());
        String str = LJIILJJIL;
        String string = null;
        if (str != null && (kevaLIZ2 = C19908912oG.LIZ()) != null) {
            string = kevaLIZ2.getString(str, null);
        }
        JSONObject jSONObjectLIZJ = C1760160vnP.LIZJ(string);
        if (jSONObjectLIZJ != null) {
            if (!Intrinsics.areEqual(jSONObjectLIZJ.optString("date"), LJIILLIIL)) {
                if (str != null && (kevaLIZ = C19908912oG.LIZ()) != null) {
                    kevaLIZ.erase(str);
                }
                JSONObject jSONObjectOptJSONObject = jSONObjectLIZJ.optJSONObject("strategy_usage");
                String str2 = "{}";
                if (jSONObjectOptJSONObject == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject)) == null) {
                    strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "{}";
                }
                jSONObjectLIZJ.put("strategy_usage", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                JSONObject jSONObjectOptJSONObject2 = jSONObjectLIZJ.optJSONObject("default_usage");
                if (jSONObjectOptJSONObject2 != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectOptJSONObject2)) != null) {
                    str2 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2;
                }
                jSONObjectLIZJ.put("default_usage", str2);
                InterfaceC19929512ra interfaceC19929512raLIZ = C19932912s8.LIZ();
                if (interfaceC19929512raLIZ != null) {
                    interfaceC19929512raLIZ.reportEvent("portrait_usage_monitor", jSONObjectLIZJ);
                }
            } else {
                LJIILL = jSONObjectLIZJ;
            }
        }
        if (LJIILL == null) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("date", LJIILLIIL);
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject.put("strategy_usage", jSONObject2);
            jSONObject.put("default_usage", jSONObject3);
            LJIILL = jSONObject;
        }
    }

    public static void LIZJ() {
        String strLIZIZ;
        JSONObject jSONObjectLIZJ;
        if (LJIIJJI) {
            return;
        }
        boolean z = true;
        LJIIJJI = true;
        try {
            HashMap<String, HashSet<String>> map = new HashMap<>();
            HashMap<String, HashSet<String>> map2 = new HashMap<>();
            HashMap<String, HashSet<String>> map3 = new HashMap<>();
            C19930612rl c19930612rlLIZ = C19930712rm.LIZ();
            LIZIZ.getClass();
            C1760580vo5 c1760580vo5LIZJ = c19930612rlLIZ.LIZJ(PortraitType.USER, "__rule_config", "default", null);
            if (c1760580vo5LIZJ != null && (strLIZIZ = c1760580vo5LIZJ.LIZIZ()) != null && (jSONObjectLIZJ = C1760160vnP.LIZJ(strLIZIZ)) != null) {
                LIZLLL();
                if (LJFF.isEmpty()) {
                    z = false;
                }
                Set setEmptySet = (HashSet) LJFF.get(PortraitSrcType.VideoPortrait.getSrc());
                if (setEmptySet == null) {
                    setEmptySet = SetsKt__SetsKt.emptySet();
                }
                Set setEmptySet2 = (HashSet) LJFF.get(PortraitSrcType.AdVideoPortrait.getSrc());
                if (setEmptySet2 == null) {
                    setEmptySet2 = SetsKt__SetsKt.emptySet();
                }
                Iterator<String> itKeys = jSONObjectLIZJ.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
                while (itKeys.hasNext()) {
                    String strategy = itKeys.next();
                    JSONArray jSONArrayOptJSONArray = jSONObjectLIZJ.optJSONArray(strategy);
                    if (jSONArrayOptJSONArray != null) {
                        HashSet<String> hashSet = new HashSet<>();
                        HashSet<String> hashSet2 = new HashSet<>();
                        HashSet<String> hashSet3 = new HashSet<>();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i = 0; i < length; i++) {
                            String strOptString = jSONArrayOptJSONArray.optString(i);
                            hashSet.add(strOptString);
                            if (z) {
                                if (!setEmptySet.contains(strOptString) && !setEmptySet2.contains(strOptString)) {
                                    hashSet2.add(strOptString);
                                } else {
                                    hashSet3.add(strOptString);
                                }
                            }
                        }
                        Intrinsics.checkNotNullExpressionValue(strategy, "strategy");
                        map.put(strategy, hashSet);
                        map2.put(strategy, hashSet2);
                        map3.put(strategy, hashSet3);
                    }
                }
                if (!z) {
                    map2 = map;
                    map3 = map;
                }
            }
            LIZJ = map;
            LIZLLL = map2;
            LJ = map3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.por.api.con7.PortraitControlHelper", "checkAndUpdateRule", "java/lang/Throwable", ProfileManager.VERSION);
            LIZIZ.LIZ = false;
            LIZJ = new HashMap<>();
        }
    }

    public static boolean LJI(String str) {
        if (str != null && str.length() != 0 && !Intrinsics.areEqual(str, "default")) {
            return false;
        }
        return true;
    }

    public static void LIZ(C19930412rj config) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (LIZ) {
            return;
        }
        boolean z = true;
        try {
            LIZ = true;
            LIZIZ = config;
            if (!config.LIZIZ || Random.Default.nextFloat() >= config.LIZJ) {
                z = false;
            }
            config.LIZLLL = z;
            if (LIZJ.isEmpty() && LJIIJJI) {
                LJIIJJI = false;
            }
            if (LJFF.isEmpty() && LJIIL) {
                LJIIL = false;
            }
            if (LJI.isEmpty() && LJIILIIL) {
                LJIILIIL = false;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.por.api.con7.PortraitControlHelper", "checkAndInit", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LJFF(String str) {
        if (LIZIZ.LIZLLL && str != null && !LJI(str)) {
            LIZJ();
            ConcurrentHashMap<String, AtomicInteger> concurrentHashMap = LJII;
            AtomicInteger atomicInteger = concurrentHashMap.get(str);
            if (atomicInteger == null) {
                concurrentHashMap.put(str, new AtomicInteger(1));
            } else {
                atomicInteger.incrementAndGet();
            }
            ConcurrentHashMap<String, Boolean> concurrentHashMap2 = LJIIIIZZ;
            Boolean bool = concurrentHashMap2.get(str);
            if (bool == null || Intrinsics.areEqual(bool, Boolean.TRUE)) {
                concurrentHashMap2.put(str, Boolean.valueOf(!LIZJ.containsKey(str)));
            }
        }
    }

    public static boolean LJII(String key, PortraitSrcType src) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(src, "src");
        LIZLLL();
        HashSet<String> hashSet = LJFF.get(src.getSrc());
        if (hashSet != null) {
            return hashSet.contains(key);
        }
        return false;
    }

    public static HashSet LJIIIIZZ(String str, PortraitType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        LIZJ();
        if (str != null) {
            int i = C19930512rk.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    return LIZJ.get(str);
                }
                return LJ.get(str);
            }
            return LIZLLL.get(str);
        }
        return null;
    }
}
