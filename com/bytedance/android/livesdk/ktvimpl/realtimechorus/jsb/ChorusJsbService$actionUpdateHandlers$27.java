package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PA9;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$27 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$27(Object obj) {
        super(1, obj, ChorusJsbService.class, "removeUserMixStreamVolume", "removeUserMixStreamVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("interactId");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        C0PA9 c0pa9 = chorusJsbService.LJ;
        if (c0pa9 != null && c0pa9.LIZIZ.containsKey(asString)) {
            c0pa9.LIZIZ.remove(asString);
        }
        return new JsonObject();
    }
}
