package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import X.C0PAB;
import X.C304610Bq4;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$11 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$11(Object obj) {
        super(1, obj, ChorusJsbService.class, "closeCDNStreamPlay", "closeCDNStreamPlay(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public final JsonObject invoke(JsonObject p0) {
        boolean z;
        Intrinsics.checkNotNullParameter(p0, "p0");
        ChorusJsbService chorusJsbService = (ChorusJsbService) this.receiver;
        chorusJsbService.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("closeCDNStreamPlay, dataCenter is null: ");
        if (chorusJsbService.LIZ == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        C0PAB.LIZ(StringBuilderCache.release(sb));
        DataCenter dataCenter = chorusJsbService.LIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_interact_state_change", new C304610Bq4(3));
        }
        return new JsonObject();
    }
}
