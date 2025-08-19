package X;

import com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder;

/* renamed from: X.0APN, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0APN {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomLinkerContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent r2 = new com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0APN r0 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_room_link_silence_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.mRoomLinkSilenceStatus = r0
        L2c:
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_is_anchor_background
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.mIsGuestAnchorBackground = r0
        L40:
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_linked_users
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4e:
            r2.linkedUsers = r0
        L50:
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_anchor_open_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.anchorId = r0
        L60:
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_live_room_mode
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.roomLiveMode = r0
        L74:
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L88
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mVersion = r0
        L88:
            X.17zR r1 = com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent__ProtoDecoder.meta_anchor_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.mAnchorId = r0
        L9c:
            return r2
        L9d:
            java.util.List<com.bytedance.android.livesdk.link.model.bridge.IAnchorLinkUserBridge> r0 = r2.linkedUsers
            if (r0 != 0) goto L50
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0APN.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.liveinteract.plantform.model.RoomLinkerContent");
    }
}
