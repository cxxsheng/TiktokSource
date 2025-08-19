package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBK;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$4 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$4(Object obj) {
        super(1, obj, C0PBI.class, "getMidiAverageScore", "getMidiAverageScore(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        Float fValueOf;
        float fFloatValue;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        C0PBK c0pbkLIZJ = c0pbi.LIZ.LIZJ();
        if (c0pbkLIZJ != null) {
            fValueOf = Float.valueOf(c0pbkLIZJ.LIZ());
        } else {
            fValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getMidiAverageScore, midiAverageScore: ");
        sb.append(fValueOf);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        if (fValueOf != null) {
            fFloatValue = fValueOf.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        jsonObject.addProperty("result", Float.valueOf(fFloatValue));
        return jsonObject;
    }
}
