package X;

import androidx.lifecycle.LiveData;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.host_api.cloudgame.IFeatureService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.FeatureHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.125z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C197424125z {
    public static String LIZIZ(String str) {
        String strRelease;
        if (!Intrinsics.areEqual(str, "game_id")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("xplay_game_");
            sb.append(str);
            strRelease = StringBuilderCache.release(sb);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("xplay_");
            sb2.append(str);
            strRelease = StringBuilderCache.release(sb2);
        }
        FeatureHelper.i.add(strRelease);
        return strRelease;
    }

    public static C197441126q LJII(Map map) {
        Number number;
        int iIntValue;
        String str;
        String str2;
        Number number2;
        if (map == null) {
            return null;
        }
        C197441126q c197441126q = new C197441126q();
        Object obj = map.get("expect_bitrate");
        if (obj instanceof Number) {
            number = (Number) obj;
        } else {
            number = null;
        }
        int iIntValue2 = 0;
        if (number != null) {
            iIntValue = number.intValue();
        } else {
            iIntValue = 0;
        }
        c197441126q.LJ(iIntValue);
        Object obj2 = map.get("expect_fps");
        if ((obj2 instanceof Number) && (number2 = (Number) obj2) != null) {
            iIntValue2 = number2.intValue();
        }
        c197441126q.LJFF(iIntValue2);
        Object obj3 = map.get("expect_resolution");
        if (obj3 instanceof String) {
            str = (String) obj3;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        c197441126q.LJII(str);
        Object obj4 = map.get("expect_pod_type");
        if ((obj4 instanceof String) && (str2 = (String) obj4) != null) {
            str3 = str2;
        }
        c197441126q.LJI(str3);
        return c197441126q;
    }

    public static JSONObject LJ(String str) {
        Map map;
        boolean z;
        LiveData liveDataPi;
        if (new SettingKey<Boolean>() { // from class: X.0Fqh
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && str != null) {
            try {
                IFeatureService iFeatureService = FeatureHelper.h;
                boolean z2 = false;
                LIZ(str, false);
                IFeatureService iFeatureService2 = FeatureHelper.h;
                if (iFeatureService2 != null && (liveDataPi = iFeatureService2.pi(MapsKt__MapsKt.emptyMap(), "xplay_game_static_perf_config", false)) != null) {
                    map = (Map) liveDataPi.getValue();
                } else {
                    map = null;
                }
                C197441126q c197441126qLJII = LJII(map);
                if (c197441126qLJII != null && c197441126qLJII.LIZ() > 0 && c197441126qLJII.LIZIZ() > 0) {
                    if (c197441126qLJII.LIZLLL().length() > 0) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        JSONObject jSONObject = FeatureHelper.k;
                        jSONObject.put("expect_kbps", c197441126qLJII.LIZ());
                        jSONObject.put("expect_fps", c197441126qLJII.LIZIZ());
                        jSONObject.put("expect_resolution", c197441126qLJII.LIZLLL());
                        if (c197441126qLJII.LIZJ().length() > 0) {
                            z2 = true;
                        }
                        if (z2) {
                            jSONObject.put("expect_pod_type", c197441126qLJII.LIZJ());
                        }
                    }
                }
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.pe.fea6", "gincon", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            return FeatureHelper.k;
        }
        return new JSONObject();
    }

    public static void LIZ(String str, boolean z) {
        Map<String, String> mapLJJJJZI;
        if (FeatureHelper.j && !z) {
            return;
        }
        C124W c124wLIZ = C197349123c.LIZ(str);
        if (c124wLIZ != null) {
            mapLJJJJZI = c124wLIZ.LJJJJZI();
        } else {
            mapLJJJJZI = null;
        }
        LJI(str, mapLJJJJZI);
        FeatureHelper.j = true;
    }

    public static void LJI(String str, Map map) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                IFeatureService iFeatureService = FeatureHelper.h;
                LJFF((String) entry.getKey(), (String) entry.getValue(), IFeatureService.FeatureType.MONITOR);
            }
            LJFF("xplay_game_id", str, IFeatureService.FeatureType.DYNAMIC_MONITOR);
        }
    }

    public static void LJFF(String key, String str, IFeatureService.FeatureType type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        String strLIZIZ = LIZIZ(key);
        IFeatureService iFeatureService = FeatureHelper.h;
        if (iFeatureService != null) {
            iFeatureService.qi(strLIZIZ, str, type);
        }
    }

    public static Map LIZLLL(String gameId, String factorName, Map map) {
        Object objOi;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(factorName, "factorName");
        try {
            IFeatureService iFeatureService = FeatureHelper.h;
            LIZ(gameId, false);
            LJI(gameId, map);
            Object objEmptyMap = MapsKt__MapsKt.emptyMap();
            LIZ(gameId, false);
            IFeatureService iFeatureService2 = FeatureHelper.h;
            if (iFeatureService2 != null && (objOi = iFeatureService2.oi(objEmptyMap, factorName)) != null) {
                objEmptyMap = objOi;
            }
            return (Map) objEmptyMap;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.pe.fea6", "gfac1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static Object LIZJ(String gameId, String factorName, Class cls, Map map) {
        String strLIZ;
        Intrinsics.checkNotNullParameter(gameId, "gameId");
        Intrinsics.checkNotNullParameter(factorName, "factorName");
        try {
            IFeatureService iFeatureService = FeatureHelper.h;
            Map mapLIZLLL = LIZLLL(gameId, factorName, map);
            Gson gson = new Gson();
            if (mapLIZLLL == null) {
                strLIZ = null;
            } else {
                strLIZ = C1753206n1.LIZ(mapLIZLLL);
            }
            return gson.fromJson(strLIZ, cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.pe.fea6", "gfac1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }
}
