package X;

/* renamed from: X.16cJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20854016cJ {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0052  */
    /* JADX WARN: Type inference failed for: r1v7, types: [android.view.View] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final com.lynx.tasm.LynxView r4, X.C1GF0 r5) {
        /*
            r2 = 0
            if (r4 == 0) goto L5f
            android.content.Context r3 = r4.getContext()
            r1 = r4
        L8:
            if (r1 == 0) goto L19
            android.view.ViewParent r0 = r1.getParent()
            boolean r0 = r0 instanceof androidx.core.view.ScrollingView
            if (r0 == 0) goto L54
            boolean r0 = r1 instanceof android.view.ViewGroup
            if (r0 == 0) goto L19
            r2 = r1
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
        L19:
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.poi.service.IPoiDebugService> r0 = com.ss.android.ugc.aweme.poi.service.IPoiDebugService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.poi.service.IPoiDebugService r0 = (com.ss.android.ugc.aweme.poi.service.IPoiDebugService) r0
            if (r0 == 0) goto L52
            boolean r1 = r0.shouldShowLynxTag()
            r0 = 1
            if (r1 != r0) goto L52
        L2e:
            if (r3 == 0) goto L51
            if (r2 == 0) goto L51
            if (r0 == 0) goto L51
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Cube("
            r1.append(r0)
            r1.append(r5)
            r0 = 41
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            X.05iV r0 = new X.05iV
            r0.<init>()
            t.TimonTransmit.android_view_View_post(r4, r0)
        L51:
            return
        L52:
            r0 = 0
            goto L2e
        L54:
            android.view.ViewParent r1 = r1.getParent()
            boolean r0 = r1 instanceof android.view.View
            if (r0 == 0) goto L19
            android.view.View r1 = (android.view.View) r1
            goto L8
        L5f:
            r3 = r2
            goto L19
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20854016cJ.LIZ(com.lynx.tasm.LynxView, X.1GF0):void");
    }
}
