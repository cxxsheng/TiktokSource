package X;

import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.service.IBdpService;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.19HT, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19HT {
    public static C964070b5O LIZJ(String str) {
        if (str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (JSONObjectProtectorUtils.getInt(jSONObject, "code") != 0) {
            return null;
        }
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject2, "pkg_paths");
        String strOptString = jSONObject2.optString("verify_url");
        jSONObject2.optInt("inner_developer", 0);
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
            Intrinsics.checkExpressionValueIsNotNull(string, "pkgPathsJsonArray.getString(i)");
            arrayList.add(string);
        }
        String md5 = JSONObjectProtectorUtils.getString(jSONObject2, "pkg_md5");
        Intrinsics.checkExpressionValueIsNotNull(md5, "md5");
        C964070b5O c964070b5O = new C964070b5O(arrayList, md5);
        c964070b5O.LIZ = strOptString;
        return c964070b5O;
    }

    public static void LIZ(JSONObject jSONObject, C19HV c19hv) {
        jSONObject.put("onecard_sdk_version", "1.2.0");
        jSONObject.put("os", "android");
        String str = c19hv.LJI;
        if (str != null) {
            jSONObject.put("aid", str);
        }
        String str2 = c19hv.LJII;
        if (str2 != null) {
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, str2);
        }
        IBdpService service = BdpManager.getInst().getService(BdpInfoService.class);
        Intrinsics.checkExpressionValueIsNotNull(service, "BdpManager.getInst().get…pInfoService::class.java)");
        jSONObject.put("device_id", ((BdpInfoService) service).getHostInfo().getDeviceId(""));
        Map<String, String> map = c19hv.LJIIIIZZ;
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public static C964070b5O LIZIZ(String str, String str2) {
        if (str == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        if (JSONObjectProtectorUtils.getInt(jSONObject, "code") != 0) {
            return null;
        }
        JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "data");
        JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, "card_info");
        String strOptString = jSONObject2.optString("verify_url");
        JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject3, str2);
        jSONObject4.optInt("inner_developer", 0);
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject4, "pkg_paths");
        ArrayList arrayList = new ArrayList();
        int length = jSONArray.length();
        for (int i = 0; i < length; i++) {
            String string = JSONArrayProtectorUtils.getString(jSONArray, i);
            Intrinsics.checkExpressionValueIsNotNull(string, "pkgPathsJsonArray.getString(i)");
            arrayList.add(string);
        }
        String md5 = JSONObjectProtectorUtils.getString(jSONObject4, "pkg_md5");
        Intrinsics.checkExpressionValueIsNotNull(md5, "md5");
        C964070b5O c964070b5O = new C964070b5O(arrayList, md5);
        c964070b5O.LIZ = strOptString;
        return c964070b5O;
    }
}
