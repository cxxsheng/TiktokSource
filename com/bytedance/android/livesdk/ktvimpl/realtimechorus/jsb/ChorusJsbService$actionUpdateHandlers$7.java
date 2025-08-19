package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionUpdateHandlers$7 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionUpdateHandlers$7(Object obj) {
        super(1, obj, ChorusJsbService.class, "setAudioSelect", "setAudioSelect(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0090  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r8) {
        /*
            r7 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r2 = r7.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r2 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r2
            r2.getClass()
            com.google.gson.JsonObject r6 = new com.google.gson.JsonObject
            r6.<init>()
            java.lang.String r0 = "enable"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto L90
            boolean r0 = r0.getAsBoolean()
            r4 = 1
            if (r0 != r4) goto L90
        L20:
            java.lang.String r0 = "count"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto L8e
            int r0 = r0.getAsInt()
            java.lang.Integer r5 = java.lang.Integer.valueOf(r0)
        L30:
            java.lang.String r0 = "source"
            com.google.gson.JsonElement r0 = r8.get(r0)
            if (r0 == 0) goto L3e
            java.lang.String r3 = r0.getAsString()
            if (r3 != 0) goto L40
        L3e:
            java.lang.String r3 = "RTCHorus"
        L40:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "setAudioSelect, enable: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = ", selectCount: "
            r1.append(r0)
            r1.append(r5)
            java.lang.String r0 = ", source: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0PAB.LIZ(r0)
            if (r5 == 0) goto L8d
            X.0C8C r1 = r2.LIZIZ()
            if (r1 == 0) goto L8d
            java.lang.Class<X.0C8G> r0 = X.C0C8G.class
            X.0AdB r0 = r1.getScopeServiceOrNullInMultiLinkRoom(r0)
            X.0C8G r0 = (X.C0C8G) r0
            if (r0 == 0) goto L8d
            X.0CAd r0 = r0.mw()
            if (r0 == 0) goto L8d
            com.bytedance.android.live.livelink.api.multilink.media.ILinkMediaManager r2 = r0.LIZ()
            if (r2 == 0) goto L8d
            int r1 = r5.intValue()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.LLIILII(r4, r1, r0, r3)
        L8d:
            return r6
        L8e:
            r5 = 0
            goto L30
        L90:
            r4 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionUpdateHandlers$7.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
