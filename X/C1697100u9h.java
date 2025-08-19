package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.entertainment.mob.context.EnterData;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0u9h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1697100u9h {
    @JvmStatic
    public static String LIZIZ(EnterData enterData) throws JSONException {
        Intrinsics.checkNotNullParameter(enterData, "<this>");
        try {
            Map<String, Object> initalMap = enterData.getInitalMap();
            JSONObject jSONObject = FormatExtensionKtKt.toJSONObject(enterData);
            jSONObject.remove("initalMap");
            if (initalMap != null) {
                for (Map.Entry<String, Object> entry : initalMap.entrySet()) {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("mob_extra", jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ent3.mob.con5.EnterData$Companion", "toEnterDataString", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    @JvmStatic
    public static EnterData LIZ(String str) {
        boolean z;
        Object obj;
        Map mapEmptyMap;
        Object obj2;
        String str2;
        Object obj3;
        String str3;
        Object obj4;
        String str4;
        Object obj5;
        String str5;
        Object obj6;
        String str6;
        Object obj7;
        String str7;
        Object obj8;
        String str8;
        Object obj9;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        String str9 = null;
        if (z) {
            return null;
        }
        Map mapLIZJ = C600202Fp.LIZJ(str);
        if (mapLIZJ != null) {
            obj = ((LinkedHashMap) mapLIZJ).get("mob_extra");
        } else {
            obj = null;
        }
        if (!(obj instanceof Map) || (mapEmptyMap = (Map) obj) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        if (mapEmptyMap != null) {
            obj2 = mapEmptyMap.get("previous_page");
        } else {
            obj2 = null;
        }
        if (obj2 instanceof String) {
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (mapEmptyMap != null) {
            obj3 = mapEmptyMap.get("sub_enter_from");
        } else {
            obj3 = null;
        }
        if (obj3 instanceof String) {
            str3 = (String) obj3;
        } else {
            str3 = null;
        }
        if (mapEmptyMap != null) {
            obj4 = mapEmptyMap.get("third_enter_from");
        } else {
            obj4 = null;
        }
        if (obj4 instanceof String) {
            str4 = (String) obj4;
        } else {
            str4 = null;
        }
        if (mapEmptyMap != null) {
            obj5 = mapEmptyMap.get("innerplay_enter_method");
        } else {
            obj5 = null;
        }
        if (!(obj5 instanceof String) || (str5 = (String) obj5) == null) {
            str5 = "click";
        }
        if (mapEmptyMap != null) {
            obj6 = mapEmptyMap.get("sub_enter_method");
        } else {
            obj6 = null;
        }
        if (obj6 instanceof String) {
            str6 = (String) obj6;
        } else {
            str6 = null;
        }
        if (mapEmptyMap != null) {
            obj7 = mapEmptyMap.get("third_enter_method");
        } else {
            obj7 = null;
        }
        if (obj7 instanceof String) {
            str7 = (String) obj7;
        } else {
            str7 = null;
        }
        if (mapEmptyMap != null) {
            obj8 = mapEmptyMap.get("enter_id");
        } else {
            obj8 = null;
        }
        if (obj8 instanceof String) {
            str8 = (String) obj8;
        } else {
            str8 = null;
        }
        if (mapEmptyMap != null) {
            obj9 = mapEmptyMap.get("enter_log_id");
        } else {
            obj9 = null;
        }
        if (obj9 instanceof String) {
            str9 = (String) obj9;
        }
        return new EnterData(str2, str3, str4, str5, str6, str7, str8, str9, mapEmptyMap, null);
    }
}
