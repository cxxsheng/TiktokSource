package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Ensure;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.reflect.TypeToken;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

@ABKey("life_feeds_saas_perf_opt")
/* renamed from: X.01dv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C422801dv {
    public static final C422801dv LIZ = new C422801dv();
    public static final Map<String, Set<C422901dw>> LIZIZ = new LinkedHashMap();
    public static final Map<C423701e4, Object> LIZJ;

    static {
        Object objCreateFailure;
        Map map;
        Collection<C422401dr> collectionValues;
        String strLIZIZ;
        JsonElement jsonElementLIZ;
        try {
            JsonElement jsonElement = (JsonElement) ABManager.getInstance().getValueSafely(true, "life_feeds_saas_perf_opt", 31744, JsonElement.class, null);
            objCreateFailure = null;
            if (jsonElement != null && (map = (Map) C021T.LIZIZ().fromJson(jsonElement, new TypeToken<Map<String, ? extends C422401dr>>() { // from class: X.01dx
            }.getType())) != null && (collectionValues = map.values()) != null) {
                for (C422401dr c422401dr : collectionValues) {
                    if (c422401dr != null && (strLIZIZ = c422401dr.LIZIZ()) != null) {
                        Map<String, Set<C422901dw>> map2 = LIZIZ;
                        Set<C422901dw> linkedHashSet = map2.get(strLIZIZ);
                        if (linkedHashSet == null) {
                            linkedHashSet = new LinkedHashSet<>();
                            map2.put(strLIZIZ, linkedHashSet);
                        }
                        Map<String, Integer> mapLIZJ = c422401dr.LIZJ();
                        if (mapLIZJ != null && !mapLIZJ.isEmpty()) {
                            for (Map.Entry<String, Integer> entry : c422401dr.LIZJ().entrySet()) {
                                Set<C422901dw> set = linkedHashSet;
                                String key = entry.getKey();
                                if (entry.getValue().intValue() == 1) {
                                    jsonElementLIZ = c422401dr.LIZ();
                                } else {
                                    jsonElementLIZ = null;
                                }
                                set.add(new C422901dw(key, jsonElementLIZ));
                            }
                        } else {
                            linkedHashSet.add(new C422901dw("default", c422401dr.LIZ()));
                        }
                    }
                }
                objCreateFailure = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.gue.per1.exp1.lif61", "<clinit>", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            Ensure.ensureNotReachHere(thM1869exceptionOrNullimpl);
        }
        LIZJ = new LinkedHashMap();
    }

    public static JsonElement LIZ(String scene, String key) {
        Object next;
        Object next2;
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(key, "key");
        Set set = (Set) ((LinkedHashMap) LIZIZ).get(key);
        if (set == null || set.isEmpty()) {
            return null;
        }
        Iterator it = set.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C422901dw) next).LIZ, scene)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C422901dw c422901dw = (C422901dw) next;
        if (c422901dw != null) {
            return c422901dw.LIZIZ;
        }
        Iterator it2 = set.iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (Intrinsics.areEqual(((C422901dw) next2).LIZ, "default")) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C422901dw c422901dw2 = (C422901dw) next2;
        if (c422901dw2 != null) {
            return c422901dw2.LIZIZ;
        }
        return null;
    }
}
