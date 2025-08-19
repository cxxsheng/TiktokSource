package X;

/* renamed from: X.0APi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266390APi {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C266400APj LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0APj r2 = new X.0APj
            r2.<init>()
            X.0APi r0 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_extra_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo r0 = (com.bytedance.android.livesdk.chatroom.interact.model.RivalExtraInfo) r0
            r2.LIZIZ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_user_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.LJ = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_is_highlight
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.LJI = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc2
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L51:
            r2.LIZJ = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_room_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb8
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L61:
            r2.LIZLLL = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_activity_medal
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            X.0AP2 r0 = (X.C0AP2) r0
            r2.LJIIIIZZ = r0
        L73:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_from_server_invite_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.LJIIIZ = r0
        L87:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_invite_button
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            X.0ARB r0 = (X.C0ARB) r0
            r2.LJII = r0
        L97:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_recommend_reason
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJFF = r0
        La7:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.interact.model.BattleRival__ProtoDecoder.meta_room
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            r2.LIZ = r0
        Lb7:
            return r2
        Lb8:
            java.util.List<X.0APC> r0 = r2.LIZLLL
            if (r0 != 0) goto L63
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L61
        Lc2:
            java.util.List<X.0APC> r0 = r2.LIZJ
            if (r0 != 0) goto L53
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L51
        Lcc:
            java.util.List<X.0APC> r0 = r2.LJ
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C266390APi.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0APj");
    }
}
