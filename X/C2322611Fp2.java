package X;

/* renamed from: X.1Fp2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2322611Fp2 {
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0011 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final org.json.JSONObject r7, com.bytedance.ies.hunter.base.HunterContext r8, com.bytedance.ies.hunter.model.ClientDataProcessors r9) {
        /*
            java.lang.String r0 = "clientData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            if (r9 == 0) goto L5b
            java.util.List r0 = r9.getTaskList()
            if (r0 == 0) goto L5b
            java.util.Iterator r6 = r0.iterator()
        L11:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L5b
            java.lang.Object r5 = r6.next()
            com.bytedance.ies.hunter.model.TaskItem r5 = (com.bytedance.ies.hunter.model.TaskItem) r5
            java.lang.String r0 = r5.getJsbName()
            if (r0 == 0) goto L11
            int r0 = r0.length()
            if (r0 <= 0) goto L11
            com.google.gson.JsonObject r0 = r5.getJsbParams()
            if (r0 == 0) goto L49
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch: java.lang.Error -> L3d
            com.google.gson.JsonObject r0 = r5.getJsbParams()     // Catch: java.lang.Error -> L3d
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Error -> L3d
            r3.<init>(r0)     // Catch: java.lang.Error -> L3d
            goto L4a
        L3d:
            r4 = move-exception
            java.lang.String r3 = "c.b.ie.hu.abi.HunterClientDataProcessors$Companion"
            java.lang.String r2 = "processClientDataProcessor"
            java.lang.String r1 = "java/lang/Error"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L49:
            r3 = 0
        L4a:
            X.19Cp r2 = X.C1561920qdf.LJII
            if (r2 == 0) goto L11
            java.lang.String r1 = r5.getJsbName()
            X.19R5 r0 = new X.19R5
            r0.<init>()
            r2.LIZ(r1, r3, r0, r8)
            goto L11
        L5b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2322611Fp2.LIZ(org.json.JSONObject, com.bytedance.ies.hunter.base.HunterContext, com.bytedance.ies.hunter.model.ClientDataProcessors):void");
    }
}
