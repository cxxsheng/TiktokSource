package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$40 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$40(Object obj) {
        super(1, obj, ChorusJsbService.class, "enableChorusSpatialAudio", "enableChorusSpatialAudio(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002b  */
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
            if (r4 == 0) goto L2b
            r2.getClass()
            java.lang.String r0 = "enable"
            com.google.gson.JsonElement r0 = r4.get(r0)
            if (r0 == 0) goto L2b
            boolean r1 = r0.getAsBoolean()
            r0 = 1
            if (r1 != r0) goto L2b
            com.bytedance.android.livelinksdk.Client r2 = r2.LIZ()
            if (r2 == 0) goto L25
            com.bytedance.android.livelinksdk.Client$ChorusSpatialAudioLayout r1 = com.bytedance.android.livelinksdk.Client.ChorusSpatialAudioLayout.RING_LAYOUT
            r0 = 15
            r2.LLJIJIL(r1, r0)
        L25:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            return r0
        L2b:
            com.bytedance.android.livelinksdk.Client r0 = r2.LIZ()
            if (r0 == 0) goto L25
            r0.LLIILZL()
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionUpdateHandlers$40.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
