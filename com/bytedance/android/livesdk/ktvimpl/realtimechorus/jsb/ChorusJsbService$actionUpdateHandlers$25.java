package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PA9;
import X.C644930PBg;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$25 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$25(Object obj) {
        super(1, obj, ChorusJsbService.class, "setDefaultMixStreamVolume", "setDefaultMixStreamVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        int asInt;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        JsonElement jsonElement = p0.get("volume");
        if (jsonElement != null) {
            asInt = jsonElement.getAsInt();
        } else {
            asInt = 100;
        }
        C0PA9 c0pa9 = chorusJsbService.LJ;
        if (c0pa9 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("setDefaultMixStreamVolume: ");
            sb.append(asInt);
            C644930PBg.LIZIZ("VideoChorusMixStreamVolumeService", StringBuilderCache.release(sb));
            c0pa9.LIZ = asInt;
        }
        return new JsonObject();
    }
}
