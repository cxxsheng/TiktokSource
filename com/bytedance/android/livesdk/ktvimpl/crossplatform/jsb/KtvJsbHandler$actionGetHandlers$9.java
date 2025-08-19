package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$9 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$9(Object obj) {
        super(1, obj, C0PBI.class, "getHeadSetState", "getHeadSetState(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        boolean zLJFF = c0pbi.LIZ.LJ().LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getHeadSetState, headSetState: ");
        sb.append(zLJFF);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        jsonObject.addProperty("state", Boolean.valueOf(zLJFF));
        return jsonObject;
    }
}
