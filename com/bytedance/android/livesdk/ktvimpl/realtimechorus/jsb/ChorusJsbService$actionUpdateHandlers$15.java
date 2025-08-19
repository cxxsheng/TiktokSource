package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0CBI;
import X.C0PAB;
import X.C0PAN;
import X.C936650aNA;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.livelinksdk.Client;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$15 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$15(Object obj) {
        super(1, obj, ChorusJsbService.class, "setRuntimeParameters", "setRuntimeParameters(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        String asString;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Client client;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("jsonStr");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRuntimeParameters, jsonStr: ");
        sb.append(asString);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.setRuntimeParameters(asString);
        }
        JSONObject jSONObject = new JSONObject();
        if (asString != null && asString.length() != 0) {
            jSONObject.put(MiPushMessage.KEY_CONTENT, asString);
        }
        C936650aNA.LIZIZ(C0PAN.LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "setRuntimeParameters", 0, null, jSONObject, 88);
        return new JsonObject();
    }
}
