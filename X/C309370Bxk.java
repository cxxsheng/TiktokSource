package X;

/* renamed from: X.0Bxk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C309370Bxk {
    /* JADX WARN: Removed duplicated region for block: B:33:0x00b2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(org.json.JSONObject r7) {
        /*
            java.lang.String r0 = "extra"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r0 = r0.getCurrentScene()
            java.lang.String r1 = X.C312780C7t.LJ(r0)
            java.lang.String r0 = "current_scene"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r7, r0, r1)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            int r0 = r0.getCurrentUiLayout()
            java.lang.String r1 = X.C312780C7t.LJFF(r0)
            java.lang.String r0 = "current_ui_layout"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r7, r0, r1)
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            java.util.List r0 = r0.getCurrentPlayModes()
            if (r0 != 0) goto L45
            java.lang.String r4 = "null"
        L3f:
            java.lang.String r0 = "current_play_modes"
            com.bytedance.android.live.core.monitor.BaseMonitor.LJIILJJIL(r7, r0, r4)
            return
        L45:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.util.Iterator r6 = r0.iterator()
        L4e:
            boolean r0 = r6.hasNext()
            java.lang.String r4 = ""
            if (r0 == 0) goto Lca
            java.lang.Object r0 = r6.next()
            java.lang.Integer r0 = (java.lang.Integer) r0
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            int r3 = r0.intValue()
            r2 = 41
            java.lang.String r1 = "unknown("
            if (r3 == 0) goto Lb8
            r0 = 29
            if (r3 == r0) goto Lb5
            r0 = 13
            if (r3 == r0) goto L91
            r0 = 14
            if (r3 == r0) goto Lb2
            r0 = 16
            if (r3 == r0) goto Laf
            r0 = 17
            if (r3 == r0) goto Lac
            switch(r3) {
                case 5: goto L9a;
                case 6: goto L9d;
                case 7: goto Lb2;
                case 8: goto La0;
                case 9: goto La3;
                case 10: goto La6;
                case 11: goto La9;
                default: goto L80;
            }
        L80:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r3)
            r0.append(r2)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r0)
        L91:
            r5.append(r4)
            java.lang.String r0 = ","
            r5.append(r0)
            goto L4e
        L9a:
            java.lang.String r4 = "guest_battle"
            goto L91
        L9d:
            java.lang.String r4 = "ktv_challenge"
            goto L91
        La0:
            java.lang.String r4 = "anchor_normal_ktv"
            goto L91
        La3:
            java.lang.String r4 = "anchor_bgm_ktv"
            goto L91
        La6:
            java.lang.String r4 = "video_ktv"
            goto L91
        La9:
            java.lang.String r4 = "normal_paid_link_mic"
            goto L91
        Lac:
            java.lang.String r4 = "self_discipline"
            goto L91
        Laf:
            java.lang.String r4 = "cross_room_battle"
            goto L91
        Lb2:
            java.lang.String r4 = "team_fight"
            goto L91
        Lb5:
            java.lang.String r4 = "meetgame"
            goto L91
        Lb8:
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r1)
            r0.append(r3)
            r0.append(r2)
            java.lang.String r4 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L91
        Lca:
            java.lang.String r2 = r5.toString()
            java.lang.String r0 = "toString(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L3f
            int r0 = r2.length()
            int r1 = r0 + (-1)
            r0 = 0
            java.lang.String r4 = r2.substring(r0, r1)
            java.lang.String r0 = "substring(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r0)
            goto L3f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C309370Bxk.LIZ(org.json.JSONObject):void");
    }
}
