package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C0PAC;
import X.C0PAN;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$4 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$4(Object obj) {
        super(1, obj, ChorusJsbService.class, "setRemoteUserPlaybackVolume", "setRemoteUserPlaybackVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) throws JSONException {
        String asString;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        Float fValueOf = null;
        JsonElement jsonElement = p0.get("interactId");
        if (jsonElement != null) {
            asString = jsonElement.getAsString();
        } else {
            asString = null;
        }
        JsonElement jsonElement2 = p0.get("volume");
        if (jsonElement2 != null) {
            fValueOf = Float.valueOf(jsonElement2.getAsFloat());
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setRemoteUserPlaybackVolume, interactId: ");
        sb.append(asString);
        sb.append(", volume: ");
        sb.append(fValueOf);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        if (asString != null && asString.length() != 0 && fValueOf != null) {
            float fFloatValue = fValueOf.floatValue() * KtvSettingHelper.LIZLLL().LJ();
            C0PAC c0pac = chorusJsbService.LJII;
            if (c0pac != null) {
                c0pac.setRemoteAudioPlaybackVolume(asString, (int) fFloatValue);
            }
            C0PAN.LIZJ(fFloatValue, fValueOf.floatValue(), asString, "jsb");
        }
        return jsonObject;
    }
}
