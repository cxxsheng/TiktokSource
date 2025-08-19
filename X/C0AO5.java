package X;

import com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder;

/* renamed from: X.0AO5, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AO5 {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomLinkMicSyncData__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData r2 = new com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AO5 r0 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.meta_linker_base_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo r0 = (com.bytedance.android.live.liveinteract.plantform.model.LinkerBaseInfo) r0
            r2.linkerBaseInfo = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.meta_locked_positions
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L36:
            r2.lockedPositions = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.meta_positions
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L46:
            r2.positions = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.meta_linker_content_map
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L56:
            r2.linkerContentMap = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L79
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L66:
            r2.mLinkUsers = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData__ProtoDecoder.meta_client_ui_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.message.ClientUIInfo r0 = (com.bytedance.android.livesdkapi.depend.message.ClientUIInfo) r0
            r2.clientUIInfo = r0
        L78:
            return r2
        L79:
            java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r0 = r2.mLinkUsers
            if (r0 != 0) goto L68
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L66
        L83:
            java.util.Map<java.lang.Long, com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent> r0 = r2.linkerContentMap
            if (r0 != 0) goto L58
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L56
        L8d:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r2.positions
            if (r0 != 0) goto L48
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L46
        L97:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r2.lockedPositions
            if (r0 != 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L36
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AO5.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.message.RoomLinkMicSyncData");
    }
}
