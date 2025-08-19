package com.alibaba.a.a.d;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class i extends a<JSONObject> {
    public List<c> b;
    public String c;

    public i(String str, int i) {
        super(i);
        this.c = str;
    }

    public boolean a(int i, Map<String, String> map) {
        List<c> list = this.b;
        if (list != null && map != null) {
            Iterator<c> it = list.iterator();
            while (it.hasNext()) {
                Boolean boolA = it.next().a(i, map);
                if (boolA != null) {
                    return boolA.booleanValue();
                }
            }
        }
        return a(i);
    }

    public void b(JSONObject jSONObject) {
        a((i) jSONObject);
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(MiPushMessage.KEY_EXTRA);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    c cVar = new c(this.a);
                    if (this.b == null) {
                        this.b = new ArrayList();
                    }
                    this.b.add(cVar);
                    cVar.b(jSONObject2);
                }
            }
        } catch (Exception unused) {
        }
    }
}
