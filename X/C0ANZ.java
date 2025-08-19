package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder;

/* renamed from: X.0ANZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ANZ {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventureUserInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ec  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo r2 = new com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ANZ r0 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.user_id = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_avatar_thumb
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.avatarThumb = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_nick_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.nick_name = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_score
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.score = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_rank
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.rank = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_is_mvp
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L88
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isMvp = r0
        L88:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_user_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.userStatus = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_invited_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.invitedCount = r0
        Lb0:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_invite_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lf5
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lbe:
            r2.inviteUsers = r0
        Lc0:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_call_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.callStatus = r0
        Ld4:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_new_im_icon_with_level
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Le4
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.newImIconWithLevel = r0
        Le4:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo__ProtoDecoder.meta_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lf4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.openId = r0
        Lf4:
            return r2
        Lf5:
            java.util.List<java.lang.Long> r0 = r2.inviteUsers
            if (r0 != 0) goto Lc0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lbe
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ANZ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo");
    }
}
