package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$8 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$8(Object obj) {
        super(1, obj, C0PBI.class, "setMixerEnable", "setMixerEnable(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("enable");
        if (jsonElement != null) {
            boolean asBoolean = jsonElement.getAsBoolean();
            IAudioFilterManager iAudioFilterManagerLIZ = c0pbi.LIZ();
            if (iAudioFilterManagerLIZ != null) {
                iAudioFilterManagerLIZ.setMixerEnable(asBoolean);
            }
        }
        return jsonObject;
    }
}
