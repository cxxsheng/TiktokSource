package X;

import com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder;

/* renamed from: X.0A7a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C261630A7a {
    public static InterfaceC21248117ym LIZIZ() {
        return AdventurePlayModeInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo r2 = new com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A7a r0 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_play_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.playId = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_play_id_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.playIdStr = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_play_mode_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.playModeStatus = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_setting_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent r0 = (com.bytedance.android.livesdk.chatroom.model.interact.AdventureSettingContent) r0
            r2.settingContent = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_linked_user_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L91
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L6e:
            r2.linkedUserList = r0
        L70:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_start_animation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L80
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.startAnimation = r0
        L80:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo__ProtoDecoder.meta_finish_animation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.finishAnimation = r0
        L90:
            return r2
        L91:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.interact.AdventureUserInfo> r0 = r2.linkedUserList
            if (r0 != 0) goto L70
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L6e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C261630A7a.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.AdventurePlayModeInfo");
    }
}
