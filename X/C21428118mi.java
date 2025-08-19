package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18mi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21428118mi {
    public static final /* synthetic */ int LIZ = 0;

    public static void LJIIIZ(Map ruleMap) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
        InterfaceC547201xz interfaceC547201xz = C21428418ml.LIZJ;
        if (interfaceC547201xz != null) {
            Object obj = ruleMap.get("spider_unique_event_name");
            if ((obj instanceof String) && ((CharSequence) obj).length() != 0) {
                LIZLLL(ruleMap, false);
                String str = (String) obj;
                C21427318ma.LJ.getClass();
                Map<String, Object> businessData = C21426018mN.LIZ(str).getBusinessData();
                Object obj2 = null;
                if (TypeIntrinsics.isMutableMap(ruleMap)) {
                    ruleMap.remove("spider_unique_event_name");
                    try {
                        objCreateFailure = new JSONObject(businessData);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "sendOfflineCommonEvent", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure)) {
                        obj2 = objCreateFailure;
                    }
                    JSONObject jSONObject = (JSONObject) obj2;
                    if (jSONObject != null) {
                        LIZJ(ruleMap, jSONObject, false);
                        C21428218mj.LJ(C21428218mj.LIZIZ(ruleMap));
                    }
                    interfaceC547201xz.LIZ(str, ruleMap);
                }
            }
        }
    }

    public static void LJIIIIZZ(Map ruleMap) {
        Object objCreateFailure;
        String strLIZJ;
        String strLIZJ2;
        Intrinsics.checkNotNullParameter(ruleMap, "ruleMap");
        InterfaceC21430118n2 interfaceC21430118n2 = C21428418ml.LIZ;
        if (interfaceC21430118n2 != null) {
            Object obj = ruleMap.get("label");
            if ((obj instanceof String) && ((CharSequence) obj).length() != 0) {
                LIZLLL(ruleMap, false);
                C21427318ma.LJ.getClass();
                Map<String, Object> businessData = C21426018mN.LIZ((String) obj).getBusinessData();
                Object obj2 = businessData.get("ad_extra_data");
                Object obj3 = null;
                if (!(obj2 instanceof Map)) {
                    obj2 = null;
                }
                Map mapEmptyMap = (Map) obj2;
                if (mapEmptyMap == null) {
                    mapEmptyMap = MapsKt__MapsKt.emptyMap();
                }
                Object obj4 = ruleMap.get("ad_extra_data");
                if (!(obj4 instanceof Map)) {
                    obj4 = null;
                }
                Map map = (Map) obj4;
                try {
                    objCreateFailure = new JSONObject(mapEmptyMap);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "sendOfflineAdEvent", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                JSONObject jSONObject = (JSONObject) objCreateFailure;
                if (jSONObject != null) {
                    LIZJ(map, jSONObject, false);
                }
                String strLIZJ3 = C21428218mj.LIZJ(ruleMap.get("tag"));
                if (strLIZJ3 == null) {
                    strLIZJ3 = "";
                }
                Object obj5 = ruleMap.get("label");
                if (obj5 == null || (strLIZJ = C21428218mj.LIZJ(obj5)) == null) {
                    strLIZJ = "";
                }
                Object obj6 = ruleMap.get("refer");
                if (obj6 == null || (strLIZJ2 = C21428218mj.LIZJ(obj6)) == null) {
                    strLIZJ2 = "";
                }
                Object obj7 = businessData.get("creative_id");
                if (!(obj7 instanceof String)) {
                    obj7 = null;
                }
                String str = (String) obj7;
                if (str == null) {
                    str = "";
                }
                Object obj8 = businessData.get("log_extra");
                if (obj8 instanceof String) {
                    obj3 = obj8;
                }
                String str2 = (String) obj3;
                if (str2 == null) {
                    str2 = "";
                }
                C1795880wj1 c1795880wj1 = new C1795880wj1(strLIZJ3, strLIZJ, str, strLIZJ2, str2, C21428218mj.LJ(C21428218mj.LIZIZ(map)));
                C1796720wkN.LIZ(c1795880wj1);
                interfaceC21430118n2.LIZ(c1795880wj1);
                interfaceC21430118n2.onEvent(c1795880wj1);
            }
        }
    }

    public static Map LIZIZ(Map map, Map map2) {
        if (map != null && !map.isEmpty()) {
            if (map2 != null && !map2.isEmpty()) {
                HashMap map3 = new HashMap();
                map3.putAll(map);
                for (Map.Entry entry : map2.entrySet()) {
                    Object key = entry.getKey();
                    Object value = entry.getValue();
                    if ((value instanceof Map) && map3.containsKey(key) && (map3.get(key) instanceof Map)) {
                        Object obj = map3.get(key);
                        Map map4 = null;
                        if (!(obj instanceof Map)) {
                            obj = null;
                        }
                        Map mapLIZIZ = LIZIZ((Map) obj, (Map) value);
                        if (mapLIZIZ instanceof Object) {
                            map4 = mapLIZIZ;
                        }
                        map3.put(key, map4);
                    } else {
                        map3.put(key, value);
                    }
                }
                return map3;
            }
            return map;
        }
        return map2;
    }

    public static Object LJFF(List list, JSONObject jSONObject) {
        Object objCreateFailure;
        String str = (String) list.get(0);
        if (jSONObject.has(str)) {
            if (list.size() - 1 == 0) {
                return jSONObject.opt(str);
            }
            try {
                objCreateFailure = new JSONObject(jSONObject.optString(str));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "getParamsValueFromRule", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JSONObject jSONObject2 = (JSONObject) objCreateFailure;
            if (jSONObject2 != null && 1 <= list.size() - 1) {
                return LJFF(list.subList(1, list.size()), jSONObject2);
            }
        }
        return null;
    }

    public static void LJII(List list, JSONObject jSONObject) throws JSONException {
        Object objCreateFailure;
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            String str = (String) obj;
            if (jSONObject.has(str)) {
                if (i == list.size() - 1) {
                    jSONObject.remove(str);
                } else {
                    try {
                        objCreateFailure = new JSONObject(jSONObject.optString(str));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "removeKey", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject2 = (JSONObject) objCreateFailure;
                    if (jSONObject2 != null) {
                        if (i2 <= list.size() - 1) {
                            LJII(list.subList(i2, list.size()), jSONObject2);
                            jSONObject.remove(str);
                            jSONObject.put(str, jSONObject2);
                        }
                    } else {
                        return;
                    }
                }
                i = i2;
            } else {
                return;
            }
        }
    }

    public static void LJ(Map map, JSONObject jSONObject) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                Object key = entry.getKey();
                Object value = entry.getValue();
                if (value instanceof C21428318mk) {
                    Object obj = ((C21428318mk) value).LJ;
                    if (obj instanceof String) {
                        if (obj != null) {
                            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) obj, new String[]{"."}, false, 0, 6, (Object) null);
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : listSplit$default) {
                                if (((String) obj2).length() > 0) {
                                    arrayList.add(obj2);
                                }
                            }
                            if (TypeIntrinsics.isMutableMap(map)) {
                                map.put(key, LJFF(arrayList, jSONObject));
                            }
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
                        }
                    }
                }
                if (value instanceof Map) {
                    LJ((Map) value, jSONObject);
                }
            }
        }
    }

    public static boolean LJI(Map map, JSONObject jSONObject) {
        Object objCreateFailure;
        boolean zAreEqual;
        Object objCreateFailure2;
        if (map == null || map.isEmpty() || jSONObject == null) {
            return false;
        }
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (jSONObject.has(str)) {
                try {
                    objCreateFailure = jSONObject.opt(str);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "isTrackValueMatched", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                    if (value instanceof Map) {
                        if (objCreateFailure instanceof String) {
                            try {
                                if (!(value instanceof Map)) {
                                    value = null;
                                }
                                objCreateFailure2 = Boolean.valueOf(LJI((Map) value, new JSONObject((String) objCreateFailure)));
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.atm.im.dat.DataProcessUtils", "isTrackValueMatched", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                                objCreateFailure2 = Boolean.FALSE;
                            }
                            zAreEqual = ((Boolean) objCreateFailure2).booleanValue();
                        }
                    } else {
                        zAreEqual = Intrinsics.areEqual(String.valueOf(value), objCreateFailure.toString());
                    }
                    if (!zAreEqual) {
                    }
                }
            }
            return false;
        }
        return true;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0297 A[PHI: r26
      0x0297: PHI (r26v1 X.18mo) = (r26v0 X.18mo), (r26v3 X.18mo), (r26v4 X.18mo), (r26v5 X.18mo), (r26v6 X.18mo), (r26v7 X.18mo) binds: [B:48:0x010e, B:50:0x0118, B:52:0x0122, B:54:0x012c, B:56:0x0136, B:58:0x0140] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Type inference failed for: r0v0 */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r0v85 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZLLL(java.util.Map r29, boolean r30) {
        /*
            Method dump skipped, instructions count: 815
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21428118mi.LIZLLL(java.util.Map, boolean):void");
    }

    public static void LIZ(Map map, JSONObject jSONObject, boolean z) throws JSONException {
        Object obj;
        Object objCreateFailure;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("add rule: ");
            sb.append(map);
            sb.append(", ext: ");
            sb.append(jSONObject);
            C21426418mR.LJII("add", StringBuilderCache.release(sb));
        }
        if (map != null && !map.isEmpty() && jSONObject != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (!jSONObject.has(str)) {
                    if ((value instanceof C21428318mk) && (obj = ((C21428318mk) value).LIZLLL) != null) {
                        jSONObject.put(str, obj);
                    } else if (value instanceof Map) {
                        JSONObject jSONObject2 = new JSONObject();
                        LIZ((Map) value, jSONObject2, true);
                        jSONObject.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    }
                } else if ((value instanceof Map) && (jSONObject.opt(str) instanceof String)) {
                    try {
                        objCreateFailure = new JSONObject(jSONObject.optString(str));
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "addRule", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (Result.m1872isFailureimpl(objCreateFailure)) {
                        objCreateFailure = null;
                    }
                    JSONObject jSONObject3 = (JSONObject) objCreateFailure;
                    if (jSONObject3 != null) {
                        LIZ((Map) value, jSONObject3, true);
                        jSONObject.remove(str);
                        jSONObject.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject3));
                    }
                }
            }
            if (!z) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "ext.toString()");
                C21426418mR.LJI("add", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    public static void LJIIJ(Map map, JSONObject jSONObject, boolean z) throws JSONException {
        Object objCreateFailure;
        Object objCreateFailure2;
        Class<?> cls;
        if (!z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update rule: ");
            sb.append(map);
            sb.append(", ext: ");
            sb.append(jSONObject);
            C21426418mR.LJII("update", StringBuilderCache.release(sb));
        }
        if (map != null && !map.isEmpty() && jSONObject != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                Object value = entry.getValue();
                if (jSONObject.has(str)) {
                    try {
                        objCreateFailure = jSONObject.opt(str);
                        Result.m1866constructorimpl(objCreateFailure);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.atm.im.dat.DataProcessUtils", "urul", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure = ResultKt.createFailure(th);
                        Result.m1866constructorimpl(objCreateFailure);
                    }
                    if (!Result.m1872isFailureimpl(objCreateFailure) && objCreateFailure != null) {
                        if (value instanceof C21428318mk) {
                            C21428318mk c21428318mk = (C21428318mk) value;
                            if (c21428318mk.LIZLLL != null) {
                                Class<?> cls2 = objCreateFailure.getClass();
                                Object obj = c21428318mk.LIZLLL;
                                if (obj != null) {
                                    cls = obj.getClass();
                                } else {
                                    cls = null;
                                }
                                if (!Intrinsics.areEqual(cls2, cls)) {
                                    if (objCreateFailure instanceof BigDecimal) {
                                        Object obj2 = c21428318mk.LIZLLL;
                                        if ((obj2 instanceof Double) || (obj2 instanceof Float)) {
                                        }
                                    }
                                }
                                jSONObject.remove(str);
                                jSONObject.put(str, c21428318mk.LIZLLL);
                            }
                        }
                        if ((value instanceof Map) && (objCreateFailure instanceof String)) {
                            try {
                                objCreateFailure2 = new JSONObject((String) objCreateFailure);
                                Result.m1866constructorimpl(objCreateFailure2);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.a.atm.im.dat.DataProcessUtils", "urul", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure2 = ResultKt.createFailure(th2);
                                Result.m1866constructorimpl(objCreateFailure2);
                            }
                            if (Result.m1872isFailureimpl(objCreateFailure2)) {
                                objCreateFailure2 = null;
                            }
                            JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
                            if (jSONObject2 != null) {
                                LJIIJ((Map) value, jSONObject2, true);
                                jSONObject.remove(str);
                                jSONObject.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                            }
                        }
                    }
                }
            }
            if (!z) {
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "ext.toString()");
                C21426418mR.LJI("update", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00a4 A[Catch: all -> 0x01b3, TryCatch #1 {all -> 0x01b3, blocks: (B:25:0x009e, B:28:0x00c9, B:82:0x01a1, B:84:0x01a7, B:87:0x01af, B:86:0x01ad, B:32:0x00d7, B:35:0x00e1, B:37:0x00e8, B:38:0x00f2, B:40:0x00f6, B:41:0x00fc, B:44:0x0106, B:46:0x010d, B:47:0x0117, B:49:0x011b, B:50:0x0121, B:53:0x012b, B:55:0x0132, B:56:0x013b, B:58:0x013f, B:59:0x0144, B:62:0x014e, B:64:0x0155, B:66:0x015f, B:67:0x0169, B:69:0x016d, B:70:0x0172, B:73:0x017c, B:75:0x0183, B:77:0x018d, B:78:0x0196, B:80:0x019a, B:27:0x00a4), top: B:122:0x009e }] */
    /* JADX WARN: Removed duplicated region for block: B:81:0x019f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01ad A[Catch: all -> 0x01b3, TryCatch #1 {all -> 0x01b3, blocks: (B:25:0x009e, B:28:0x00c9, B:82:0x01a1, B:84:0x01a7, B:87:0x01af, B:86:0x01ad, B:32:0x00d7, B:35:0x00e1, B:37:0x00e8, B:38:0x00f2, B:40:0x00f6, B:41:0x00fc, B:44:0x0106, B:46:0x010d, B:47:0x0117, B:49:0x011b, B:50:0x0121, B:53:0x012b, B:55:0x0132, B:56:0x013b, B:58:0x013f, B:59:0x0144, B:62:0x014e, B:64:0x0155, B:66:0x015f, B:67:0x0169, B:69:0x016d, B:70:0x0172, B:73:0x017c, B:75:0x0183, B:77:0x018d, B:78:0x0196, B:80:0x019a, B:27:0x00a4), top: B:122:0x009e }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.util.Map r16, org.json.JSONObject r17, boolean r18) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21428118mi.LIZJ(java.util.Map, org.json.JSONObject, boolean):void");
    }
}
