package com.bytedance.android.gamecp.common.utils;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.common.utils.UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.TypeAdapter;
import com.google.gson.internal.bind.TypeAdapters;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import com.ss.android.ugc.aweme.json.JsonElementSortNameTypeAdapter;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class UtilsKt {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2) new Function0<UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2.AnonymousClass1>() { // from class: com.bytedance.android.gamecp.common.utils.UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2
        /* JADX WARN: Type inference failed for: r0v0, types: [com.bytedance.android.gamecp.common.utils.UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2$1] */
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ AnonymousClass1 invoke() {
            return new TypeAdapter<JsonElement>() { // from class: com.bytedance.android.gamecp.common.utils.UtilsKt$JS_SAFE_ELEMENT_ADAPTER$2.1
                @Override // com.google.gson.TypeAdapter
                /* renamed from: read */
                public final JsonElement com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(JsonReader jsonReader) {
                    TypeAdapter<JsonElement> typeAdapter = TypeAdapters.JSON_ELEMENT;
                    if (this == typeAdapter) {
                        return JsonElementSortNameTypeAdapter.INSTANCE.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
                    }
                    JsonElement jsonElementCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___ = typeAdapter.com_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___(jsonReader);
                    Intrinsics.checkNotNullExpressionValue(jsonElementCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___, "read(...)");
                    return jsonElementCom_google_gson_internal_bind_TypeAdapters$EnumTypeAdapter__read$___twin___;
                }

                @Override // com.google.gson.TypeAdapter
                public final void write(JsonWriter out, JsonElement jsonElement) {
                    Intrinsics.checkNotNullParameter(out, "out");
                    if (jsonElement != null && !jsonElement.isJsonNull()) {
                        if (jsonElement.isJsonPrimitive() && jsonElement.getAsJsonPrimitive().isNumber()) {
                            long asLong = jsonElement.getAsLong();
                            if (asLong >= 2147483647L || asLong <= -2147483648L) {
                                out.value(jsonElement.getAsString());
                                return;
                            }
                        }
                        if (jsonElement.isJsonArray()) {
                            out.beginArray();
                            JsonArray asJsonArray = jsonElement.getAsJsonArray();
                            Intrinsics.checkNotNullExpressionValue(asJsonArray, "getAsJsonArray(...)");
                            Iterator<JsonElement> it = asJsonArray.iterator();
                            while (it.hasNext()) {
                                write(out, it.next());
                            }
                            out.endArray();
                            return;
                        }
                        if (jsonElement.isJsonObject()) {
                            out.beginObject();
                            Set<Map.Entry<String, JsonElement>> setEntrySet = jsonElement.getAsJsonObject().entrySet();
                            Intrinsics.checkNotNullExpressionValue(setEntrySet, "entrySet(...)");
                            Iterator<T> it2 = setEntrySet.iterator();
                            while (it2.hasNext()) {
                                Map.Entry entry = (Map.Entry) it2.next();
                                Intrinsics.checkNotNull(entry);
                                String str = (String) entry.getKey();
                                JsonElement jsonElement2 = (JsonElement) entry.getValue();
                                out.name(str);
                                write(out, jsonElement2);
                            }
                            out.endObject();
                            return;
                        }
                        TypeAdapters.JSON_ELEMENT.write(out, jsonElement);
                        return;
                    }
                    out.nullValue();
                }
            };
        }
    });

    public static final boolean LIZIZ(String str) {
        if (str != null && str.length() > 0) {
            return true;
        }
        return false;
    }

    public static final void LIZJ(final View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Function1<ViewGroup, Unit> function1 = new Function1<ViewGroup, Unit>() { // from class: com.bytedance.android.gamecp.common.utils.UtilsKt$removeParent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewGroup viewGroup) {
                ViewGroup it = viewGroup;
                Intrinsics.checkNotNullParameter(it, "it");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(it, view);
                return Unit.INSTANCE;
            }
        };
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            function1.invoke(parent);
        }
    }

    public static final JSONObject LIZ(JSONObject jSONObject) throws JSONException {
        JSONObject jSONObject2 = new JSONObject();
        try {
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.opt(next));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.UtilsKt", "cop", "java/lang/Exception", ProfileManager.VERSION);
        }
        return jSONObject2;
    }

    public static final Map<String, String> LJ(JSONObject jSONObject) {
        if (jSONObject == null) {
            return new LinkedHashMap();
        }
        Iterator<String> itKeys = jSONObject.keys();
        HashMap map = new HashMap();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            if (jSONObject.optJSONObject(next) != null) {
                try {
                    Map<String, String> mapLJ = LJ(jSONObject.optJSONObject(next));
                    Intrinsics.checkNotNull(mapLJ);
                    map.putAll(mapLJ);
                } catch (NullPointerException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.g.com.ut.UtilsKt", "tstrma", "java/lang/NullPointerException", ProfileManager.VERSION);
                    e.getMessage();
                }
            } else {
                map.put(next, jSONObject.optString(next));
            }
        }
        return map;
    }

    public static final Object LIZLLL(JsonElement jsonElement) {
        if (jsonElement instanceof JsonNull) {
            return null;
        }
        if (jsonElement instanceof JsonObject) {
            JsonObject jsonObject = (JsonObject) jsonElement;
            Intrinsics.checkNotNullParameter(jsonObject, "<this>");
            return new GsonMap(jsonObject);
        }
        if (jsonElement instanceof JsonArray) {
            JsonArray jsonArray = (JsonArray) jsonElement;
            Intrinsics.checkNotNullParameter(jsonArray, "<this>");
            return new GsonList(jsonArray);
        }
        if (jsonElement instanceof JsonPrimitive) {
            JsonPrimitive jsonPrimitive = (JsonPrimitive) jsonElement;
            if (jsonPrimitive.isNumber()) {
                return jsonPrimitive.getAsNumber();
            }
            if (jsonPrimitive.isString()) {
                return jsonPrimitive.getAsString();
            }
            if (jsonPrimitive.isBoolean()) {
                return Boolean.valueOf(jsonPrimitive.getAsBoolean());
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Unknown JsonPrimitive type: ");
            sb.append(jsonElement.getClass().getCanonicalName());
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Unknown JsonElement type: ");
        sb2.append(jsonElement.getClass().getCanonicalName());
        throw new IllegalStateException(StringBuilderCache.release(sb2));
    }
}
