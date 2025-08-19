package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$29 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$29(Object obj) {
        super(1, obj, ChorusJsbService.class, "stopExtraStreamMixTask", "stopExtraStreamMixTask(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x0017  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r5) {
        /*
            r4 = this;
            java.lang.Object r1 = r4.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r1 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r1
            if (r5 == 0) goto L17
            r1.getClass()
            java.lang.String r0 = "task_id"
            com.google.gson.JsonElement r0 = r5.get(r0)
            if (r0 == 0) goto L17
            java.lang.String r3 = r0.getAsString()
            if (r3 != 0) goto L19
        L17:
            java.lang.String r3 = ""
        L19:
            X.0PA8 r2 = r1.LIZLLL
            if (r2 == 0) goto L3f
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "stopExtraStreamMixTask taskId "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "VideoChorusStreamMixService"
            X.C644930PBg.LIZIZ(r0, r1)
            java.lang.String r0 = "0"
            r2.LIZJ = r0
            com.bytedance.android.livelinksdk.Client r0 = r2.LIZ()
            if (r0 == 0) goto L3f
            r0.LLLIL(r3)
        L3f:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionUpdateHandlers$29.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
