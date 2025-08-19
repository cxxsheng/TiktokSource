package com.byted.cast.common.config;

import android.os.Build;
import android.text.TextUtils;
import com.byted.cast.common.Logger;
import com.byted.cast.common.StringUtil;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes3.dex */
public class ConfigUtils {
    public static String getBuildVersion() {
        return "6.72.0.17";
    }

    public static float getOSVersionF() {
        String[] strArrSplit = Build.VERSION.RELEASE.split("\\.");
        StringBuilder sb = new StringBuilder();
        int i = 0;
        for (int i2 = 0; i2 < strArrSplit.length; i2++) {
            if (StringUtil.isNumeric(strArrSplit[i2])) {
                sb.append(strArrSplit[i2]);
                if (i == 0) {
                    sb.append(".");
                }
                i++;
            }
        }
        int length = sb.length() - 1;
        if (length >= 0 && '.' == sb.charAt(length)) {
            sb.deleteCharAt(length);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getOSVersionF, newVersion:");
        sb2.append((Object) sb);
        Logger.i("ConfigUtils", StringBuilderCache.release(sb2));
        if (sb.length() == 0) {
            Logger.w("ConfigUtils", "getOSVersionF, parse Build.VERSION.RELEASE error, use default version 8.0");
            return 8.0f;
        }
        try {
            return Float.parseFloat(sb.toString());
        } catch (Exception unused) {
            Logger.w("ConfigUtils", "getOSVersionF, parse float error, use default version 8.0");
            return 8.0f;
        }
    }

    public static String getLastId(String str) {
        if (!TextUtils.isEmpty(str)) {
            return str.substring(str.length() - 1);
        }
        return "0";
    }

    public static String is2String(InputStream inputStream) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            String line = bufferedReader.readLine();
            if (line != null) {
                sb.append(line);
            } else {
                return sb.toString().trim();
            }
        }
    }

    public static <T> List<T> castList(Object obj, Class<T> cls) {
        ArrayList arrayList = new ArrayList();
        if (obj instanceof List) {
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(cls.cast(it.next()));
            }
        }
        return arrayList;
    }

    public static <K, V> Map<K, V> castMap(Object obj, Class<K> cls, Class<V> cls2) {
        HashMap map = new HashMap();
        if (obj instanceof Map) {
            for (Map.Entry<K, V> entry : ((Map) obj).entrySet()) {
                map.put(cls.cast(entry.getKey()), cls2.cast(entry.getValue()));
            }
        }
        return map;
    }
}
