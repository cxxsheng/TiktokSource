package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C0PAG;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$23 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$23(Object obj) {
        super(1, obj, ChorusJsbService.class, "updateJoinStatus", "updateJoinStatus(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        boolean asBoolean;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        int asInt = 0;
        C0PAG c0pag = new C0PAG(0);
        JsonElement jsonElement = p0.get("chorus_id");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "0";
        }
        c0pag.LIZ = asString;
        JsonElement jsonElement2 = p0.get("joined");
        if (jsonElement2 != null) {
            asBoolean = jsonElement2.getAsBoolean();
        } else {
            asBoolean = false;
        }
        c0pag.LIZJ = asBoolean;
        JsonElement jsonElement3 = p0.get("user_type");
        if (jsonElement3 != null) {
            asInt = jsonElement3.getAsInt();
        }
        c0pag.LIZIZ = asInt;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateJoinStatus, chorusId : ");
        sb.append(c0pag.LIZ);
        sb.append(" joined ");
        sb.append(c0pag.LIZJ);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        DataCenter dataCenter = chorusJsbService.LIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_join_chorus_state", c0pag);
        }
        return new JsonObject();
    }
}
