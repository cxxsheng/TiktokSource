package com.amap.api.col.s;

import android.content.Context;
import com.amap.api.services.cloud.CloudItem;
import com.amap.api.services.cloud.CloudItemDetail;
import com.amap.api.services.core.AMapException;
import com.amap.api.services.core.LatLonPoint;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public abstract class e<T, V> extends b<T, V> {
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.df
    public final byte[] g() {
        return null;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a, com.amap.api.col.s.df
    public final Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android Search 9.3.1");
        map.put("X-INFO", bn.a(((a) this).e));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.3.1", "cloud"));
        map.put("logversion", "2.1");
        return map;
    }

    public static JSONArray a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null) {
            return jSONObjectOptJSONObject.optJSONArray("list");
        }
        return null;
    }

    public static int b(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject2 != null && (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("info")) != null) {
            return jSONObjectOptJSONObject.optInt("count");
        }
        return 0;
    }

    public static boolean c(String str) {
        if (str != null && !str.equals("") && !str.equals("[]")) {
            return false;
        }
        return true;
    }

    @Override // com.amap.api.col.s.a
    public final V a(byte[] bArr) throws AMapException {
        String str;
        try {
            str = new String(bArr, "utf-8");
        } catch (Exception e) {
            i.a(e, "ProtocalHandler", "loadData");
            str = null;
        }
        if (str == null || str.equals("")) {
            return null;
        }
        i.c(str);
        return a(str);
    }

    public static CloudItemDetail c(JSONObject jSONObject) {
        CloudItemDetail cloudItemDetail = new CloudItemDetail(q.a(jSONObject, "id"), new LatLonPoint(jSONObject.optDouble("point_y"), jSONObject.optDouble("point_x")), q.a(jSONObject, MiPushMessage.KEY_TITLE), q.a(jSONObject, "address"));
        cloudItemDetail.setCreatetime(q.a(jSONObject, "gmt_create"));
        cloudItemDetail.setUpdatetime(q.a(jSONObject, "gmt_modified"));
        if (jSONObject.has("_distance")) {
            String strOptString = jSONObject.optString("_distance");
            if (!c(strOptString)) {
                cloudItemDetail.setDistance(Integer.parseInt(strOptString));
            }
        }
        return cloudItemDetail;
    }

    public e(Context context, T t2) {
        super(context, t2);
    }

    public static void a(CloudItem cloudItem, JSONObject jSONObject) {
        Iterator<String> itKeys = jSONObject.keys();
        HashMap<String, String> map = new HashMap<>();
        if (itKeys == null) {
            return;
        }
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (next != null) {
                map.put(next.toString(), jSONObject.optString(next.toString()));
            }
        }
        cloudItem.setCustomfield(map);
    }
}
