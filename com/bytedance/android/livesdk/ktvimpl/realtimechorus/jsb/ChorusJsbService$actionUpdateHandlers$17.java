package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C8C;
import X.C0C8G;
import X.C0PAB;
import X.C0PAN;
import X.C936650aNA;
import X.InterfaceC313400CAd;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$17 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$17(Object obj) {
        super(1, obj, ChorusJsbService.class, "startRtcEngine", "startRtcEngine(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        boolean asBoolean;
        String asString;
        C0C8G c0c8g;
        InterfaceC313400CAd interfaceC313400CAdMw;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("is_auto_publish");
        boolean asBoolean2 = true;
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = true;
        }
        JsonElement jsonElement2 = p0.get("is_user_visible");
        if (jsonElement2 != null) {
            asBoolean2 = jsonElement2.getAsBoolean();
        }
        JsonElement jsonElement3 = p0.get("source");
        if (jsonElement3 == null || (asString = jsonElement3.getAsString()) == null) {
            asString = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startRtcEngine, isAutoPublish: ");
        sb.append(asBoolean);
        sb.append(", isUserVisible: ");
        sb.append(asBoolean2);
        sb.append(", source: ");
        sb.append(asString);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0C8C c0c8cLIZIZ = chorusJsbService.LIZIZ();
        if (c0c8cLIZIZ != null && (c0c8g = (C0C8G) c0c8cLIZIZ.getScopeServiceOrNullInMultiLinkRoom(C0C8G.class)) != null && (interfaceC313400CAdMw = c0c8g.mw()) != null) {
            interfaceC313400CAdMw.LJIIIZ(asString, asBoolean2, true, true, asBoolean);
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_auto_publish", asBoolean);
        jSONObject.put("is_user_visible", asBoolean2);
        jSONObject.put("source", asString);
        C936650aNA.LIZIZ(C0PAN.LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "startRtcEngine", 0, null, jSONObject, 88);
        DataCenter dataCenter = chorusJsbService.LIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_start_rtc_engine", Boolean.TRUE);
        }
        return new JsonObject();
    }
}
