package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import X.C662830PsU;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$10 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$10(Object obj) {
        super(1, obj, C0PBI.class, "getPlayerVolume", "getPlayerVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        float fCurPlayerVolume;
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        JsonObject jsonObject = new JsonObject();
        ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
        if (currentClient != null) {
            fCurPlayerVolume = currentClient.curPlayerVolume();
        } else {
            fCurPlayerVolume = 0.0f;
        }
        jsonObject.addProperty("result", Float.valueOf(fCurPlayerVolume));
        return jsonObject;
    }
}
