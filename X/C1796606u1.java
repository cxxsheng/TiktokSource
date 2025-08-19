package X;

/* renamed from: X.06u1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1796606u1 {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:45:0x007b  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.Map LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room r5) {
        /*
            r3 = 20
            r4 = 0
            if (r5 == 0) goto L7b
            com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData r0 = r5.toolbarData
            if (r0 == 0) goto L7b
            java.util.List r0 = r0.getToolbarDataList()
            if (r0 == 0) goto L7b
            java.util.Iterator r2 = r0.iterator()
        L13:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L79
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r0
            int r0 = r0.getId()
            if (r0 != r3) goto L77
            r0 = 1
        L27:
            if (r0 == 0) goto L13
        L29:
            com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData r1 = (com.bytedance.android.livesdkapi.depend.model.live.IToolbarComponentData) r1
            if (r1 == 0) goto L7b
            java.lang.String r1 = r1.getExtraData()
        L31:
            if (r1 == 0) goto L75
            int r0 = r1.length()
            if (r0 == 0) goto L75
            r0 = 0
        L3a:
            if (r0 == 0) goto L6b
            if (r5 == 0) goto L6a
            com.bytedance.android.livesdkapi.depend.model.live.LiveToolbarData r0 = r5.toolbarData
            if (r0 == 0) goto L6a
            java.util.List r0 = r0.getMorePanelDataList()
            if (r0 == 0) goto L6a
            java.util.Iterator r2 = r0.iterator()
        L4c:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L73
            java.lang.Object r1 = r2.next()
            r0 = r1
            com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData r0 = (com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData) r0
            int r0 = r0.getId()
            if (r0 != r3) goto L71
            r0 = 1
        L60:
            if (r0 == 0) goto L4c
        L62:
            com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData r1 = (com.bytedance.android.livesdkapi.depend.model.live.ToolbarComponentData) r1
            if (r1 == 0) goto L6a
            java.lang.String r4 = r1.getExtraData()
        L6a:
            r1 = r4
        L6b:
            java.util.LinkedHashMap r5 = new java.util.LinkedHashMap
            r5.<init>()
            goto L7d
        L71:
            r0 = 0
            goto L60
        L73:
            r1 = r4
            goto L62
        L75:
            r0 = 1
            goto L3a
        L77:
            r0 = 0
            goto L27
        L79:
            r1 = r4
            goto L29
        L7b:
            r1 = r4
            goto L31
        L7d:
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch: java.lang.Exception -> L8c
            r0.<init>(r1)     // Catch: java.lang.Exception -> L8c
            java.util.Map r1 = com.bytedance.android.live.core.utils.JsonUtil.jsonObjectToMap(r0)     // Catch: java.lang.Exception -> L8c
            java.lang.String r0 = "jsonObjectToMap(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.lang.Exception -> L8c
            return r1
        L8c:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.li.ch.vie2.too.h.too26"
            java.lang.String r2 = "swtoo2exdtma"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r0 = r4.getMessage()
            com.bytedance.android.live.core.monitor.SafetyGuard.ensureNotReachHere(r0)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1796606u1.LIZ(com.bytedance.android.livesdkapi.depend.model.live.Room):java.util.Map");
    }
}
