package com.alibaba.a.a.d;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class h extends a<JSONObject> {
    public Map<String, i> b;
    public String c;

    public h(String str, int i) {
        super(i);
        this.c = str;
        this.b = new HashMap();
    }

    public boolean a(int i, String str, Map<String, String> map) {
        i iVar;
        Map<String, i> map2 = this.b;
        return (map2 == null || (iVar = map2.get(str)) == null) ? a(i) : iVar.a(i, map);
    }

    public void b(JSONObject jSONObject) {
        a((h) jSONObject);
        try {
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("monitorPoints");
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                    String strOptString = jSONObject2.optString("monitorPoint");
                    String strOptString2 = jSONObject2.optString("metric_comment_detail");
                    if (com.alibaba.a.a.f.b.a(strOptString)) {
                        i iVar = this.b.get(strOptString);
                        if (iVar == null) {
                            iVar = new i(strOptString, this.a);
                            this.b.put(strOptString, iVar);
                        }
                        iVar.b(jSONObject2);
                        com.alibaba.a.a.g.i iVarA = com.alibaba.a.a.g.j.a().a(this.c, strOptString);
                        if (iVarA != null) {
                            iVarA.a(strOptString2);
                        }
                        Object objOpt = jSONObject2.opt("measures");
                        if (objOpt instanceof JSONArray) {
                            JSONArray jSONArray = (JSONArray) objOpt;
                            com.alibaba.a.a.g.f fVarA = com.alibaba.a.a.g.f.a();
                            int length = jSONArray.length();
                            for (int i2 = 0; i2 < length; i2++) {
                                JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i2);
                                if (jSONObject3 != null) {
                                    String strOptString3 = jSONObject3.optString("name");
                                    Double dValueOf = Double.valueOf(jSONObject3.optDouble("min"));
                                    Double dValueOf2 = Double.valueOf(jSONObject3.optDouble("max"));
                                    if (strOptString3 != null && dValueOf != null && dValueOf2 != null) {
                                        fVarA.a(new com.alibaba.a.a.g.e(strOptString3, Double.valueOf(0.0d), dValueOf, dValueOf2));
                                    }
                                }
                            }
                            com.alibaba.a.a.g.j jVarA = com.alibaba.a.a.g.j.a();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("config_prefix");
                            sb.append(this.c);
                            String strRelease = StringBuilderCache.release(sb);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("config_prefix");
                            sb2.append(strOptString);
                            com.alibaba.a.a.g.i iVarA2 = jVarA.a(strRelease, StringBuilderCache.release(sb2));
                            if (iVarA2 != null) {
                                com.alibaba.a.a.g.j.a().b(iVarA2);
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append("config_prefix");
                            sb3.append(this.c);
                            String strRelease2 = StringBuilderCache.release(sb3);
                            StringBuilder sb4 = StringBuilderCache.get();
                            sb4.append("config_prefix");
                            sb4.append(strOptString);
                            com.alibaba.a.a.g.j.a().a(new com.alibaba.a.a.g.a(strRelease2, StringBuilderCache.release(sb4), fVarA));
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
    }
}
