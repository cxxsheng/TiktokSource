package com.bytedance.android.gamecp.common.network.networklib.gson;

import X.AbstractC19782412Lj;
import X.C19781712Lc;
import X.C19781812Ld;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.android.gamecp.host_api.model.network.Extra;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class EmptyResponseInstanceCreator implements JsonDeserializer<AbstractC19782412Lj> {
    public final Gson LIZ;

    public EmptyResponseInstanceCreator(Gson gson) {
        Intrinsics.checkNotNullParameter(gson, "gson");
        this.LIZ = gson;
    }

    @Override // com.google.gson.JsonDeserializer
    public final AbstractC19782412Lj deserialize(JsonElement json, Type typeOfT, JsonDeserializationContext context) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(typeOfT, "typeOfT");
        Intrinsics.checkNotNullParameter(context, "context");
        if (json.isJsonObject()) {
            JsonObject asJsonObject = json.getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("status_code");
            if (jsonElement != null) {
                int asInt = jsonElement.getAsInt();
                if (asInt == 0) {
                    Object objFromJson = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), (Class<Object>) Extra.class);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    return new C19781812Ld((Extra) objFromJson);
                }
                Object objFromJson2 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get("data"), (Class<Object>) RequestError.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson2, "fromJson(...)");
                Object objFromJson3 = GsonProtectorUtils.fromJson(this.LIZ, asJsonObject.get(MiPushMessage.KEY_EXTRA), (Class<Object>) Extra.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson3, "fromJson(...)");
                return new C19781712Lc(asInt, (RequestError) objFromJson2, (Extra) objFromJson3);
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
}
