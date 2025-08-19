package com.bef.effectsdk;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes4.dex */
public class GeneralParam {
    public static GetNetWorkInfo sGetNetworkInfo;

    public interface GetNetWorkInfo {
        int checkUrl(String str);

        HashMap<String, String> getHeader(String str);

        HashMap<String, String> getParam(String str);
    }

    public static native String nativeGetParamByKey(String str);

    public static native void nativeSetParamWithKey(String str, String str2);

    public static native void nativeSetParams(HashMap<String, String> map);

    public static void setNetWorkInfoCallback(GetNetWorkInfo getNetWorkInfo) {
        sGetNetworkInfo = getNetWorkInfo;
    }

    public static void setParams(HashMap<String, String> map) {
        nativeSetParams(map);
    }

    public static String getParamByKey(String str) {
        return nativeGetParamByKey(str);
    }

    public static int checkUrlStr(String str) {
        GetNetWorkInfo getNetWorkInfo = sGetNetworkInfo;
        if (getNetWorkInfo == null) {
            return 0;
        }
        return getNetWorkInfo.checkUrl(str);
    }

    public static String getHeaderStr(String str) {
        GetNetWorkInfo getNetWorkInfo = sGetNetworkInfo;
        if (getNetWorkInfo == null) {
            return "";
        }
        return convertMapToString(getNetWorkInfo.getHeader(str));
    }

    public static String getParamStr(String str) {
        GetNetWorkInfo getNetWorkInfo = sGetNetworkInfo;
        if (getNetWorkInfo == null) {
            return "";
        }
        return convertMapToString(getNetWorkInfo.getParam(str));
    }

    public static String convertMapToString(HashMap<String, String> map) {
        if (map.isEmpty()) {
            return "";
        }
        Iterator<Map.Entry<String, String>> it = map.entrySet().iterator();
        Map.Entry<String, String> next = it.next();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(next.getKey());
        sb.append("=");
        sb.append(next.getValue());
        String strRelease = StringBuilderCache.release(sb);
        while (it.hasNext()) {
            Map.Entry<String, String> next2 = it.next();
            String key = next2.getKey();
            String value = next2.getValue();
            if (!key.isEmpty() && !value.isEmpty()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("&");
                sb2.append(key);
                sb2.append("=");
                sb2.append(value);
                strRelease = StringBuilderCache.release(sb2);
            }
        }
        return strRelease;
    }

    public static void setParamWithKey(String str, String str2) {
        nativeSetParamWithKey(str, str2);
    }
}
