package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C662830PsU;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$36 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$36(Object obj) {
        super(1, obj, ChorusJsbService.class, "updateCdnStreamVolume", "updateCdnStreamVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject jsonObject) {
        float asFloat;
        JsonElement jsonElement;
        this.receiver.getClass();
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject != null && (jsonElement = jsonObject.get("volume")) != null) {
            asFloat = jsonElement.getAsFloat();
        } else {
            asFloat = 0.0f;
        }
        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
        if (currentClient != null) {
            currentClient.setPlayerVolume(asFloat);
        }
        return jsonObject2;
    }
}
