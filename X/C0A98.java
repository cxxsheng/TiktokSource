package X;

/* renamed from: X.0A98, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A98 {
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c3  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse r2 = new com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse
            r2.<init>()
            X.0A98 r0 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_msg_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.msgId = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.id = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_landscape_area_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi r0 = (com.bytedance.android.live.base.model.message.ILandscapeAreaCommonApi) r0
            r2.landscapeAreaCommon = r0
        L47:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L57
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.content = r0
        L57:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_comment_role
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.ICommentRoleConfig r0 = (com.bytedance.android.live.api.ICommentRoleConfig) r0
            r2.commentRoleConfig = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_medal
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.CommentMedal r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.CommentMedal) r0
            r2.medal = r0
        L77:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_effect_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.effectType = r0
        L8b:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_color_value
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L99:
            r2.colorValueForDamu = r0
        L9b:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_background_image
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.background = r0
        Lab:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_fullscreen_text_color
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.fullScreenTextColor = r0
        Lbb:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.IBaseUser r0 = (com.bytedance.android.live.base.model.user.IBaseUser) r0
            r2.user = r0
        Lcb:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse__ProtoDecoder.meta_display_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.message.IText r0 = (com.bytedance.android.live.base.model.message.IText) r0
            r2.displayText = r0
        Ldb:
            return r2
        Ldc:
            java.util.List<java.lang.String> r0 = r2.colorValueForDamu
            if (r0 != 0) goto L9b
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L99
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A98.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.replay.interactionmsg.comment.dto.ShowChatResponse");
    }
}
