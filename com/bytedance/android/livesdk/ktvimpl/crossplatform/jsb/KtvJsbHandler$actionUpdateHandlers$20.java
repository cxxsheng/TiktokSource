package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C662830PsU;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$20 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$20(Object obj) {
        super(1, obj, C0PBI.class, "setPlayerVolume", "setPlayerVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        JsonObject jsonObject = new JsonObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setPlayerVolume, extraData: ");
        sb.append(p0);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        JsonElement jsonElement = p0.get("volume");
        if (jsonElement != null) {
            float asFloat = jsonElement.getAsFloat();
            ILivePlayerClient currentClient = C662830PsU.a.getCurrentClient();
            if (currentClient != null) {
                currentClient.setPlayerVolume(asFloat);
            }
        }
        return jsonObject;
    }
}
