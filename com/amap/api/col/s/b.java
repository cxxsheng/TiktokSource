package com.amap.api.col.s;

import O.O;
import android.content.Context;
import com.amap.api.services.core.ServiceSettings;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public abstract class b<T, V> extends a<T, V> {
    @Override // com.amap.api.col.s.a
    public abstract V a(String str);

    @Override // com.amap.api.col.s.a
    public abstract String a_();

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.df
    public Map<String, String> e() {
        return null;
    }

    @Override // com.amap.api.col.s.a, com.amap.api.col.s.df
    public Map<String, String> f() {
        HashMap map = new HashMap();
        map.put("Content-Type", "application/x-www-form-urlencoded");
        map.put("Accept-Encoding", "gzip");
        map.put("User-Agent", "AMAP SDK Android Search 9.3.1");
        map.put("X-INFO", bn.a(((a) this).e));
        map.put("platinfo", String.format("platform=Android&sdkversion=%s&product=%s", "9.3.1", "sea"));
        map.put("logversion", "2.1");
        return map;
    }

    @Override // com.amap.api.col.s.df
    public byte[] g() {
        try {
            String strA_ = a_();
            StringBuffer stringBuffer = new StringBuffer();
            if (strA_ != null) {
                stringBuffer.append(strA_);
                stringBuffer.append("&");
            }
            stringBuffer.append("language=");
            stringBuffer.append(ServiceSettings.getInstance().getLanguage());
            String string = stringBuffer.toString();
            String strC = c(string);
            StringBuffer stringBuffer2 = new StringBuffer();
            stringBuffer2.append(string);
            String strA = bn.a();
            stringBuffer2.append("&ts=".concat(String.valueOf(strA)));
            stringBuffer2.append(O.C("&scode=", bn.a(((a) this).e, strA, strC)));
            return stringBuffer2.toString().getBytes("utf-8");
        } catch (Throwable th) {
            i.a(th, "ProtocalHandler", "getEntity");
            return null;
        }
    }

    public static String b(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLEncoder.encode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            i.a(e, "ProtocalHandler", "strEncoderUnsupportedEncodingException");
            return "";
        } catch (Exception e2) {
            i.a(e2, "ProtocalHandler", "strEncoderException");
            return "";
        }
    }

    public static String e(String str) {
        if (str == null) {
            return str;
        }
        try {
            return URLDecoder.decode(str, "utf-8");
        } catch (UnsupportedEncodingException e) {
            i.a(e, "ProtocalHandler", "strReEncoder");
            return "";
        } catch (Exception e2) {
            i.a(e2, "ProtocalHandler", "strReEncoderException");
            return "";
        }
    }

    public static String c(String str) {
        String[] strArrSplit = str.split("&");
        Arrays.sort(strArrSplit);
        StringBuffer stringBuffer = new StringBuffer();
        for (String str2 : strArrSplit) {
            stringBuffer.append(e(str2));
            stringBuffer.append("&");
        }
        String string = stringBuffer.toString();
        if (string.length() > 1) {
            return (String) string.subSequence(0, string.length() - 1);
        }
        return str;
    }

    public b(Context context, T t2) {
        super(context, t2);
    }
}
