package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PAM;
import X.C0PBI;
import X.C0PBJ;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionUpdateHandlers$6 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionUpdateHandlers$6(Object obj) {
        super(1, obj, C0PBI.class, "setOriginEnable", "setOriginEnable(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        boolean asBoolean;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0PBI c0pbi = (C0PBI) this.receiver;
        c0pbi.getClass();
        JsonObject jsonObject = new JsonObject();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setOriginEnable, extraData: ");
        sb.append(p0);
        C0PAM.LIZ("KtvJsbHandler", StringBuilderCache.release(sb));
        JsonElement jsonElement = p0.get("enable");
        if (jsonElement != null) {
            asBoolean = jsonElement.getAsBoolean();
        } else {
            asBoolean = false;
        }
        C0PBJ c0pbjLIZIZ = c0pbi.LIZIZ();
        if (c0pbjLIZIZ != null) {
            c0pbjLIZIZ.LJI(asBoolean, true);
        }
        return jsonObject;
    }
}
