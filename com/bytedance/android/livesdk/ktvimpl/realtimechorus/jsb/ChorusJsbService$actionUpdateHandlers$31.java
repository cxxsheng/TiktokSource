package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$31 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$31(Object obj) {
        super(1, obj, ChorusJsbService.class, "updateMixedChorusRole", "updateMixedChorusRole(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023 A[PHI: r3
      0x0023: PHI (r3v1 int) = (r3v0 int), (r3v3 int), (r3v3 int) binds: [B:31:0x0054, B:8:0x001b, B:10:0x0021] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002c  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r6) {
        /*
            r5 = this;
            java.lang.Object r4 = r5.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r4 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r4
            r4.getClass()
            if (r6 == 0) goto L53
            java.lang.String r0 = "role"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L53
            int r3 = r0.getAsInt()
        L15:
            java.lang.String r0 = "uid"
            com.google.gson.JsonElement r0 = r6.get(r0)
            if (r0 == 0) goto L23
            java.lang.String r2 = r0.getAsString()
            if (r2 != 0) goto L25
        L23:
            java.lang.String r2 = ""
        L25:
            int r1 = r2.length()
            r0 = 1
            if (r1 == 0) goto L41
            if (r3 == 0) goto L50
            if (r3 == r0) goto L4d
            r0 = 2
            if (r3 == r0) goto L4a
            r0 = 3
            if (r3 == r0) goto L47
            com.bytedance.android.livelinksdk.model.Config$ChorusCharacter r1 = com.bytedance.android.livelinksdk.model.Config.ChorusCharacter.NO_USE
        L38:
            com.bytedance.android.livelinksdk.Client r0 = r4.LIZ()
            if (r0 == 0) goto L41
            r0.LLLIILIL(r1, r2)
        L41:
            com.google.gson.JsonObject r0 = new com.google.gson.JsonObject
            r0.<init>()
            return r0
        L47:
            com.bytedance.android.livelinksdk.model.Config$ChorusCharacter r1 = com.bytedance.android.livelinksdk.model.Config.ChorusCharacter.LISTEN_CHORUS
            goto L38
        L4a:
            com.bytedance.android.livelinksdk.model.Config$ChorusCharacter r1 = com.bytedance.android.livelinksdk.model.Config.ChorusCharacter.OTHER_SINGER
            goto L38
        L4d:
            com.bytedance.android.livelinksdk.model.Config$ChorusCharacter r1 = com.bytedance.android.livelinksdk.model.Config.ChorusCharacter.MAIN_SINGER
            goto L38
        L50:
            com.bytedance.android.livelinksdk.model.Config$ChorusCharacter r1 = com.bytedance.android.livelinksdk.model.Config.ChorusCharacter.NO_USE
            goto L38
        L53:
            r3 = 0
            if (r6 == 0) goto L23
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionUpdateHandlers$31.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
