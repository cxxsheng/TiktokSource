package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

@ABKey("groupon_preload_opt_config")
/* renamed from: X.01It, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C353601It {
    public static final C353601It LIZ = new C353601It();
    public static final Map<String, Object> LIZIZ;
    public static final Map<String, C01KQ> LIZJ;

    static {
        Map<String, Object> map = (Map) ABManager.getInstance().getValueSafely(true, "groupon_preload_opt_config", 31744, Map.class, null);
        if (map == null) {
            map = null;
        }
        LIZIZ = map;
        LIZJ = new LinkedHashMap();
    }

    public static C01KQ LIZ(String str) {
        Set<String> setKeySet;
        Object objCreateFailure;
        Map map;
        long jValueOf;
        int iValueOf;
        Number number;
        Number number2;
        Map<String, C01KQ> map2 = LIZJ;
        if (map2.containsKey(str)) {
            return (C01KQ) ((LinkedHashMap) map2).get(str);
        }
        Map<String, Object> map3 = LIZIZ;
        if (map3 != null && (setKeySet = map3.keySet()) != null) {
            Iterator<T> it = setKeySet.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (Intrinsics.areEqual(next, str)) {
                    if (next != null) {
                        try {
                            Object obj = LIZIZ.get(next);
                            if (!(obj instanceof Map)) {
                                obj = null;
                            }
                            map = (Map) obj;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.bi.com.pre1.gro61", "gcon", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        if (map != null) {
                            C01KQ c01kq = new C01KQ(0L, 0);
                            Object obj2 = map.get("delay_time");
                            if ((obj2 instanceof Number) && (number2 = (Number) obj2) != null) {
                                jValueOf = Long.valueOf(number2.longValue());
                            } else {
                                jValueOf = 0L;
                            }
                            c01kq.LIZJ(jValueOf);
                            Object obj3 = map.get("valid_days");
                            if ((obj3 instanceof Number) && (number = (Number) obj3) != null) {
                                iValueOf = Integer.valueOf(number.intValue());
                            } else {
                                iValueOf = 0;
                            }
                            c01kq.LIZLLL(iValueOf);
                            LIZJ.put(str, c01kq);
                            return c01kq;
                        }
                        Result.m1866constructorimpl(null);
                        objCreateFailure = null;
                        Result.m1865boximpl(objCreateFailure);
                    }
                }
            }
        }
        return null;
    }
}
