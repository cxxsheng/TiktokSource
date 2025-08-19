package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.homepage.touch.MsgReachGlobalContext;
import com.ss.android.ugc.aweme.homepage.touch.api.MsgReachResponse;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021360cZn {
    public static final String LIZ(MsgReachResponse msgReachResponse, MsgReachGlobalContext msgReachGlobalContext) throws JSONException {
        List<C969690bES> listLIZJ;
        JSONArray jSONArray;
        JSONObject jSONObject = new JSONObject();
        C967130bAK c967130bAKLJJLIIIJLJLI = msgReachResponse.LJJLIIIJLJLI();
        if (c967130bAKLJJLIIIJLJLI != null && (listLIZJ = c967130bAKLJJLIIIJLJLI.LIZJ()) != null) {
            for (C969690bES c969690bES : listLIZJ) {
                String strLJI = c969690bES.LJI();
                if (strLJI == null) {
                    strLJI = "null";
                }
                if (jSONObject.has(strLJI) && (jSONObject.get(strLJI) instanceof JSONArray)) {
                    Object obj = jSONObject.get(strLJI);
                    if (obj != null) {
                        jSONArray = (JSONArray) obj;
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type org.json.JSONArray");
                    }
                } else {
                    jSONArray = new JSONArray();
                    jSONObject.put(strLJI, jSONArray);
                }
                List<C1021350cZm> listLIZLLL = c969690bES.LIZLLL();
                if (listLIZLLL != null) {
                    for (C1021350cZm c1021350cZm : listLIZLLL) {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("id", c1021350cZm.LJFF());
                        jSONObject2.put("type", c1021350cZm.LJIJ());
                        jSONObject2.put("cid", c1021350cZm.LIZIZ());
                        jSONObject2.put("extra_server_mob", c1021350cZm.LJIIIZ());
                        C972810bJU c972810bJULIZ = msgReachGlobalContext.LIZ(strLJI, c1021350cZm.LJFF());
                        if (c972810bJULIZ != null) {
                            jSONObject2.put("verify_result", c972810bJULIZ.LIZJ());
                            String strLIZ = c972810bJULIZ.LIZ();
                            if (strLIZ == null) {
                                strLIZ = "";
                            }
                            jSONObject2.put("verify_block_desc", strLIZ);
                        }
                        jSONArray.put(jSONObject2);
                    }
                }
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    public static final Map<String, String> LIZIZ(C1021060cZJ c1021060cZJ, Map<String, String> mobParams) {
        Object obj;
        Intrinsics.checkNotNullParameter(c1021060cZJ, "<this>");
        Intrinsics.checkNotNullParameter(mobParams, "mobParams");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(mobParams);
        boolean zLIZ = C1021550ca6.LIZ(c1021060cZJ);
        String str = ProfileManager.VERSION;
        String str2 = "";
        if (zLIZ) {
            String strLJIIL = c1021060cZJ.LJFF.LJIIL();
            if (strLJIIL == null) {
                strLJIIL = "";
            }
            linkedHashMap.put("red_dot_rid", strLJIIL);
            String strLIZIZ = c1021060cZJ.LJFF.LIZIZ();
            if (strLIZIZ == null) {
                strLIZIZ = "";
            }
            linkedHashMap.put("red_dot_creation_id", strLIZIZ);
            String strLJIIJJI = c1021060cZJ.LJFF.LJIIJJI();
            if (strLJIIJJI == null) {
                strLJIIJJI = "";
            }
            linkedHashMap.put("red_dot_pitaya_trace_id", strLJIIJJI);
            if (!(c1021060cZJ.LJI instanceof C1013910cNm)) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            linkedHashMap.put("red_dot_from_cache", obj);
            linkedHashMap.put("red_dot_source", c1021060cZJ.LJI.LIZ());
            String strLJIIIZ = c1021060cZJ.LJFF.LJIIIZ();
            if (strLJIIIZ == null) {
                strLJIIIZ = "";
            }
            linkedHashMap.put("red_dot_trace_extra", strLJIIIZ);
        }
        if (C1021550ca6.LIZIZ(c1021060cZJ)) {
            String strLJIIL2 = c1021060cZJ.LJFF.LJIIL();
            if (strLJIIL2 == null) {
                strLJIIL2 = "";
            }
            linkedHashMap.put("bubble_rid", strLJIIL2);
            String strLIZIZ2 = c1021060cZJ.LJFF.LIZIZ();
            if (strLIZIZ2 == null) {
                strLIZIZ2 = "";
            }
            linkedHashMap.put("bubble_creation_id", strLIZIZ2);
            String strLJIIJJI2 = c1021060cZJ.LJFF.LJIIJJI();
            if (strLJIIJJI2 == null) {
                strLJIIJJI2 = "";
            }
            linkedHashMap.put("bubble_pitaya_trace_id", strLJIIJJI2);
            if (!(c1021060cZJ.LJI instanceof C1013910cNm)) {
                str = "0";
            }
            linkedHashMap.put("bubble_from_cache", str);
            linkedHashMap.put("bubble_source", c1021060cZJ.LJI.LIZ());
            String strLJIIIZ2 = c1021060cZJ.LJFF.LJIIIZ();
            if (strLJIIIZ2 != null) {
                str2 = strLJIIIZ2;
            }
            linkedHashMap.put("bubble_trace_extra", str2);
        }
        return linkedHashMap;
    }
}
