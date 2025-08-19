package com.amap.api.col.s;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.amap.api.col.s.bo;
import com.bytedance.memoryx.StringBuilderCache;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes41.dex */
public final class cb {
    public static final String a = bw.c("SRFZHZUVZT3BOa0ZiemZRQQ");
    public static final String b = bw.c("FbGJzX3Nkaw");
    public static final String c = bw.c("SWjJuYVh2eEMwSzVmNklFSmh0UXpVb2xtOVM4eU9Ua3E");
    public static final String d = bw.c("FQU5EU0RLMTA");
    public static final String e = bw.c("FMTAw");
    public static boolean f = false;
    public String g = "";

    public static bo.a a() {
        return new bo.a() { // from class: com.amap.api.col.s.cb.1
            public cb a = new cb();

            @Override // com.amap.api.col.s.bo.a
            public final Map<String, String> b() {
                return this.a.b();
            }

            @Override // com.amap.api.col.s.bo.a
            public final String a() {
                return cb.c();
            }

            @Override // com.amap.api.col.s.bo.a
            public final String a(Context context, String str) {
                return cb.a(context, str);
            }

            @Override // com.amap.api.col.s.bo.a
            public final df a(byte[] bArr, Map<String, String> map) {
                return new cy(bArr, map);
            }

            @Override // com.amap.api.col.s.bo.a
            public final String a(String str, String str2, String str3, String str4) {
                return this.a.a(str, str2, str3, str4);
            }
        };
    }

    public static String c() {
        return cc.a();
    }

    private String d() {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        String strA = bp.a("TUpJaVFGNk5LXHtSX1ZwQlRiV1VVZmtYWU1haV1hYWHCiXJtZcKLdmp8wpFewo1/wphwwoFzZmR8aWp6X2k6XsKDwoF+WGbChGdAScKLwoVXfmNxYEvCjcKLSG7CjGNvwoZtVFZ7WMKXYMKfwo5dZcKHfzZXUG85X0hNOVJrb2U8ZlJGW8KCe8KOV8KQWllrcGrCjcKIT25lUHPCicKGVsKKeG5fwp56XsKbc8KJbUVYR0pqU09gfE5/WT5YeHNAwoDCh1Z4V8KQT3JQYmxQbcKYwpFxdG/Ci3rCmMKQwop+YVbCmWFxwpxBdW07Zjp/ODlAbcKEY1pQwoJowohbV1VmV1laWmtcYGbClXfCk2NvesKdwohdWFnCol/CjWTCmMKicG1ENnAvPFtpcXtfclhfXsKAwolgRWNbS29OwpFafV3CkMKLTcKCwolrU3DCmGnCmX9wdsKPcXDCg3LCnFpGcDVTeTxNWW07bXJePVRfQn3ChGNraFhbwpNcwpXChMKNaFVjeVF8wojChm9YbmvChGDCmHvChGVQWjo0Z3o9djleOztWcVxSfWE9woLChkZdcGTCgVzCjMKUVE12wpV5bcKVwprCnntZworCgsKfwpHCksKnwpHClURURW9YaDtwXU1bck5YX3hSVFZUYlxKWFlua1xeYm9jU8KDa3ZrwpZ5am9Za3jCknR3fA");
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < strA.length(); i++) {
            stringBuffer.append((char) (strA.charAt(i) - (i % 48)));
        }
        String string = stringBuffer.toString();
        StringBuffer stringBuffer2 = new StringBuffer();
        for (int i2 = 0; i2 < string.length() / 2; i2++) {
            stringBuffer2.append((char) ((string.charAt(i2) + string.charAt((string.length() - 1) - i2)) / 2));
        }
        String string2 = stringBuffer2.toString();
        this.g = string2;
        return string2;
    }

    public final synchronized Map<String, String> b() {
        if (f) {
            return null;
        }
        f = true;
        HashMap map = new HashMap();
        map.put(bw.c("FZW50"), bw.c("FMg"));
        StringBuilder sb = new StringBuilder();
        sb.append(bw.c("SY2hhbm5lbD0"));
        String str = b;
        sb.append(str);
        sb.append(bw.c("SJmRpdj0"));
        String str2 = d;
        sb.append(str2);
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(str);
        stringBuffer.append(str2);
        stringBuffer.append(bw.c("FQA"));
        stringBuffer.append(c);
        String strA = ce.a(stringBuffer.toString());
        sb.append(bw.c("FJnNpZ249"));
        sb.append(strA.toUpperCase(Locale.US));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(bw.c("SJm91dHB1dD1qc29u"));
        sb2.append("\u0000");
        sb.append(StringBuilderCache.release(sb2));
        map.put(bw.c("FaW4"), bz.a(cv.a(sb.toString().getBytes(), a.getBytes())));
        map.put(bw.c("Sa2V5dA"), e);
        return map;
    }

    public static String a(Context context, String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt(bw.c("UY29kZQ")) == 1) {
                String strOptString = new JSONObject(jSONObject.optString(bw.c("FZGF0YQ"))).optString(bw.c("FYWRpdQ"));
                if (!TextUtils.isEmpty(strOptString)) {
                    cc.a(strOptString);
                    bx.a(context).a(strOptString);
                    return strOptString;
                }
                return "";
            }
            return "";
        } catch (JSONException e2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            return "";
        }
    }

    public final String a(String str, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(bw.c("LdGlk"), str);
            jSONObject.put(bw.c("FZGl1"), str2);
            jSONObject.put(bw.c("AZGl1Mg"), str3);
            jSONObject.put(bw.c("EZGl1Mw"), str4);
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        if (TextUtils.isEmpty(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString)) {
            return null;
        }
        String strA = ce.a();
        if (!TextUtils.isEmpty(strA)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
            sb.append("\u0000");
            String strA2 = bz.a(cv.a(StringBuilderCache.release(sb).getBytes(), strA.getBytes()));
            if (!TextUtils.isEmpty(strA2)) {
                try {
                    String strA3 = bz.a(cd.a(strA.getBytes("utf-8"), cd.a(d())));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(bw.c("Fa2V5PQ"));
                    sb2.append(URLEncoder.encode(strA3));
                    sb2.append(bw.c("SJmRhdGE9"));
                    sb2.append(URLEncoder.encode(strA2));
                    return StringBuilderCache.release(sb2);
                } catch (Throwable th2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
            }
        }
        return null;
    }
}
