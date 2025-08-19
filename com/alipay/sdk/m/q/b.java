package com.alipay.sdk.m.q;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public class b extends com.alipay.sdk.m.p.e {
    @Override // com.alipay.sdk.m.p.e
    public String b() {
        return "5.0.0";
    }

    @Override // com.alipay.sdk.m.p.e
    public boolean c() {
        return true;
    }

    @Override // com.alipay.sdk.m.p.e
    public JSONObject a() {
        return com.alipay.sdk.m.p.e.a("sdkConfig", "obtain");
    }

    @Override // com.alipay.sdk.m.p.e
    public String a(com.alipay.sdk.m.s.a aVar, HashMap<String, String> map, HashMap<String, String> map2) {
        if (map2 == null) {
            map2 = new HashMap<>();
        }
        map2.putAll(com.alipay.sdk.m.u.a.a(aVar));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cf ");
        sb.append(map2);
        com.alipay.sdk.m.u.e.d("mspl", StringBuilderCache.release(sb));
        return super.a(aVar, map, map2);
    }
}
