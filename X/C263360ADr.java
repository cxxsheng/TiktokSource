package X;

/* renamed from: X.0ADr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C263360ADr {
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse r2 = new com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse
            r2.<init>()
            X.0ADr r0 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_permit
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.permit = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_show_intro_panel
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showIntroPanel = r0
        L37:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_show_yellow_point
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showYellowPoint = r0
        L4b:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_intro_img_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.introImgUrl = r0
        L5b:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_permission_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L69:
            r2.introInfo = r0
        L6b:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_permit_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.permitStatus = r0
        L7f:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_show_new_panel
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L93
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showNewPanel = r0
        L93:
            X.17zR r1 = com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse__ProtoDecoder.meta_url_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        La1:
            r2.url_list = r0
        La3:
            return r2
        La4:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.url_list
            if (r0 != 0) goto La3
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto La1
        Lae:
            java.util.List<com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse$PermissionThresholdInfo> r0 = r2.introInfo
            if (r0 != 0) goto L6b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L69
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C263360ADr.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.broadcastgame.api.model.response.MiniAppEntrancePermissionResponse");
    }
}
