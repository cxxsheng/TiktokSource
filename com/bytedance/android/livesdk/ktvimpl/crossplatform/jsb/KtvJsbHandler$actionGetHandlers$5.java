package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import X.C0PBK;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$5 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$5(Object obj) {
        super(1, obj, C0PBI.class, "getMidiScoreInfo", "getMidiScoreInfo(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        C0PBK c0pbkLIZJ = c0pbi.LIZ.LIZJ();
        if (c0pbkLIZJ != null) {
            c0pbkLIZJ.LIZJ();
        }
        jsonObject.add("result", null);
        return jsonObject;
    }
}
