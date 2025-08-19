package com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb;

import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public /* synthetic */ class ChorusJsbService$actionGetHandlers$4 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public ChorusJsbService$actionGetHandlers$4(Object obj) {
        super(1, obj, ChorusJsbService.class, "getAudioRoute", "getAudioRoute(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x005c  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r6) {
        /*
            r5 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.Object r0 = r5.receiver
            com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService r0 = (com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService) r0
            r0.getClass()
            com.google.gson.JsonObject r4 = new com.google.gson.JsonObject
            r4.<init>()
            X.0C8C r1 = r0.LIZIZ()
            r3 = 0
            if (r1 == 0) goto L5e
            java.lang.Class<X.0C8G> r0 = X.C0C8G.class
            X.0AdB r0 = r1.getScopeServiceOrNullInMultiLinkRoom(r0)
            X.0C8G r0 = (X.C0C8G) r0
            if (r0 == 0) goto L5e
            X.0CBI r0 = r0.LJLJLJ()
            if (r0 == 0) goto L5e
            int r2 = r0.LJIIJJI()
            r0 = 1
            if (r2 == r0) goto L5c
            r0 = 4
            if (r2 == r0) goto L5a
            r0 = 5
            if (r2 == r0) goto L5c
        L35:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "getAudioRoute, audioRoute: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", type: "
            r1.append(r0)
            r1.append(r3)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.C0PAB.LIZ(r0)
            java.lang.String r1 = "type"
            java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
            r4.addProperty(r1, r0)
            return r4
        L5a:
            r3 = 2
            goto L35
        L5c:
            r3 = 1
            goto L35
        L5e:
            r2 = 0
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.realtimechorus.jsb.ChorusJsbService$actionGetHandlers$4.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
