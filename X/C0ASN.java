package X;

/* renamed from: X.0ASN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ASN {
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting r2 = new com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ASN r0 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_big_party_accept_need_verified
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.accept_need_verified = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_big_party_only_accept_follower_apply
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.videoTalkOnlyAcceptFollower = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_audio_chat_accept_need_verified
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.audioChatAcceptNeedVerified = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_audio_chat_only_accept_follower_apply
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.audioChatOnlyAcceptFollowerApply = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_is_turn_on
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.isTurnOn = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_intimate_chat_only_join_through_invitation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.intimateChatOnlyJoinThroughInvitation = r0
        L90:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_settings
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc9
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L9e:
            r2.settings = r0
        La0:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_intimate_chat_only_accept_follower_apply
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.intimateOnlyAcceptFollowerApply = r0
        Lb4:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting__ProtoDecoder.meta_intimate_chat_accept_need_verified
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc8
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.intimateChatAcceptNeedVerified = r0
        Lc8:
            return r2
        Lc9:
            java.util.List<com.bytedance.android.livesdk.chatroom.interact.model.LinkmicSetting> r0 = r2.settings
            if (r0 != 0) goto La0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L9e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ASN.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.AudienceSetting");
    }
}
