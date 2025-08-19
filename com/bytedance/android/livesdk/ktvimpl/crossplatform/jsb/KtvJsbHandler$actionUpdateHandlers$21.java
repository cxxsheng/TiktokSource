package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBH;
import X.C0PBI;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$21 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$21(Object obj) {
        super(1, obj, C0PBI.class, "setBgmPlayerVolume", "setBgmPlayerVolume(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        float asFloat;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        JsonElement jsonElement = p0.get("volume");
        if (jsonElement != null) {
            asFloat = jsonElement.getAsFloat();
        } else {
            asFloat = 0.0f;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setBgmPlayerVolume, volume: ");
        sb.append(asFloat);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        C0PBH c0pbhLIZIZ = c0pbi.LIZ.LIZIZ();
        if (c0pbhLIZIZ != null) {
            c0pbhLIZIZ.LIZ(asFloat);
        }
        return jsonObject;
    }
}
