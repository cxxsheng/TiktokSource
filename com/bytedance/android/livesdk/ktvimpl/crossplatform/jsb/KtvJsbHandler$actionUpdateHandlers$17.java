package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$17 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$17(Object obj) {
        super(1, obj, C0PBI.class, "downloadTuningEffect", "downloadTuningEffect(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject jsonObject) {
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject2 = new JsonObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("downloadTuningEffect, extraData: ");
        sb.append(jsonObject);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
        if (c0pbjLIZIZ != null) {
            c0pbjLIZIZ.LJII(jsonObject);
        }
        return jsonObject2;
    }
}
