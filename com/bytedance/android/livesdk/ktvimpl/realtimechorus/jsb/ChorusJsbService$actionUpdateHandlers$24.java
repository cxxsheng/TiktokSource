package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C0PAC;
import X.C0PAN;
import X.C936650aNA;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$24 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$24(Object obj) {
        super(1, obj, ChorusJsbService.class, "setVoiceVolume", "setVoiceVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        Float fValueOf;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("volume");
        if (jsonElement != null) {
            fValueOf = Float.valueOf(jsonElement.getAsFloat());
        } else {
            fValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVoiceVolume, volume: ");
        sb.append(fValueOf);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        if (fValueOf != null) {
            float fFloatValue = fValueOf.floatValue() * KtvSettingHelper.LIZLLL().LJFF();
            C0PAC c0pac = chorusJsbService.LJII;
            if (c0pac != null) {
                c0pac.LIZIZ(fFloatValue);
            }
            float fFloatValue2 = fValueOf.floatValue();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("volume", Float.valueOf(fFloatValue));
            jSONObject.put("ratio", Float.valueOf(fFloatValue2));
            C936650aNA.LIZIZ(C0PAN.LIZIZ(), MultiTraceData$TraceEvent.JoinChorus, "setVoiceVolume", 0, null, jSONObject, 88);
        }
        return jsonObject;
    }
}
