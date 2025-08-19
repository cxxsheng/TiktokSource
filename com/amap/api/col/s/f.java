package com.amap.api.col.s;

import android.content.Context;
import com.GlobalProxyLancet;
import com.amap.api.services.cloud.CloudItemDetail;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import java.util.Hashtable;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class f extends e<ab, CloudItemDetail> {
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final String a_() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(h.e());
        sb.append("/datasearch/id");
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a, com.amap.api.col.s.df
    public final Map<String, String> e() {
        Hashtable hashtable = new Hashtable(16);
        hashtable.put("key", bk.f(((a) this).e));
        hashtable.put("layerId", ((ab) ((a) this).b).a);
        hashtable.put("output", "json");
        hashtable.put("id", ((ab) ((a) this).b).b);
        String strA = bn.a();
        String strA2 = bn.a(((a) this).e, strA, bw.b(hashtable));
        hashtable.put("ts", strA);
        hashtable.put("scode", strA2);
        return hashtable;
    }

    @Override // com.amap.api.col.s.b, com.amap.api.col.s.a
    public final /* synthetic */ Object a(String str) {
        return c(str);
    }

    public static CloudItemDetail c(String str) {
        CloudItemDetail cloudItemDetailD = null;
        if (str != null && !str.equals("")) {
            try {
                cloudItemDetailD = d(new JSONObject(str));
                return cloudItemDetailD;
            } catch (JSONException e) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            } catch (Exception e2) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                return cloudItemDetailD;
            }
        }
        return cloudItemDetailD;
    }

    public static CloudItemDetail d(JSONObject jSONObject) {
        JSONArray jSONArrayA = e.a(jSONObject);
        if (jSONArrayA != null && jSONArrayA.length() > 0) {
            JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayA, 0);
            CloudItemDetail cloudItemDetailC = e.c(jSONObject2);
            e.a(cloudItemDetailC, jSONObject2);
            return cloudItemDetailC;
        }
        return null;
    }

    public f(Context context, ab abVar) {
        super(context, abVar);
    }
}
