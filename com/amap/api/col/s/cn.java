package com.amap.api.col.s;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class cn extends br {
    public JSONObject a;
    public Context b;

    @Override // com.amap.api.col.s.df
    public final String c() {
        return "core";
    }

    @Override // com.amap.api.col.s.df
    public final Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.df
    public final String h() {
        if (bq.a().b()) {
            return "https://restsdk.amap.com/sdk/compliance/params";
        }
        return "http://restsdk.amap.com/sdk/compliance/params";
    }

    @Override // com.amap.api.col.s.df
    public final Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android core 4.2.9");
        map.put("X-INFO", bn.a(this.b));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "4.2.9", "core"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.amap.api.col.s.df
    public final byte[] g() {
        try {
            StringBuffer stringBuffer = new StringBuffer();
            JSONObject jSONObject = this.a;
            if (jSONObject != null) {
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String string = this.a.get(next).toString();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(next);
                    sb.append("=");
                    sb.append(URLEncoder.encode(string, "utf-8"));
                    sb.append("&");
                    stringBuffer.append(StringBuilderCache.release(sb));
                }
            }
            stringBuffer.append("output=json");
            String strF = bk.f(this.b);
            stringBuffer.append("&key=".concat(String.valueOf(strF)));
            String strA = bn.a();
            stringBuffer.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer.append("&scode=" + bn.a(this.b, strA, "key=".concat(String.valueOf(strF))));
            return stringBuffer.toString().getBytes("utf-8");
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return null;
        }
    }
}
