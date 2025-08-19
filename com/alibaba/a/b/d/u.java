package com.alibaba.a.b.d;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.linkcommon.cybergarage.upnp.UPnP;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.Map;
import java.util.Set;

/* loaded from: classes41.dex */
public class u {
    public static final String a = "u";

    public static String a(String str) {
        if (str == null) {
            return "";
        }
        try {
            return URLEncoder.encode(str, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return str;
        }
    }

    public static String a(String str, String str2, String str3, String str4) {
        String strRelease;
        String str5 = str4;
        String str6 = str3;
        Context contextC = com.alibaba.a.b.a.c();
        String strF = b.f();
        String strC = b.c();
        if (strC == null) {
            strC = "";
        }
        String str7 = d.a(contextC).get(com.alibaba.a.b.e.a.APPVERSION.toString());
        String str8 = d.a(contextC).get(com.alibaba.a.b.e.a.OS.toString());
        String str9 = d.a(contextC).get(com.alibaba.a.b.e.a.UTDID.toString());
        String strValueOf = String.valueOf(System.currentTimeMillis());
        com.alibaba.a.b.f.b bVarD = com.alibaba.a.b.a.d();
        boolean z = bVarD instanceof com.alibaba.a.b.f.c;
        String str10 = ProfileManager.VERSION;
        String str11 = "0";
        if (!z) {
            if (bVarD instanceof com.alibaba.a.b.f.a) {
                if (!((com.alibaba.a.b.f.a) bVarD).b()) {
                    str10 = "0";
                }
                str11 = str10;
                str10 = "0";
            } else {
                str10 = "0";
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strF);
        sb.append(strC);
        sb.append(str7);
        sb.append(str8);
        sb.append("2.6.4.8_for_bc_dns");
        sb.append(str9);
        sb.append(strValueOf);
        sb.append(UPnP.VERSION);
        sb.append(str10);
        if (str6 == null) {
            str6 = "";
        }
        sb.append(str6);
        if (str5 == null) {
            str5 = "";
        }
        sb.append(str5);
        String strA = bVarD.a(j.b(StringBuilderCache.release(sb).getBytes()));
        if (TextUtils.isEmpty(str2)) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(str2);
            sb2.append("&");
            strRelease = StringBuilderCache.release(sb2);
        }
        return String.format("%s?%sak=%s&av=%s&c=%s&v=%s&s=%s&d=%s&sv=%s&p=%s&t=%s&u=%s&is=%s&k=%s", str, strRelease, a(strF), a(str7), a(strC), a(UPnP.VERSION), a(strA), a(str9), "2.6.4.8_for_bc_dns", str8, strValueOf, "", str10, str11);
    }

    public static String a(String str, Map<String, Object> map, Map<String, Object> map2) {
        String strA;
        String strRelease = "";
        if (map2 != null && map2.size() > 0) {
            Set<String> setKeySet = map2.keySet();
            String[] strArr = new String[setKeySet.size()];
            setKeySet.toArray(strArr);
            for (String str2 : g.a().a(strArr, true)) {
                byte[] bArr = (byte[]) map2.get(str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strRelease);
                sb.append(str2);
                sb.append(j.b(bArr));
                strRelease = StringBuilderCache.release(sb);
            }
        }
        try {
            strA = a(str, null, null, strRelease);
        } catch (Throwable unused) {
            strA = a(com.alibaba.a.b.a.a.a(), null, null, strRelease);
        }
        String str3 = com.alibaba.a.b.a.a.b;
        if (TextUtils.isEmpty(str3)) {
            return strA;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strA);
        sb2.append("&dk=");
        sb2.append(URLEncoder.encode(str3, "UTF-8"));
        return StringBuilderCache.release(sb2);
    }
}
