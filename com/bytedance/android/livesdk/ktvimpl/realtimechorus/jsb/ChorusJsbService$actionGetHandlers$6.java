package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C0PAC;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$6 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$6(Object obj) {
        super(1, obj, ChorusJsbService.class, "getCurrentOtherVoiceVolume", "getCurrentOtherVoiceVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        int iLJI;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonObject jsonObject = new JsonObject();
        C0PAC c0pac = chorusJsbService.LJII;
        if (c0pac != null) {
            iLJI = c0pac.LJI();
        } else {
            iLJI = KtvSettingHelper.LIZLLL().LJI();
        }
        float fLJ = iLJI / KtvSettingHelper.LIZLLL().LJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getCurrentOtherVoiceVolume, volume: ");
        sb.append(iLJI);
        sb.append(", volumeRatio: ");
        sb.append(fLJ);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        jsonObject.addProperty("volume", Float.valueOf(fLJ));
        return jsonObject;
    }
}
