package com.bytedance.android.gamecp.common.track.filter;

import X.C11UB;
import X.C19605011gL;
import X.C19605111gM;
import X.C19776212Iz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public final class GameInfoFilter extends C19605011gL<C11UB> {
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(151));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(150));

    public static Map LIZIZ(String json) {
        boolean z;
        JSONObject jSONObject;
        JSONObject jSONObject2;
        JsonObject asJsonObject;
        int size;
        HashMap map = new HashMap();
        boolean z2 = false;
        if (json != null && json.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            Intrinsics.checkNotNullParameter(json, "json");
            try {
                JsonElement jsonElement = C19776212Iz.LIZLLL.parse(json);
                if (jsonElement != null) {
                    asJsonObject = jsonElement.getAsJsonObject();
                } else {
                    asJsonObject = null;
                }
                if (asJsonObject != null) {
                    size = asJsonObject.size();
                } else {
                    size = 0;
                }
                if (size > 0) {
                    z2 = true;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.fi.abs101", "isvaljstr", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (z2) {
                try {
                    JSONObject jSONObject3 = new JSONObject(json);
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        try {
                            String next = itKeys.next();
                            Object objOpt = jSONObject3.opt(next);
                            if (objOpt instanceof JSONObject) {
                                jSONObject = (JSONObject) objOpt;
                            } else if (objOpt instanceof String) {
                                jSONObject = new JSONObject((String) objOpt);
                            } else {
                                jSONObject = null;
                            }
                            if (jSONObject == null) {
                                jSONObject2 = null;
                            } else {
                                jSONObject2 = (JSONObject) map.put(next, jSONObject);
                            }
                            Result.m1866constructorimpl(jSONObject2);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.fi.gam20", "con1gaitma", "java/lang/Throwable", ProfileManager.VERSION);
                            Result.m1866constructorimpl(ResultKt.createFailure(th));
                        }
                    }
                    Result.m1866constructorimpl(Unit.INSTANCE);
                    return map;
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.com.tr.fi.gam20", "con1gaitma", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th2));
                }
            }
        }
        return map;
    }

    @Override // X.C19605011gL, X.C0IQF
    public final void LIZ(HashMap<String, String> map) {
        boolean z;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        List<Map<String, Object>> listLIZ;
        Boolean bool;
        String str;
        Intrinsics.checkNotNullParameter(map, "map");
        super.LIZ(map);
        String str2 = map.get("game_info");
        if (str2 != null && str2.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str3 = "";
        if (!z) {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry entry : ((HashMap) LIZIZ(str2)).entrySet()) {
                try {
                    String str4 = (String) entry.getKey();
                    JSONObject jSONObject2 = (JSONObject) entry.getValue();
                    JSONObject jSONObject3 = new JSONObject();
                    if (((Boolean) this.LIZIZ.getValue()).booleanValue()) {
                        listLIZ = (List) this.LIZJ.getValue();
                    } else {
                        listLIZ = C19605111gM.LIZ.getValue().LIZ();
                    }
                    for (Map<String, Object> map2 : listLIZ) {
                        Object obj = map2.get("report_enable");
                        if (obj instanceof Boolean) {
                            bool = (Boolean) obj;
                        } else {
                            bool = null;
                        }
                        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                            Object obj2 = map2.get("key");
                            if ((obj2 instanceof String) && (str = (String) obj2) != null && str.length() > 0) {
                                Object objOpt = jSONObject2.opt(str);
                                if (objOpt == null) {
                                    objOpt = "";
                                }
                                jSONObject3.put(str, objOpt);
                            }
                        }
                    }
                    Result.m1866constructorimpl(jSONObject.put(str4, jSONObject3));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.fi.gam20", "gnegai", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
            try {
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            } catch (Throwable th2) {
                th = th2;
            }
            try {
                Result.m1866constructorimpl(Unit.INSTANCE);
                str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            } catch (Throwable th3) {
                th = th3;
                str3 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.fi.gam20", "gnegai", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                map.put("game_info", str3);
            }
        }
        map.put("game_info", str3);
    }

    public final int LIZLLL(String str, String str2) {
        String strOptString;
        JSONObject jSONObjectLIZJ = LIZJ(str, str2);
        if (jSONObjectLIZJ != null) {
            strOptString = jSONObjectLIZJ.optString("biz_type");
        } else {
            strOptString = null;
        }
        if (strOptString == null) {
            return 0;
        }
        int iHashCode = strOptString.hashCode();
        if (iHashCode != -360508474) {
            if (iHashCode != 3059471) {
                if (iHashCode != 3540562 || !strOptString.equals("star")) {
                    return 0;
                }
                return 1;
            }
            if (!strOptString.equals("comp")) {
                return 0;
            }
            return 2;
        }
        strOptString.equals("douyingame");
        return 0;
    }

    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public final JSONObject LIZJ(String str, String str2) {
        String str3;
        Object objCreateFailure;
        Object objCreateFailure2;
        Map<String, String> map = this.LIZ;
        if (map != null) {
            str3 = map.get("game_info");
        } else {
            str3 = null;
        }
        Map mapLIZIZ = LIZIZ(str3);
        if (str != null && str2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str2);
            sb.append('_');
            sb.append(str);
            return (JSONObject) ((HashMap) mapLIZIZ).get(StringBuilderCache.release(sb));
        }
        HashMap map2 = (HashMap) mapLIZIZ;
        for (String str4 : map2.keySet()) {
            if (str != null) {
                try {
                    objCreateFailure2 = str4.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) str4, "_", 0, false, 6, (Object) null) + 1);
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure2, "substring(...)");
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.fi.gam20", "ggaidfk", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                if (Intrinsics.areEqual(objCreateFailure2, str)) {
                    return (JSONObject) map2.get(str4);
                }
            }
            if (str2 != null) {
                try {
                    objCreateFailure = str4.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str4, "_", 0, false, 6, (Object) null));
                    Intrinsics.checkNotNullExpressionValue(objCreateFailure, "substring(...)");
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.a.g.com.tr.fi.gam20", "ggapla1fk", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                if (Intrinsics.areEqual(objCreateFailure, str2)) {
                    return (JSONObject) map2.get(str4);
                }
            }
        }
        return null;
    }
}
