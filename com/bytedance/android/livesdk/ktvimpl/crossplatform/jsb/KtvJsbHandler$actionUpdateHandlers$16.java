package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import X.C0PBJ;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$16 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$16(Object obj) {
        super(1, obj, C0PBI.class, "setKtvEffect", "setKtvEffect(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBJ c0pbjLIZIZ = ((C0PBI) this.receiver).LIZIZ();
        if (c0pbjLIZIZ != null) {
            c0pbjLIZIZ.LIZLLL();
        }
        return new JsonObject();
    }
}
