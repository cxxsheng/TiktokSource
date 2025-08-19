package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C0PAE;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$13 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$13(Object obj) {
        super(1, obj, ChorusJsbService.class, "showKtvTuningView", "showKtvTuningView(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        int asInt;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("source");
        if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
            asString = "";
        }
        JsonElement jsonElement2 = p0.get("role");
        boolean z = false;
        if (jsonElement2 != null) {
            asInt = jsonElement2.getAsInt();
        } else {
            asInt = 0;
        }
        JsonElement jsonElement3 = p0.get("is_cdn_singer");
        if (jsonElement3 != null && jsonElement3.getAsBoolean()) {
            z = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showKtvTuningView, source: ");
        sb.append(asString);
        sb.append(", role: ");
        sb.append(asInt);
        sb.append(", isCdn: ");
        sb.append(z);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        C0PAE c0pae = chorusJsbService.LJIIIIZZ;
        if (c0pae != null) {
            c0pae.LIZJ(chorusJsbService.LIZIZ.get(), asInt, z, asString);
        }
        return new JsonObject();
    }
}
