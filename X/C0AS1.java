package X;

/* renamed from: X.0AS1, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AS1 {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData r2 = new com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData
            r2.<init>()
            X.0AS1 r0 = com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData__ProtoDecoder.meta_room_id_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L1d:
            r2.roomIdStr = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData__ProtoDecoder.meta_room_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4a
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L2d:
            r2.roomIds = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData__ProtoDecoder.meta_open_room_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L3d:
            r2.roomIdsForOpenId = r0
        L3f:
            return r2
        L40:
            java.util.Map<java.lang.String, java.lang.Long> r0 = r2.roomIdsForOpenId
            if (r0 != 0) goto L3f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L3d
        L4a:
            java.util.Map<java.lang.Long, java.lang.Long> r0 = r2.roomIds
            if (r0 != 0) goto L2f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L2d
        L54:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.roomIdStr
            if (r0 != 0) goto L1f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AS1.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData");
    }
}
