package com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb;

import X.C0PBI;
import com.google.gson.JsonObject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes8.dex */
public final /* synthetic */ class KtvJsbHandler$actionGetHandlers$6 extends FunctionReferenceImpl implements Function1<JsonObject, JsonObject> {
    public KtvJsbHandler$actionGetHandlers$6(Object obj) {
        super(1, obj, C0PBI.class, "isSupportEarMonitor", "isSupportEarMonitor(Lcom/google/gson/JsonObject;)Lcom/google/gson/JsonObject;", 0);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x003f  */
    @Override // kotlin.jvm.functions.Function1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final com.google.gson.JsonObject invoke(com.google.gson.JsonObject r5) {
        /*
            r4 = this;
            java.lang.String r0 = "p0"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.Object r0 = r4.receiver
            X.0PBI r0 = (X.C0PBI) r0
            r0.getClass()
            com.google.gson.JsonObject r3 = new com.google.gson.JsonObject
            r3.<init>()
            X.0PCZ r0 = r0.LIZ
            com.bytedance.android.livesdk.ktvimpl.crossplatform.earmonitor.KtvEarMonitor r0 = r0.LJ()
            if (r0 == 0) goto L3f
            boolean r0 = r0.LJIILJJIL()
            r2 = 1
            if (r0 != r2) goto L3f
        L20:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isSupportEarMonitor, result: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "KtvJsbHandler"
            X.C0PAM.LIZ(r0, r1)
            java.lang.String r1 = "result"
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            r3.addProperty(r1, r0)
            return r3
        L3f:
            r2 = 0
            goto L20
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.crossplatform.jsb.KtvJsbHandler$actionGetHandlers$6.invoke(com.google.gson.JsonObject):com.google.gson.JsonObject");
    }
}
