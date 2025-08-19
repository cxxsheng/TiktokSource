package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$1 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$1(Object obj) {
        super(1, obj, ChorusJsbService.class, "setViceSingerRefTimeMode", "setViceSingerRefTimeMode(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        this.receiver.getClass();
        return new JsonObject();
    }
}
