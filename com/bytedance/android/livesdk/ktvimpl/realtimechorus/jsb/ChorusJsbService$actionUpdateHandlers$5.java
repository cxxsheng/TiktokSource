package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0PAB;
import X.C0PAN;
import X.C936650aNA;
import X.InterfaceC313400CAd;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$5 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$5(Object obj) {
        super(1, obj, ChorusJsbService.class, "initLiveClient", "initLiveClient(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        String asString;
        String asString2;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("live_core_ext_info");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = p0.get("source");
        if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
            asString2 = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initLiveClient, extInfo: ");
        sb.append(asString);
        sb.append(", source: ");
        sb.append(asString2);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        if (asString != null) {
            C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
            if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
                interfaceC313400CAdMw.LJJZ(asString, asString2);
            }
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("live_core_ext_info", asString);
            jSONObject.put("source", asString2);
            C936650aNA.LIZIZ(C0PAN.LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "initLiveClient", 0, null, jSONObject, 88);
        }
        return jsonObject;
    }
}
