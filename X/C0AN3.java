package X;

import com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder;

/* renamed from: X.0AN3, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AN3 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkReplyResult__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult r2 = new com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AN3 r0 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_link_mic_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.mLinkMicId = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_joinable
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.canJoinChannelDirectly = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_confluence_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.confluenceType = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_rtc_app_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.rtcAppId = r0
        L64:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_rtc_ext_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mRtcExtInfo = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_linkmic_id_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L84
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.mLinkMicIdStr = r0
        L84:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_rival_linkmic_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L98
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.rivalLinkmicId = r0
        L98:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_rival_linkmic_id_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.rivalLinkmicIdStr = r0
        La8:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_multi_channel_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo r0 = (com.bytedance.android.livesdkapi.depend.model.live.linker.MultiChannelInfo) r0
            r2.mMultiChannelInfo = r0
        Lb8:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfd
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        Lc6:
            r2.mLinkerContentMap = r0
        Lc8:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_kicked_users_unique_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld8
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.kickedUsersniqueId = r0
        Ld8:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_access_key
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le8
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.accessKey = r0
        Le8:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult__ProtoDecoder.meta_biz_join_channel
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfc
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.bizJoinChannel = r0
        Lfc:
            return r2
        Lfd:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.mLinkerContentMap
            if (r0 != 0) goto Lc8
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto Lc6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AN3.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.LinkReplyResult");
    }
}
