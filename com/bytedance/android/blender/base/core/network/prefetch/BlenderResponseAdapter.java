package com.bytedance.android.blender.base.core.network.prefetch;

import X.C337620D5h;
import com.bytedance.android.blender.base.core.util.JSONObjectAdapter;
import com.bytedance.android.ec.model.BlenderResponse;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class BlenderResponseAdapter implements JsonDeserializer<BlenderResponse>, JsonSerializer<BlenderResponse> {
    public final Gson LIZ;

    public BlenderResponseAdapter() {
        GsonBuilder gsonBuilderNewBuilder = GsonUtil.getGson().newBuilder();
        gsonBuilderNewBuilder.registerTypeAdapter(JSONObject.class, new JSONObjectAdapter());
        Gson gsonCreate = gsonBuilderNewBuilder.create();
        Intrinsics.checkNotNullExpressionValue(gsonCreate, "create(...)");
        this.LIZ = gsonCreate;
    }

    @Override // com.google.gson.JsonDeserializer
    public final BlenderResponse deserialize(JsonElement jsonElement, Type type, JsonDeserializationContext jsonDeserializationContext) {
        try {
            BlenderResponse blenderResponse = (BlenderResponse) this.LIZ.fromJson(jsonElement, BlenderResponse.class);
            blenderResponse.setRawJson(C337620D5h.LJIJ(jsonElement));
            return blenderResponse;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bl.ba.co.n.pre3.ble13", "des2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.google.gson.JsonSerializer
    public final JsonElement serialize(BlenderResponse blenderResponse, Type type, JsonSerializationContext jsonSerializationContext) {
        JsonObject asJsonObject = GsonProtectorUtils.toJsonTree(GsonUtil.getGson(), blenderResponse).getAsJsonObject();
        Intrinsics.checkNotNullExpressionValue(asJsonObject, "getAsJsonObject(...)");
        return asJsonObject;
    }
}
