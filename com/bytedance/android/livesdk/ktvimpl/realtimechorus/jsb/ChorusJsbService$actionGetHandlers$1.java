package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAC;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$1 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$1(Object obj) {
        super(1, obj, ChorusJsbService.class, "getVoiceLoudness", "getVoiceLoudness(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        C0PAC c0pac = chorusJsbService.LJII;
        if (c0pac != null) {
            fValueOf = Float.valueOf(c0pac.LIZJ());
        } else {
            fValueOf = null;
        }
        jsonObject.addProperty("result", fValueOf);
        return jsonObject;
    }
}
