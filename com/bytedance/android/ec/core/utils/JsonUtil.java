package com.bytedance.android.ec.core.utils;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECHybridGsonUtilKt;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class JsonUtil {
    public static final JsonUtil INSTANCE = new JsonUtil();

    public final Map<String, String> convert2MapOrNull(Object obj) {
        return convert2MapOrNull(toJsonOrNull(obj));
    }

    public final String toJsonOrNull(Object obj) {
        if (obj == null) {
            return null;
        }
        String json = GsonUtil.toJson(obj);
        if (!(!Intrinsics.areEqual(json, "{}"))) {
            return null;
        }
        return json;
    }

    public final JSONObject buildJSONFromSchema(String schema) throws JSONException {
        Intrinsics.checkNotNullParameter(schema, "schema");
        try {
            UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(schema);
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : urlBuilderV2.queryMap().entrySet()) {
                JSONObject jSONObjectOrNull = ECHybridGsonUtilKt.toJSONObjectOrNull(entry.getValue());
                if (jSONObjectOrNull != null) {
                    jSONObject.put(entry.getKey(), jSONObjectOrNull);
                } else {
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            return jSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.JsonUtil", "buildJSONFromSchema", "java/lang/Exception", ProfileManager.VERSION);
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("json");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("buildJSONFromSchema fail schema: ");
            sb.append(schema);
            ILogger.DefaultImpls.e$default(eCLoggerTag, StringBuilderCache.release(sb), null, 2, null);
            return new JSONObject();
        }
    }

    public final Map<String, String> convert2MapOrNull(String str) {
        boolean z;
        Object obj;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            z = false;
        } else {
            z = true;
        }
        Object obj2 = null;
        if (z || Intrinsics.areEqual(str, "{}")) {
            return null;
        }
        try {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(str, JsonObject.class);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonObject.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                CharSequence charSequence = (CharSequence) entry.getKey();
                if (charSequence != null && !StringsKt__StringsKt.isBlank(charSequence)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (!z2) {
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    if (jsonElement != null && jsonElement.isJsonPrimitive()) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z7) {
                        String asString = ((JsonElement) entry.getValue()).getAsString();
                        if (asString != null && !StringsKt__StringsKt.isBlank(asString)) {
                            z8 = false;
                        } else {
                            z8 = true;
                        }
                        if (!(!z8)) {
                            asString = null;
                        }
                        if (asString != null) {
                            linkedHashMap.put(entry.getKey(), asString);
                        }
                    }
                }
                CharSequence charSequence2 = (CharSequence) entry.getKey();
                if (charSequence2 != null && !StringsKt__StringsKt.isBlank(charSequence2)) {
                    z3 = false;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    JsonElement jsonElement2 = (JsonElement) entry.getValue();
                    if (jsonElement2 != null && jsonElement2.isJsonObject()) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    if (z4) {
                        String json = GsonUtil.toJson(entry.getValue());
                        if (json != null && !StringsKt__StringsKt.isBlank(json)) {
                            z5 = false;
                        } else {
                            z5 = true;
                        }
                        if (!z5 && !Intrinsics.areEqual(json, "{}")) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        if (!z6) {
                            json = null;
                        }
                        if (json != null) {
                            linkedHashMap.put(entry.getKey(), json);
                        }
                    }
                }
            }
            boolean z9 = !linkedHashMap.isEmpty();
            Object obj3 = linkedHashMap;
            if (!z9) {
                obj3 = null;
            }
            Result.m1866constructorimpl(obj3);
            obj = obj3;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ut.JsonUtil", "con14maornu", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            obj = objCreateFailure;
        }
        if (!Result.m1872isFailureimpl(obj)) {
            obj2 = obj;
        }
        return (Map) obj2;
    }

    public final <T> T fromJsonObject(JSONObject jSONObject, Class<T> clazz) {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        if (jSONObject != null && (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)) != null) {
            return (T) INSTANCE.fromJson(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, clazz);
        }
        return null;
    }

    public final <T> T fromJson(String json, Class<T> clazz) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            return (T) new Gson().fromJson(json, (Class) clazz);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.JsonUtil", "fj", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
