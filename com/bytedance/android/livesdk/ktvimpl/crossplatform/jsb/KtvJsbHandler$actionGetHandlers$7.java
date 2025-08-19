package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import com.google.gson.JsonObject;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$7 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$7(Object obj) {
        super(1, obj, C0PBI.class, "getPitchShift", "getPitchShift(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        double pitchShift;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        IAudioFilterManager iAudioFilterManagerLIZ = c0pbi.LIZ();
        if (iAudioFilterManagerLIZ != null) {
            pitchShift = iAudioFilterManagerLIZ.getPitchShift();
        } else {
            pitchShift = 0.0d;
        }
        jsonObject.addProperty("result", Double.valueOf(pitchShift));
        return jsonObject;
    }
}
