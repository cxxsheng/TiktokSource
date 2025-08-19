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
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$16 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$16(Object obj) {
        super(1, obj, ChorusJsbService.class, "initRTCAndLiveClient", "initRTCAndLiveClient(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        String asString;
        String asString2;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        String asString3;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("rtc_ext_info");
        String str = "";
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement2 = p0.get("live_core_ext_info");
        if (jsonElement2 == null || (asString2 = jsonElement2.getAsString()) == null) {
            asString2 = "";
        }
        JsonElement jsonElement3 = p0.get("source");
        if (jsonElement3 != null && (asString3 = jsonElement3.getAsString()) != null) {
            str = asString3;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initRTCAndLiveClient, rtcInfo: ");
        sb.append(asString);
        sb.append(", liveCoreInfo: ");
        sb.append(asString2);
        sb.append(", source: ");
        sb.append(str);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIIZILJ(asString2, asString, str);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("live_core_ext_info", asString2);
        jSONObject.put("rtc_ext_info", asString);
        jSONObject.put("source", str);
        C936650aNA.LIZIZ(C0PAN.LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "initRTCAndLiveClient", 0, null, jSONObject, 88);
        return new JsonObject();
    }
}
