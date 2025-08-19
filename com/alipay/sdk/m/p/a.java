package com.alipay.sdk.m.p;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes.dex */
public class a {
    public static String c(String str) {
        if (!str.contains("app_userid")) {
            return null;
        }
        return b(str);
    }

    public static String d(String str) {
        if (!str.contains("biz_no")) {
            return null;
        }
        return b(str);
    }

    public static String e(String str) {
        if (!str.contains("biz_type")) {
            return null;
        }
        return b(str);
    }

    public static String b(String str) {
        String[] strArrSplit = str.split("=");
        if (strArrSplit.length > 1) {
            String str2 = strArrSplit[1];
            if (str2.contains("\"")) {
                return str2.replaceAll("\"", "");
            }
            return str2;
        }
        return null;
    }

    public static String f(String str) {
        if (str.contains("trade_no") && !str.startsWith("out_trade_no")) {
            return b(str);
        }
        return null;
    }

    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String[] strArrSplit = str.split("&");
        if (strArrSplit.length == 0) {
            return "";
        }
        String strE = null;
        String strD = null;
        String strF = null;
        String strC = null;
        for (String str2 : strArrSplit) {
            if (TextUtils.isEmpty(strE)) {
                strE = e(str2);
            }
            if (TextUtils.isEmpty(strD)) {
                strD = d(str2);
            }
            if (TextUtils.isEmpty(strF)) {
                strF = f(str2);
            }
            if (TextUtils.isEmpty(strC)) {
                strC = c(str2);
            }
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(strE)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("biz_type=");
            sb2.append(strE);
            sb2.append(";");
            sb.append(StringBuilderCache.release(sb2));
        }
        if (!TextUtils.isEmpty(strD)) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("biz_no=");
            sb3.append(strD);
            sb3.append(";");
            sb.append(StringBuilderCache.release(sb3));
        }
        if (!TextUtils.isEmpty(strF)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("trade_no=");
            sb4.append(strF);
            sb4.append(";");
            sb.append(StringBuilderCache.release(sb4));
        }
        if (!TextUtils.isEmpty(strC)) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("app_userid=");
            sb5.append(strC);
            sb5.append(";");
            sb.append(StringBuilderCache.release(sb5));
        }
        String string = sb.toString();
        if (string.endsWith(";")) {
            return string.substring(0, string.length() - 1);
        }
        return string;
    }
}
