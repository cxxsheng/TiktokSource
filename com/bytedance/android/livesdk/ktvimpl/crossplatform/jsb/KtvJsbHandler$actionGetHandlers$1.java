package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$1 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$1(Object obj) {
        super(1, obj, C0PBI.class, "isOriginState", "isOriginState(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
        if (c0pbjLIZIZ != null) {
            boolValueOf = Boolean.valueOf(c0pbjLIZIZ.LIZIZ());
        } else {
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isOriginState, originState: ");
        sb.append(boolValueOf);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        jsonObject.addProperty("result", Boolean.valueOf(Intrinsics.areEqual(boolValueOf, Boolean.TRUE)));
        return jsonObject;
    }
}
