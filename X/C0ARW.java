package X;

/* renamed from: X.0ARW, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ARW {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.InteractListResponse LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.InteractListResponse r2 = new com.bytedance.android.livesdk.chatroom.model.InteractListResponse
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0ARW r0 = com.bytedance.android.livesdk.chatroom.model.InteractListResponse__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.InteractListResponse__ProtoDecoder.meta_room_mode_item_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L91
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.roomModeItemList = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.InteractListResponse__ProtoDecoder.meta_cur_interact_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L36:
            r2.curInteractType = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.InteractListResponse__ProtoDecoder.meta_interact_items
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7d
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L46:
            r2.interact_items = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.InteractListResponse__ProtoDecoder.meta_playing_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L56:
            r2.playingList = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.InteractListResponse__ProtoDecoder.meta_exclusive_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L69
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L66:
            r2.exclusiveList = r0
        L68:
            return r2
        L69:
            java.util.Map<java.lang.Long, com.bytedance.android.livesdk.chatroom.model.InteractListResponse$ExclusiveList> r0 = r2.exclusiveList
            if (r0 != 0) goto L68
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L66
        L73:
            java.util.List<java.lang.Long> r0 = r2.playingList
            if (r0 != 0) goto L58
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L56
        L7d:
            java.util.List<com.bytedance.android.livesdk.chatroom.model.InteractListResponse$LinkmicInteractItem> r0 = r2.interact_items
            if (r0 != 0) goto L48
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L46
        L87:
            java.util.List<java.lang.Integer> r0 = r2.curInteractType
            if (r0 != 0) goto L38
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L36
        L91:
            java.util.List<X.0A5v> r0 = r2.roomModeItemList
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0ARW.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.InteractListResponse");
    }
}
