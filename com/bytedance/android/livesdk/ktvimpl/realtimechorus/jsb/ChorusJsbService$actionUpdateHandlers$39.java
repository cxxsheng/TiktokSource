package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.bytedance.android.livelinksdk.Client;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$39 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$39(Object obj) {
        super(1, obj, ChorusJsbService.class, "enableLocalAudio", "enableLocalAudio(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        boolean asBoolean;
        String asString;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("enable");
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        JsonElement jsonElement2 = p0.get("source");
        if (jsonElement2 == null || (asString = jsonElement2.getAsString()) == null) {
            asString = "";
        }
        Client clientLIZ = chorusJsbService.LIZ();
        if (clientLIZ != null) {
            clientLIZ.LLIIZ(asString, asBoolean);
        }
        return new JsonObject();
    }
}
