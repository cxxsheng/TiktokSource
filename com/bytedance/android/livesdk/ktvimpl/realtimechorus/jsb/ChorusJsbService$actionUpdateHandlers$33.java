package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAE;
import com.bytedance.android.livesdk.message.model.RTChorusOperateType;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$33 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$33(Object obj) {
        super(1, obj, ChorusJsbService.class, "handleJoinChorusPermission", "handleJoinChorusPermission(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        int asInt;
        int asInt2;
        String asString;
        C0PAE c0pae;
        String asString2;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("status_code");
        if (jsonElement != null) {
            asInt = jsonElement.getAsInt();
        } else {
            asInt = 4004521;
        }
        JsonElement jsonElement2 = p0.get("type");
        if (jsonElement2 != null) {
            asInt2 = jsonElement2.getAsInt();
        } else {
            asInt2 = 2;
        }
        JsonElement jsonElement3 = p0.get("music_id");
        String str = "";
        if (jsonElement3 == null || (asString = jsonElement3.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement4 = p0.get("order_user_id");
        if (jsonElement4 != null && (asString2 = jsonElement4.getAsString()) != null) {
            str = asString2;
        }
        RTChorusOperateType rTChorusOperateType = RTChorusOperateType.JOIN_CHORUS;
        if (asInt2 != rTChorusOperateType.getValue()) {
            rTChorusOperateType = RTChorusOperateType.ORDER_SONG;
        }
        if (asString.length() > 0 && str.length() > 0 && (c0pae = chorusJsbService.LJIIIIZZ) != null) {
            c0pae.LIZIZ(asString, str, rTChorusOperateType, asInt);
        }
        return new JsonObject();
    }
}
