package X;

/* renamed from: X.0APF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APF {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig r2 = new com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0APF r0 = com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig__ProtoDecoder.meta_recommend_score_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.recommendScoreType = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig__ProtoDecoder.meta_score_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3a:
            r2.scoreInfoList = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig__ProtoDecoder.meta_dress_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.dressId = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig__ProtoDecoder.meta_duration_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L5a:
            r2.durationList = r0
        L5c:
            return r2
        L5d:
            java.util.List<java.lang.Long> r0 = r2.durationList
            if (r0 != 0) goto L5c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L5a
        L67:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleScoreInfo> r0 = r2.scoreInfoList
            if (r0 != 0) goto L3c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0APF.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.GuestBattleConfig");
    }
}
