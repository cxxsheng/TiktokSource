package X;

import com.ss.android.ugc.aweme.basicmodule.bytesync.monitor.rarrivemonitor.UserArriveInfo;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c74, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1003550c74 {
    public static final ConcurrentHashMap<String, Long> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, C1003580c77> LIZIZ = new ConcurrentHashMap<>();

    public static long LIZJ(Long l) {
        if (l == null || l.longValue() <= 0) {
            return 0L;
        }
        return System.currentTimeMillis() - l.longValue();
    }

    public static C1005770cAe LIZIZ(String scene, String str) {
        UserArriveInfo userArriveInfoLIZJ;
        Intrinsics.checkNotNullParameter(scene, "scene");
        C1003580c77 c1003580c77 = LIZIZ.get(scene);
        if (c1003580c77 != null && (userArriveInfoLIZJ = c1003580c77.LIZJ()) != null && Intrinsics.areEqual(str, userArriveInfoLIZJ.getPoiId())) {
            return new C1005770cAe(LIZJ(userArriveInfoLIZJ.getFirstArriveTS()), LIZJ(Long.valueOf(userArriveInfoLIZJ.getNaturalDayFirstTS())), LIZJ(userArriveInfoLIZJ.getFirstArriveTSWithExp()), C547560LSt.LIZIZ(0, userArriveInfoLIZJ.getArriveTimes()));
        }
        return null;
    }

    public static void LIZ(Long l, String scene, String str, String str2, boolean z) {
        ConcurrentHashMap<String, Long> concurrentHashMap;
        Long l2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ConcurrentHashMap<String, C1003580c77> concurrentHashMap2 = LIZIZ;
        C1003580c77 c1003580c77 = concurrentHashMap2.get(scene);
        if (c1003580c77 == null) {
            c1003580c77 = new C1003580c77(scene);
            concurrentHashMap2.put(scene, c1003580c77);
        }
        String poiId = null;
        Integer numValueOf = null;
        if (z) {
            if (str != null && (l2 = (concurrentHashMap = LIZ).get(str)) != null) {
                long jLongValue = l2.longValue();
                concurrentHashMap.remove(str);
                if (str2 != null && l != null) {
                    UserArriveInfo userArriveInfoLIZJ = c1003580c77.LIZJ();
                    if (userArriveInfoLIZJ == null) {
                        c1003580c77.LIZ(jLongValue, l.longValue(), str2);
                        return;
                    }
                    if (Intrinsics.areEqual(userArriveInfoLIZJ.getPoiId(), str2)) {
                        long jLongValue2 = l.longValue();
                        if (!C1042450d7o.LIZLLL(1, userArriveInfoLIZJ.getNaturalDayFirstTS())) {
                            userArriveInfoLIZJ.setNaturalDayFirstTS(jLongValue);
                        }
                        Integer arriveTimes = userArriveInfoLIZJ.getArriveTimes();
                        if (arriveTimes != null) {
                            numValueOf = Integer.valueOf(C547560LSt.LIZIZ(0, arriveTimes) + 1);
                        }
                        userArriveInfoLIZJ.setArriveTimes(numValueOf);
                        if (System.currentTimeMillis() > C547560LSt.LIZJ(0L, userArriveInfoLIZJ.getExpirationTS())) {
                            if (System.currentTimeMillis() > jLongValue2) {
                                userArriveInfoLIZJ.setFirstArriveTSWithExp(0L);
                            } else {
                                userArriveInfoLIZJ.setExpirationTS(Long.valueOf(jLongValue));
                                userArriveInfoLIZJ.setFirstArriveTSWithExp(Long.valueOf(jLongValue));
                            }
                        } else {
                            userArriveInfoLIZJ.setExpirationTS(Long.valueOf(C547560LSt.LIZJ(0L, Long.valueOf(jLongValue2))));
                        }
                        C1003580c77.LIZJ.storeString(c1003580c77.LIZIZ(), GsonUtil.toJson(userArriveInfoLIZJ));
                        c1003580c77.LIZIZ = false;
                        return;
                    }
                    c1003580c77.LIZ(jLongValue, l.longValue(), str2);
                    return;
                }
                return;
            }
            return;
        }
        UserArriveInfo userArriveInfoLIZJ2 = c1003580c77.LIZJ();
        if (userArriveInfoLIZJ2 != null) {
            poiId = userArriveInfoLIZJ2.getPoiId();
        }
        if (!Intrinsics.areEqual(poiId, str2)) {
            return;
        }
        C1003580c77.LIZJ.storeString(c1003580c77.LIZIZ(), "");
        c1003580c77.LIZIZ = true;
    }
}
