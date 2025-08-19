package com.alibaba.a.b.d;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public class q {
    public static String a(Object obj) {
        if (obj == null) {
            return "";
        }
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof Integer) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("");
            sb.append(((Integer) obj).intValue());
            return StringBuilderCache.release(sb);
        }
        if (obj instanceof Long) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(((Long) obj).longValue());
            return StringBuilderCache.release(sb2);
        }
        if (obj instanceof Double) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("");
            sb3.append(((Double) obj).doubleValue());
            return StringBuilderCache.release(sb3);
        }
        if (obj instanceof Float) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("");
            sb4.append(((Float) obj).floatValue());
            return StringBuilderCache.release(sb4);
        }
        if (obj instanceof Short) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("");
            sb5.append((int) ((Short) obj).shortValue());
            return StringBuilderCache.release(sb5);
        }
        if (!(obj instanceof Byte)) {
            return obj instanceof Boolean ? ((Boolean) obj).toString() : obj instanceof Character ? ((Character) obj).toString() : obj.toString();
        }
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("");
        sb6.append((int) ((Byte) obj).byteValue());
        return StringBuilderCache.release(sb6);
    }

    public static Map<String, String> a(Map<String, String> map) {
        if (map == null) {
            return map;
        }
        HashMap map2 = new HashMap();
        for (String str : map.keySet()) {
            if (str instanceof String) {
                String str2 = map.get(str);
                if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                    try {
                        map2.put(URLEncoder.encode(str, "UTF-8"), URLEncoder.encode(str2, "UTF-8"));
                    } catch (UnsupportedEncodingException e) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            }
        }
        return map2;
    }

    public static String b(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer();
        boolean z = true;
        for (String str : map.keySet()) {
            String strA = a(map.get(str));
            String strA2 = a(str);
            if (strA != null && strA2 != null) {
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(strA2);
                    sb.append("=");
                    sb.append(strA);
                    stringBuffer.append(StringBuilderCache.release(sb));
                    z = false;
                } else {
                    stringBuffer.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strA2);
                    sb2.append("=");
                    sb2.append(strA);
                    stringBuffer.append(StringBuilderCache.release(sb2));
                }
            }
        }
        return stringBuffer.toString();
    }
}
