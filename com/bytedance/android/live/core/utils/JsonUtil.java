package com.bytedance.android.live.core.utils;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class JsonUtil {
    public static final JsonParser LIZ = new JsonParser();

    public static Map<String, String> jsonObjectToMap(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new HashMap();
        }
        HashMap map = new HashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(next, strOptString);
            }
        }
        return map;
    }

    public static String toJSONString(Object obj) {
        if (obj == null) {
            return "";
        }
        try {
            return GsonHelper.get().toJson(obj);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.JsonUtil", "tjsonstr", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }

    public static JsonObject parseObject(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return LIZ.parse(str).getAsJsonObject();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.JsonUtil", "parseObject", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }

    public static <T> T parse(String str, Type type) {
        if (str == null) {
            return null;
        }
        try {
            return (T) GsonHelper.get().fromJson(str, type);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.ut.JsonUtil", "pa", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static <T> T parseObject(String str, Class<T> cls) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return (T) GsonHelper.get().fromJson(str, (Class) cls);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.co.ut.JsonUtil", "parseObject", "java/lang/Throwable", ProfileManager.VERSION);
            throw new JsonParseException(th);
        }
    }
}
