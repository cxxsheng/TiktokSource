package X;

import com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder;

/* renamed from: X.0AOF, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AOF {
    public static InterfaceC21248117ym LIZIZ() {
        return SilenceResponse__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse r2 = new com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AOF r0 = com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L3a:
            r2.linkerContentMap = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4a:
            r2.linkedUsers = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder.meta_ack_message
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.ackMessage = r0
        L5c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.clientUIInfo = r0
        L6c:
            return r2
        L6d:
            java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r0 = r2.linkedUsers
            if (r0 != 0) goto L4c
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4a
        L77:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.linkerContentMap
            if (r0 != 0) goto L3c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AOF.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.interact.SilenceResponse");
    }
}
