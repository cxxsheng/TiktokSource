package com.bytedance.android.live.network.gson;

import X.C12M0;
import X.C12M1;
import X.C12M5;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class SimpleResponseInstanceCreator implements JsonDeserializer<C12M5<?>> {
    public final Gson LIZ;

    public SimpleResponseInstanceCreator(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = gson;
    }

    @Override // com.google.gson.JsonDeserializer
    public final C12M5<?> deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (typeOfT instanceof ParameterizedType) {
            if (json.isJsonObject()) {
                JsonObject asJsonObject = json.getAsJsonObject();
                JsonElement jsonElement = asJsonObject.get("status_code");
                if (jsonElement != null) {
                    int asInt = jsonElement.getAsInt();
                    if (asInt == 0) {
                        Object objFromJson = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), ((ParameterizedType) typeOfT).getActualTypeArguments()[0]);
                        Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                        Object objFromJson2 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), (Class<Object>) Extra.class);
                        Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                        return new C12M1(objFromJson, (Extra) objFromJson2);
                    }
                    Object objFromJson3 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), (Class<Object>) RequestError.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                    Object objFromJson4 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), (Class<Object>) Extra.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson4, "fromJson(...)");
                    return new C12M0(asInt, (RequestError) objFromJson3, (Extra) objFromJson4);
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("status_code not found in response: ");
                sb.append(json);
                String strRelease = StringBuilderCache.release(sb);
                strRelease.toString();
                throw new IllegalArgumentException(strRelease);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("wrong type of json element for ");
            sb2.append(typeOfT);
            sb2.append(", current: ");
            sb2.append(json);
            String strRelease2 = StringBuilderCache.release(sb2);
            strRelease2.toString();
            throw new IllegalStateException(strRelease2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("typeOfT must be ParameterizedType, current is: ");
        sb3.append(typeOfT);
        String strRelease3 = StringBuilderCache.release(sb3);
        strRelease3.toString();
        throw new IllegalStateException(strRelease3);
    }
}
