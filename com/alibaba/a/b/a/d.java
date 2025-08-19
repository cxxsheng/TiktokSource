package com.alibaba.a.b.a;

import com.alibaba.a.b.d.i;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes37.dex */
public class d {
    public static d a = new d();
    public Map<String, c> b = Collections.synchronizedMap(new HashMap());
    public String c;

    public static d a() {
        return a;
    }

    public void a(String str) {
        JSONObject jSONObject;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("host config:");
        sb.append(str);
        i.a("HostConfigMgr", StringBuilderCache.release(sb));
        if (str != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                JSONObject jSONObject3 = JSONObjectProtectorUtils.getJSONObject(jSONObject2, MiPushMessage.KEY_CONTENT);
                if (jSONObject3 != null && (jSONObject = JSONObjectProtectorUtils.getJSONObject(jSONObject3, "hosts")) != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (next != null) {
                            c cVar = new c();
                            JSONObject jSONObject4 = JSONObjectProtectorUtils.getJSONObject(jSONObject, next);
                            if (jSONObject4 != null) {
                                cVar.c = next.substring(1);
                                cVar.a = JSONObjectProtectorUtils.getString(jSONObject4, "host");
                                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObject4, "eids");
                                if (jSONArray != null) {
                                    cVar.b = new ArrayList<>();
                                    for (int i = 0; i < jSONArray.length(); i++) {
                                        cVar.b.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                                    }
                                }
                            }
                            Map<String, c> map = this.b;
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(cVar.c);
                            sb2.append("");
                            map.put(StringBuilderCache.release(sb2), cVar);
                        }
                    }
                }
                this.c = JSONObjectProtectorUtils.getString(jSONObject2, "timestamp");
            } catch (Throwable unused) {
            }
        }
    }

    public Map<String, c> b() {
        return this.b;
    }
}
