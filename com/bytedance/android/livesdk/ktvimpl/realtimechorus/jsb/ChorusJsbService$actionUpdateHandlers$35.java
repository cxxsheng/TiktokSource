package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C662830PsU;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$35 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$35(Object obj) {
        super(1, obj, ChorusJsbService.class, "switchCDNStream", "switchCDNStream(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject jsonObject) {
        String asString;
        JsonElement jsonElement;
        this.receiver.getClass();
        JsonObject jsonObject2 = new JsonObject();
        if (jsonObject == null || (jsonElement = jsonObject.get("stream_url")) == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
        if (currentClient != null) {
            currentClient.switchStreamData(asString);
        }
        return jsonObject2;
    }
}
