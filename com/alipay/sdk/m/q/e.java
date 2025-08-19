package com.alipay.sdk.m.q;

import android.content.Context;
import com.alipay.sdk.m.o.a;
import com.bytedance.memoryx.StringBuilderCache;
import java.nio.charset.Charset;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class e extends com.alipay.sdk.m.p.e {
    @Override // com.alipay.sdk.m.p.e
    public String a(com.alipay.sdk.m.s.a aVar, String str, JSONObject jSONObject) {
        return str;
    }

    @Override // com.alipay.sdk.m.p.e
    public JSONObject a() {
        return null;
    }

    @Override // com.alipay.sdk.m.p.e
    public boolean c() {
        return false;
    }

    @Override // com.alipay.sdk.m.p.e
    public Map<String, String> a(boolean z, String str) {
        return new HashMap();
    }

    @Override // com.alipay.sdk.m.p.e
    public com.alipay.sdk.m.p.b a(com.alipay.sdk.m.s.a aVar, Context context, String str) throws Throwable {
        com.alipay.sdk.m.u.e.d("mspl", "mdap post");
        byte[] bArrA = com.alipay.sdk.m.n.b.a(str.getBytes(Charset.forName("UTF-8")));
        HashMap map = new HashMap();
        map.put("utdId", com.alipay.sdk.m.s.b.d().c());
        map.put("logHeader", "RAW");
        map.put("bizCode", "alipaysdk");
        map.put("productId", "alipaysdk_android");
        map.put("Content-Encoding", "Gzip");
        map.put("productVersion", "15.8.15");
        a.b bVarA = com.alipay.sdk.m.o.a.a(context, new a.C0028a("https://loggw-exsdk.alipay.com/loggw/logUpload.do", map, bArrA));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mdap got ");
        sb.append(bVarA);
        com.alipay.sdk.m.u.e.d("mspl", StringBuilderCache.release(sb));
        if (bVarA != null) {
            boolean zA = com.alipay.sdk.m.p.e.a(bVarA);
            try {
                byte[] bArrB = bVarA.c;
                if (zA) {
                    bArrB = com.alipay.sdk.m.n.b.b(bArrB);
                }
                return new com.alipay.sdk.m.p.b("", new String(bArrB, Charset.forName("UTF-8")));
            } catch (Exception e) {
                com.alipay.sdk.m.u.e.a(e);
                return null;
            }
        }
        throw new RuntimeException("Response is null");
    }
}
