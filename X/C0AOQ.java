package X;

import com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder;

/* renamed from: X.0AOQ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOQ {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkInviteResult__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult r2 = new com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AOQ r0 = com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder.meta_can_not_pass_anchor_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.cannotPkAnchorIds = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder.meta_can_not_pass_anchor_open_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L75
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L36:
            r2.cannotPkAnchorOpenIds = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder.meta_channel_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mChannelId = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder.meta_scene
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.mScene = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult__ProtoDecoder.meta_invitee_with_audience
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.mInviteeWithAudience = r0
        L74:
            return r2
        L75:
            java.util.List<java.lang.String> r0 = r2.cannotPkAnchorOpenIds
            if (r0 != 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L36
        L7f:
            java.util.List<java.lang.Long> r0 = r2.cannotPkAnchorIds
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AOQ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.interact.model.LinkInviteResult");
    }
}
