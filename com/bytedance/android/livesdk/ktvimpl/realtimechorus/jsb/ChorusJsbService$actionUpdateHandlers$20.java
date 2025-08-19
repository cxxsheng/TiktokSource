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
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$20 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$20(Object obj) {
        super(1, obj, ChorusJsbService.class, "muteLocalAudio", "muteLocalAudio(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        String asString;
        boolean asBoolean;
        C0C8G c0c8g;
        C0CBI c0cbiLJLJLJ;
        Client client;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get(MiPushCommandMessage.KEY_REASON);
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement2 = p0.get("mute");
        if (jsonElement2 != null) {
            asBoolean = jsonElement2.getAsBoolean();
        } else {
            asBoolean = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("muteLocalAudio mute: ");
        sb.append(asBoolean);
        sb.append(", source: ");
        sb.append(asString);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (c0cbiLJLJLJ = c0c8g.LJLJLJ()) != null && (client = c0cbiLJLJLJ.getClient()) != null) {
            client.LJLJLJ(asBoolean, asString);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("mute", asBoolean);
        jSONObject.put("source", asString);
        C936650aNA.LIZIZ(C0PAN.LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "publishStreamAudio", 0, null, jSONObject, 88);
        return new JsonObject();
    }
}
