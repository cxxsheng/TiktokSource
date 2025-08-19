package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.anniex.RedirectException;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1F5t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305421F5t {
    public JSONObject LIZ;
    public JSONObject LIZIZ;
    public String LIZJ;
    public long LIZLLL;
    public final Map<String, ArrayList<C2305411F5s>> LJ = new LinkedHashMap();

    public final C2305481F5z LIZ(C2305381F5p info) throws JSONException {
        C1355010lFw c1355010lFw;
        Intrinsics.checkNotNullParameter(info, "info");
        String key = info.LIZIZ;
        JSONObject jSONObject = this.LIZ;
        if (jSONObject != null) {
            Intrinsics.checkNotNull(jSONObject);
            Intrinsics.checkNotNullParameter(key, "key");
            Object objOpt = jSONObject.opt(key);
            if (objOpt != null) {
                C2305391F5q c2305391F5q = info.LJFF;
                if (c2305391F5q != null) {
                    c1355010lFw = c2305391F5q.LIZIZ;
                } else {
                    c1355010lFw = null;
                }
                if (c1355010lFw != null) {
                    if (C1F6D.LJIIJJI(objOpt)) {
                        C2305391F5q c2305391F5q2 = info.LJFF;
                        Intrinsics.checkNotNull(c2305391F5q2);
                        C1355010lFw c1355010lFw2 = c2305391F5q2.LIZIZ;
                        String strLIZ = C1F6D.LIZ((JSONObject) objOpt);
                        c1355010lFw2.getClass();
                        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
                        c1355010lFw2.LIZ = strLIZ;
                    } else if (objOpt instanceof JSONArray) {
                        C2305391F5q c2305391F5q3 = info.LJFF;
                        Intrinsics.checkNotNull(c2305391F5q3);
                        C1355010lFw c1355010lFw3 = c2305391F5q3.LIZIZ;
                        JSONArray jsonArray = (JSONArray) objOpt;
                        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
                        String string = jsonArray.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "jsonArray.toString()");
                        c1355010lFw3.getClass();
                        c1355010lFw3.LIZ = string;
                    } else {
                        C2305391F5q c2305391F5q4 = info.LJFF;
                        Intrinsics.checkNotNull(c2305391F5q4);
                        C1355010lFw c1355010lFw4 = c2305391F5q4.LIZIZ;
                        String strValueOf = String.valueOf(objOpt);
                        c1355010lFw4.getClass();
                        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
                        c1355010lFw4.LIZ = strValueOf;
                    }
                }
                C1F6G c1f6g = C1F6A.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("getTargetInfoWithEntryKey: \n key: ");
                sb.append(key);
                sb.append(";\n rawRules: ");
                sb.append(objOpt);
                c1f6g.LIZIZ("AnnieXRedirectTag", StringBuilderCache.release(sb));
                Object arrayList = ((LinkedHashMap) this.LJ).get(key);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    C950360ajH.LJ(this.LJ, key, arrayList);
                }
                ArrayList arrayList2 = (ArrayList) arrayList;
                Intrinsics.checkNotNullParameter(arrayList2, "<this>");
                if (arrayList2.size() == 0) {
                    if (objOpt instanceof String) {
                        return new C2305481F5z((String) objOpt);
                    }
                    if (C1F6D.LJIIJJI(objOpt)) {
                        C2305411F5s c2305411F5sLIZ = C2305461F5x.LIZ((JSONObject) objOpt);
                        if (c2305411F5sLIZ != null) {
                            arrayList2.add(c2305411F5sLIZ);
                        }
                    } else if (objOpt instanceof JSONArray) {
                        JSONArray jsonArr = (JSONArray) objOpt;
                        int i = 0;
                        while (true) {
                            Intrinsics.checkNotNullParameter(jsonArr, "jsonArr");
                            if (i >= jsonArr.length()) {
                                break;
                            }
                            Object obj = jsonArr.get(i);
                            Intrinsics.checkNotNullExpressionValue(obj, "jsonArray[i]");
                            if (C1F6D.LJIIJJI(obj)) {
                                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type org.json.JSONObject{ com.bytedance.salamander.bdfoundation.InterfaceBasicTypeKt.SLJSONObject }");
                                C2305411F5s c2305411F5sLIZ2 = C2305461F5x.LIZ((JSONObject) obj);
                                if (c2305411F5sLIZ2 != null) {
                                    arrayList2.add(c2305411F5sLIZ2);
                                }
                            }
                            i++;
                        }
                    }
                }
                for (int i2 = 0; i2 < arrayList2.size(); i2++) {
                    Object obj2 = arrayList2.get(i2);
                    Intrinsics.checkNotNullExpressionValue(obj2, "(redirectRuleList)!![i]");
                    C2305481F5z c2305481F5zLIZ = ((C2305411F5s) obj2).LIZ(info);
                    if (c2305481F5zLIZ != null) {
                        C1F6A.LIZ.LIZIZ("AnnieXRedirectTag", "rule match success");
                        return c2305481F5zLIZ;
                    }
                    C1F6A.LIZ.LIZIZ("AnnieXRedirectTag", "rule match failed");
                }
                RedirectException.Companion.getClass();
                return new C2305481F5z(null, RedirectException.NO_MATCH_RULE, "no match rule");
            }
        }
        RedirectException.Companion.getClass();
        return new C2305481F5z(null, RedirectException.NO_ENTRY_CONFIG, "no entry config");
    }

    public C2305421F5t(JSONObject jSONObject, JSONObject jSONObject2, String str, long j) {
        this.LIZLLL = System.currentTimeMillis();
        this.LIZ = jSONObject;
        this.LIZIZ = jSONObject2;
        this.LIZJ = str;
        this.LIZLLL = j;
    }
}
