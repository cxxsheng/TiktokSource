package X;

import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0D1I, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D1I {
    public static final void LIZ(JSONObject jSONObject) {
        Map mapLJIL;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("mega_object");
        if ((jSONObjectOptJSONObject != null && (mapLJIL = StringExtensionsKt.toMap(jSONObjectOptJSONObject)) != null && (!mapLJIL.isEmpty())) || (mapLJIL = C337620D5h.LJIL(jSONObject.optString("mega_object"))) != null) {
            for (Map.Entry entry : mapLJIL.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mega_object_");
                sb.append((String) entry.getKey());
                KtSafeMethodExtensionKt.safePut(jSONObject, StringBuilderCache.release(sb), entry.getValue());
            }
        }
        jSONObject.remove("mega_object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final Map<String, String> LIZIZ(Map<String, String> map) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(map, "<this>");
        Map<String, String> mutableMap = MapsKt__MapsKt.toMutableMap(map);
        String str = map.get("pass_through");
        if (str != null) {
            try {
                jSONArray = new JSONArray(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.par1.ParamParseUtilsKt", "convertPassThrough", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONArray = null;
        }
        for (Map.Entry entry : ((LinkedHashMap) LIZLLL(jSONArray)).entrySet()) {
            mutableMap.put(entry.getKey(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString((JSONObject) entry.getValue()));
        }
        mutableMap.remove("pass_through");
        return mutableMap;
    }

    public static final void LIZJ(JSONObject jSONObject) {
        JSONArray jSONArray;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Object objOpt = jSONObject.opt("pass_through");
        if (objOpt instanceof JSONArray) {
            jSONArray = (JSONArray) objOpt;
        } else if (objOpt instanceof String) {
            try {
                jSONArray = new JSONArray((String) objOpt);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.par1.ParamParseUtilsKt", "convertPassThrough", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            jSONArray = null;
        }
        for (Map.Entry entry : ((LinkedHashMap) LIZLLL(jSONArray)).entrySet()) {
            KtSafeMethodExtensionKt.safePut(jSONObject, (String) entry.getKey(), entry.getValue());
        }
        jSONObject.remove("pass_through");
    }

    public static final Map<String, JSONObject> LIZLLL(JSONArray jSONArray) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONArray != null) {
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                Intrinsics.checkNotNullExpressionValue(jSONObject, "getJSONObject(...)");
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("to");
                if (jSONArrayOptJSONArray != null) {
                    Iterator it = ((ArrayList) StringExtensionsKt.LIZLLL(jSONArrayOptJSONArray)).iterator();
                    while (it.hasNext()) {
                        String strReplace$default = StringsKt__StringsJVMKt.replace$default(it.next().toString(), '.', '_', false, 4, (Object) null);
                        JSONObject jSONObject2 = (JSONObject) linkedHashMap.get(strReplace$default);
                        if (jSONObject2 == null) {
                            jSONObject2 = new JSONObject();
                        }
                        C280700Asb.LIZIZ(jSONObject2, StringExtensionsKt.toJSONObject(jSONObject.optString("data")), false);
                        linkedHashMap.put(strReplace$default, jSONObject2);
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
