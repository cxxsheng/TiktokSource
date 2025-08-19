package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C07;
import X.C289910BHu;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$32 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$32(Object obj) {
        super(1, obj, ChorusJsbService.class, "setCellularEnhancement", "setCellularEnhancement(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        boolean asBoolean;
        boolean asBoolean2;
        boolean asBoolean3;
        boolean asBoolean4;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("enhance_signaling");
        boolean asBoolean5 = false;
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        JsonElement jsonElement2 = p0.get("enhance_audio");
        if (jsonElement2 != null) {
            asBoolean2 = jsonElement2.getAsBoolean();
        } else {
            asBoolean2 = false;
        }
        JsonElement jsonElement3 = p0.get("enhance_video");
        if (jsonElement3 != null) {
            asBoolean3 = jsonElement3.getAsBoolean();
        } else {
            asBoolean3 = false;
        }
        JsonElement jsonElement4 = p0.get("enhance_screen_audio");
        if (jsonElement4 != null) {
            asBoolean4 = jsonElement4.getAsBoolean();
        } else {
            asBoolean4 = false;
        }
        JsonElement jsonElement5 = p0.get("enhance_screen_video");
        if (jsonElement5 != null) {
            asBoolean5 = jsonElement5.getAsBoolean();
        }
        PluginProperty<Boolean> pluginProperty = C0C07.LJJJJIZL;
        Boolean boolValueOf = Boolean.valueOf(asBoolean);
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, boolValueOf);
        Client clientLIZ = chorusJsbService.LIZ();
        if (clientLIZ != null) {
            clientLIZ.LLJLILLLLZIIL(asBoolean, asBoolean2, asBoolean3, asBoolean4, asBoolean5);
        }
        return jsonObject;
    }
}
