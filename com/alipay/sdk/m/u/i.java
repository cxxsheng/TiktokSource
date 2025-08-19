package com.alipay.sdk.m.u;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes21.dex */
public class i {
    public static String a(String str) {
        String strSubstring = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] strArrSplit = str.split(";");
        for (int i = 0; i < strArrSplit.length; i++) {
            if (strArrSplit[i].startsWith("result={") && strArrSplit[i].endsWith("}")) {
                String[] strArrSplit2 = strArrSplit[i].substring(8, r2.length() - 1).split("&");
                int i2 = 0;
                while (true) {
                    if (i2 >= strArrSplit2.length) {
                        break;
                    }
                    if (strArrSplit2[i2].startsWith("trade_token=\"") && strArrSplit2[i2].endsWith("\"")) {
                        strSubstring = strArrSplit2[i2].substring(13, r2.length() - 1);
                        break;
                    }
                    if (strArrSplit2[i2].startsWith("trade_token=")) {
                        strSubstring = strArrSplit2[i2].substring(12);
                        break;
                    }
                    i2++;
                }
            }
        }
        return strSubstring;
    }

    public static String a(com.alipay.sdk.m.s.a aVar, Context context) {
        String strA = j.a(aVar, context, "pref_trade_token", "");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get trade token: ");
        sb.append(strA);
        e.b("mspl", StringBuilderCache.release(sb));
        return strA;
    }

    public static void a(com.alipay.sdk.m.s.a aVar, Context context, String str) {
        try {
            String strA = a(str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("trade token: ");
            sb.append(strA);
            e.b("mspl", StringBuilderCache.release(sb));
            if (!TextUtils.isEmpty(strA)) {
                j.b(aVar, context, "pref_trade_token", strA);
            }
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "SaveTradeTokenError", th);
            e.a(th);
        }
    }
}
