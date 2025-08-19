package com.alibaba.a.b.d;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes41.dex */
public class h {
    public static String a(String str) {
        return TextUtils.isEmpty(str) ? Constants.ACCEPT_TIME_SEPARATOR_SERVER : str;
    }

    public static String a(String str, String str2, String str3, String str4, String str5, Map<String, String> map, String str6, String str7) {
        HashMap map2 = new HashMap();
        if (map != null) {
            map2.putAll(map);
        }
        if (!TextUtils.isEmpty(str)) {
            map2.put(com.alibaba.a.b.e.a.PAGE.toString(), str);
        }
        map2.put(com.alibaba.a.b.e.a.EVENTID.toString(), str2);
        if (!TextUtils.isEmpty(str3)) {
            map2.put(com.alibaba.a.b.e.a.ARG1.toString(), str3);
        }
        if (!TextUtils.isEmpty(str4)) {
            map2.put(com.alibaba.a.b.e.a.ARG2.toString(), str4);
        }
        if (!TextUtils.isEmpty(str5)) {
            map2.put(com.alibaba.a.b.e.a.ARG3.toString(), str5);
        }
        if (!TextUtils.isEmpty(str7)) {
            map2.put(com.alibaba.a.b.e.a.RECORD_TIMESTAMP.toString(), str7);
        }
        if (!TextUtils.isEmpty(str6)) {
            map2.put(com.alibaba.a.b.e.a.RESERVE3.toString(), str6);
        }
        return b(map2);
    }

    public static String a(Map<String, String> map) {
        boolean z;
        String strRelease;
        com.alibaba.a.b.e.a aVar;
        StringBuilder sb = new StringBuilder();
        com.alibaba.a.b.e.a[] aVarArrValues = com.alibaba.a.b.e.a.values();
        int length = aVarArrValues.length;
        int i = 0;
        while (true) {
            String strRelease2 = null;
            if (i >= length || (aVar = aVarArrValues[i]) == com.alibaba.a.b.e.a.ARGS) {
                break;
            }
            if (map.containsKey(aVar.toString())) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(map.get(aVar.toString()));
                sb2.append("");
                strRelease2 = StringBuilderCache.release(sb2);
                map.remove(aVar.toString());
            }
            sb.append(a(strRelease2));
            sb.append("||");
            i++;
        }
        com.alibaba.a.b.e.a aVar2 = com.alibaba.a.b.e.a.ARGS;
        if (map.containsKey(aVar2.toString())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(map.get(aVar2.toString()));
            sb3.append("");
            sb.append(a(StringBuilderCache.release(sb3)));
            map.remove(aVar2.toString());
            z = false;
        } else {
            z = true;
        }
        for (String str : map.keySet()) {
            if (map.containsKey(str)) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(map.get(str));
                sb4.append("");
                strRelease = StringBuilderCache.release(sb4);
            } else {
                strRelease = null;
            }
            if (z) {
                if ("StackTrace".equals(str)) {
                    sb.append("StackTrace=====>");
                } else {
                    sb.append(a(str));
                    sb.append("=");
                }
                sb.append(strRelease);
                z = false;
            } else {
                if ("StackTrace".equals(str)) {
                    sb.append(",StackTrace=====>");
                } else {
                    sb.append(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    sb.append(a(str));
                    sb.append("=");
                }
                sb.append(strRelease);
            }
        }
        String string = sb.toString();
        if (TextUtils.isEmpty(string) || !string.endsWith("||")) {
            return string;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(string);
        sb5.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
        return StringBuilderCache.release(sb5);
    }

    public static String b(Map<String, String> map) {
        if (map == null || map.size() <= 0) {
            return null;
        }
        c(map);
        return a(map);
    }

    public static Map<String, String> c(Map<String, String> map) {
        if (map == null) {
            map = new HashMap<>();
        }
        try {
            String strD = b.d();
            if (!TextUtils.isEmpty(strD)) {
                com.alibaba.a.b.e.a aVar = com.alibaba.a.b.e.a.USERNICK;
                if (!map.containsKey(aVar.toString())) {
                    map.put(aVar.toString(), strD);
                }
            }
            String strA = b.a();
            if (!TextUtils.isEmpty(strA)) {
                com.alibaba.a.b.e.a aVar2 = com.alibaba.a.b.e.a.LL_USERNICK;
                if (!map.containsKey(aVar2.toString())) {
                    map.put(aVar2.toString(), strA);
                }
            }
            String strE = b.e();
            if (!TextUtils.isEmpty(strE)) {
                com.alibaba.a.b.e.a aVar3 = com.alibaba.a.b.e.a.USERID;
                if (!map.containsKey(aVar3.toString())) {
                    map.put(aVar3.toString(), strE);
                }
            }
            String strB = b.b();
            if (!TextUtils.isEmpty(strB)) {
                com.alibaba.a.b.e.a aVar4 = com.alibaba.a.b.e.a.LL_USERID;
                if (!map.containsKey(aVar4.toString())) {
                    map.put(aVar4.toString(), strB);
                }
            }
            String strValueOf = String.valueOf(System.currentTimeMillis());
            com.alibaba.a.b.e.a aVar5 = com.alibaba.a.b.e.a.RECORD_TIMESTAMP;
            if (!map.containsKey(aVar5.toString())) {
                map.put(aVar5.toString(), strValueOf);
            }
            com.alibaba.a.b.e.a aVar6 = com.alibaba.a.b.e.a.START_SESSION_TIMESTAMP;
            if (!map.containsKey(aVar6.toString())) {
                map.put(aVar6.toString(), String.valueOf(com.alibaba.a.b.a.f));
            }
            Map<String, String> mapA = d.a(com.alibaba.a.b.a.c());
            if (mapA != null) {
                for (String str : mapA.keySet()) {
                    String str2 = mapA.get(str);
                    if (!TextUtils.isEmpty(str2) && !map.containsKey(str) && !map.containsKey(str)) {
                        map.put(str, str2);
                    }
                }
            }
            String strD2 = d(map);
            if (!TextUtils.isEmpty(strD2)) {
                com.alibaba.a.b.e.a aVar7 = com.alibaba.a.b.e.a.RESERVES;
                if (!map.containsKey(aVar7.toString())) {
                    map.put(aVar7.toString(), strD2);
                }
            }
        } catch (Throwable unused) {
        }
        return map;
    }

    public static String d(Map<String, String> map) {
        String strRelease = "_ap=1";
        if ("y".equalsIgnoreCase(map.get(com.alibaba.a.b.e.a.OS.toString()))) {
            String strB = d.b();
            if (!TextUtils.isEmpty(strB)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_ap=1");
                sb.append(",_did=");
                sb.append(strB);
                strRelease = StringBuilderCache.release(sb);
            }
        }
        String str = map.get(com.alibaba.a.b.e.a.APPKEY.toString());
        if (TextUtils.isEmpty(b.f()) || TextUtils.isEmpty(str) || b.f().equalsIgnoreCase(str)) {
            return strRelease;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(",_mak=");
        sb2.append(b.f());
        return StringBuilderCache.release(sb2);
    }
}
