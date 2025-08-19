package X;

/* renamed from: X.0GGL, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGL {
    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean LIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Integer r2 = r7.getMediaTypeImpl()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum r0 = com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaEnum.AigcMediaImage
            int r1 = r0.getValue()
            r6 = 1
            if (r2 == 0) goto L2c
            int r0 = r2.intValue()
            if (r0 != r1) goto L2c
            java.lang.Integer r2 = r7.getMaterialTypeImpl()
            com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum r0 = com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcMediaMaterialEnum.AigcMediaMaterialUrl
            int r1 = r0.getValue()
            if (r2 == 0) goto L2c
            int r0 = r2.intValue()
            if (r0 != r1) goto L2c
            r5 = 1
            goto L2d
        L2c:
            r5 = 0
        L2d:
            java.lang.String r0 = r7.getExtraImpl()     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L5c
            org.json.JSONObject r1 = new org.json.JSONObject     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = r7.getExtraImpl()     // Catch: java.lang.Exception -> L50
            r1.<init>(r0)     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = "ResourceType"
            java.lang.String r1 = r1.optString(r0)     // Catch: java.lang.Exception -> L50
            com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType r0 = com.ss.android.ugc.aweme.aigc.model.AigcResourceExtraType.ReferenceImage     // Catch: java.lang.Exception -> L50
            java.lang.String r0 = r0.getValue()     // Catch: java.lang.Exception -> L50
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)     // Catch: java.lang.Exception -> L50
            if (r0 == 0) goto L5c
            r0 = 1
            goto L5d
        L50:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.por1.in.com.mo.aig11"
            java.lang.String r0 = "isref8im"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
        L5c:
            r0 = 0
        L5d:
            if (r5 == 0) goto L62
            if (r0 == 0) goto L62
            return r6
        L62:
            r6 = 0
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0GGL.LIZ(com.ss.android.ugc.aweme.aigc_kmp.server.model.AigcResource):boolean");
    }
}
