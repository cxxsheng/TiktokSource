package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$2 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$2(Object obj) {
        super(1, obj, C0PBI.class, "isMusicAvailable", "isMusicAvailable(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        String asString;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("type");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        Pair<Boolean, Boolean> pairLJIILLIIL = c0pbi.LIZ.LJIILLIIL(asString);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isMusicAvailable, type: ");
        sb.append(asString);
        sb.append(", musicAvailable: ");
        sb.append(pairLJIILLIIL);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        jsonObject.addProperty("result", pairLJIILLIIL.getFirst());
        jsonObject.addProperty("is_downloading", pairLJIILLIIL.getSecond());
        return jsonObject;
    }
}
