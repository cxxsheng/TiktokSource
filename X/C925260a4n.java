package X;

/* renamed from: X.0a4n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925260a4n {
    /* JADX WARN: Removed duplicated region for block: B:13:0x0027 A[PHI: r5
      0x0027: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v4 java.lang.String) binds: [B:12:0x0025, B:10:0x0022] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ() {
        /*
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r1 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            java.lang.Class<X.0Aj3> r0 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r2 = r1.getFilter(r0)
            boolean r0 = com.bytedance.android.live.uikit.base.LiveFlavorUtils.LIZIZ
            r6 = 0
            if (r0 == 0) goto L10
            return r6
        L10:
            java.lang.String r4 = ""
            if (r2 == 0) goto L24
            java.util.Map r1 = r2.getMap()
            if (r1 == 0) goto L24
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r5 = r1.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            if (r5 != 0) goto L27
        L24:
            r5 = r4
            if (r2 == 0) goto L38
        L27:
            java.util.Map r1 = r2.getMap()
            if (r1 == 0) goto L38
            java.lang.String r0 = "enter_method"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L38
            r4 = r0
        L38:
            com.bytedance.android.livesdk.config.LIVE_CELL_CHANNEL_GUIDE_CONFIG r0 = com.bytedance.android.livesdk.config.LIVE_CELL_CHANNEL_GUIDE_CONFIG.INSTANCE
            java.lang.Object r0 = r0.getValue()
            com.bytedance.android.livesdk.chatroom.model.LivePreviewExitGuideConfig r0 = (com.bytedance.android.livesdk.chatroom.model.LivePreviewExitGuideConfig) r0
            boolean r0 = r0.getFinish_tablive_enable()
            r3 = 1
            java.lang.String r2 = "live_cell"
            if (r0 == 0) goto L6e
            java.lang.String r0 = "homepage_tablive"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L57
            boolean r0 = r4.equals(r2)
            if (r0 != 0) goto L6e
        L57:
            java.lang.Class<com.bytedance.android.livehostapi.platform.IMiddlewareHostAction> r0 = com.bytedance.android.livehostapi.platform.IMiddlewareHostAction.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.platform.IMiddlewareHostAction r0 = (com.bytedance.android.livehostapi.platform.IMiddlewareHostAction) r0
            if (r0 == 0) goto L6e
            java.lang.Boolean r1 = r0.isMultiTabAvailable()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L6e
            return r3
        L6e:
            com.bytedance.android.livesdk.config.LIVE_CLOSE_PAGE_XTAB_GUIDE_ENABLE r0 = com.bytedance.android.livesdk.config.LIVE_CLOSE_PAGE_XTAB_GUIDE_ENABLE.INSTANCE
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L8b
            java.lang.String r0 = "homepage_xlive"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L8a
            boolean r0 = r4.equals(r2)
            if (r0 != 0) goto L8b
        L8a:
            return r3
        L8b:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C925260a4n.LIZ():boolean");
    }
}
