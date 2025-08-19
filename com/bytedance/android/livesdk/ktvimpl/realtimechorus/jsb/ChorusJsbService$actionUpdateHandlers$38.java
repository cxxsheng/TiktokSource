package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$38 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$38(Object obj) {
        super(1, obj, ChorusJsbService.class, "setAudioEffectType", "setAudioEffectType(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r4) {
        /*
            r3 = this;
            java.lang.Object r2 = r3.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r2 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r2
            if (r4 == 0) goto L17
            r2.getClass()
            java.lang.String r0 = "effect_type_str"
            com.google.gson.JsonElement r0 = r4.get(r0)
            if (r0 == 0) goto L17
            java.lang.String r1 = r0.getAsString()
            if (r1 != 0) goto L19
        L17:
            java.lang.String r1 = "none"
        L19:
            com.bytedance.android.livelinksdk.Client r0 = r2.LIZ()
            if (r0 == 0) goto L22
            r0.LLJJIJI(r1)
        L22:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionUpdateHandlers$38.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
