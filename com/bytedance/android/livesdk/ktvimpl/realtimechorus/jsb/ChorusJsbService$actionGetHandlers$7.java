package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0C07;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$7 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$7(Object obj) {
        super(1, obj, ChorusJsbService.class, "getCellularEnhancementSwitchStatus", "getCellularEnhancementSwitchStatus(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        Boolean boolLIZ = C0C07.LJJJJIZL.LIZ();
        Long lLIZ = C0C07.LJJJJJ.LIZ();
        Long lLIZ2 = C0C07.LJJJJJL.LIZ();
        JsonObject jsonObject = new JsonObject();
        jsonObject.addProperty("switch_on", boolLIZ);
        jsonObject.addProperty("tips_count", lLIZ);
        jsonObject.addProperty("tips_last_time", lLIZ2);
        return jsonObject;
    }
}
