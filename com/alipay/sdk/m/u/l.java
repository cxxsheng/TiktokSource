package com.alipay.sdk.m.u;

import O.O;
import com.GlobalProxyLancet;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;

/* loaded from: classes21.dex */
public class l {
    public static Map<String, String> a() {
        com.alipay.sdk.m.j.c cVarB = com.alipay.sdk.m.j.c.b(com.alipay.sdk.m.j.c.CANCELED.b());
        HashMap map = new HashMap();
        map.put("resultStatus", Integer.toString(cVarB.b()));
        map.put("memo", cVarB.a());
        map.put("result", "");
        return map;
    }

    public static Map<String, String> a(String str) {
        String[] strArrSplit = str.split(";");
        HashMap map = new HashMap();
        for (String str2 : strArrSplit) {
            String strSubstring = str2.substring(0, str2.indexOf("={"));
            map.put(strSubstring, b(str2, strSubstring));
        }
        return map;
    }

    public static Map<String, String> a(com.alipay.sdk.m.s.a aVar, String str) {
        Map<String, String> mapA = a();
        try {
            mapA = a(str);
            return mapA;
        } catch (Throwable th) {
            com.alipay.sdk.m.k.a.a(aVar, "biz", "FormatResultEx", th);
            return mapA;
        }
    }

    public static String b(String str, String str2) {
        new StringBuilder();
        String strC = O.C(str2, "={");
        return str.substring(str.indexOf(strC) + strC.length(), str.lastIndexOf("}"));
    }

    public static String a(String str, String str2) {
        try {
            Matcher matcher = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile(O.C("(^|;)", str2, "=\\{([^}]*?)\\}")).matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
            return "?";
        } catch (Throwable th) {
            e.a(th);
            return "?";
        }
    }
}
