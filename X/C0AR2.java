package X;

import com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder;

/* renamed from: X.0AR2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AR2 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicBattlePunishMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0AR3 LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0AR3 r2 = new X.0AR3
            r2.<init>()
            X.0AR2 r0 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_message_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.a = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_punish_effect_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L31:
            r2.b = r0
        L33:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_prompts
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.c = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_mvp
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
            r2.d = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_medicine_count
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.e = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_target_effect
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.model.interact.PunishEffect r0 = (com.bytedance.android.livesdk.chatroom.model.interact.PunishEffect) r0
            r2.f = r0
        L77:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_start_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.g = r0
        L8b:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_target_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
            r2.h = r0
        L9b:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_speedy_gift_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.i = r0
        Laf:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc3
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.j = r0
        Lc3:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_channel_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld7
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.k = r0
        Ld7:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_battle_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Leb
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.l = r0
        Leb:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicBattlePunishMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfb
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lfb:
            return r2
        Lfc:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.PunishEffect> r0 = r2.b
            if (r0 != 0) goto L33
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L31
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AR2.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0AR3");
    }
}
