package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01p8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C492301p8 {
    public static C0IYW LIZ(JSONObject jsonObj) {
        long jOptLong;
        long jOptLong2;
        Intrinsics.checkNotNullParameter(jsonObj, "jsonObj");
        JSONObject settingJson = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getSettingJson("bdp_preload_frequency_control");
        if (settingJson != null) {
            jOptLong = settingJson.optLong("short_limit_time", 0L);
        } else {
            jOptLong = jsonObj.optLong("short_limit_time", 0L);
        }
        ArrayList arrayList = new ArrayList();
        JSONArray jSONArrayOptJSONArray = jsonObj.optJSONArray("short_limit_except_appid");
        if (jSONArrayOptJSONArray != null) {
            int length = jSONArrayOptJSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(jSONArrayOptJSONArray.optString(i));
            }
        }
        ArrayList arrayList2 = new ArrayList();
        JSONArray jSONArrayOptJSONArray2 = jsonObj.optJSONArray("short_limit_except_sence");
        if (jSONArrayOptJSONArray2 != null) {
            int length2 = jSONArrayOptJSONArray2.length();
            for (int i2 = 0; i2 < length2; i2++) {
                arrayList2.add(jSONArrayOptJSONArray2.optString(i2));
            }
        }
        if (settingJson != null) {
            jOptLong2 = settingJson.optLong("long_limit_time", 0L);
        } else {
            jOptLong2 = jsonObj.optLong("long_limit_time", 0L);
        }
        ArrayList arrayList3 = new ArrayList();
        JSONArray jSONArrayOptJSONArray3 = jsonObj.optJSONArray("long_limit_time_except_appid");
        if (jSONArrayOptJSONArray3 != null) {
            int length3 = jSONArrayOptJSONArray3.length();
            for (int i3 = 0; i3 < length3; i3++) {
                arrayList3.add(jSONArrayOptJSONArray3.optString(i3));
            }
        }
        ArrayList arrayList4 = new ArrayList();
        JSONArray jSONArrayOptJSONArray4 = jsonObj.optJSONArray("long_limit_except_sence");
        if (jSONArrayOptJSONArray4 != null) {
            int length4 = jSONArrayOptJSONArray4.length();
            for (int i4 = 0; i4 < length4; i4++) {
                arrayList4.add(jSONArrayOptJSONArray4.optString(i4));
            }
        }
        return new C0IYW(jOptLong, arrayList, arrayList2, jOptLong2, arrayList3, arrayList4);
    }
}
