package X;

import com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder;

/* renamed from: X.09q5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2536609q5 {
    public static InterfaceC21248117ym LIZIZ() {
        return RoomMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.RoomMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.RoomMessage r2 = new com.bytedance.android.livesdk.message.model.RoomMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09q5 r0 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.content = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_supprot_landscape
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.supprotLandscape = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_roomMessageType
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.roomMessageType = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_system_top_msg
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.systemTopMsg = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_biz_scene
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.bizScene = r0
        L78:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_forced_guarantee
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.forcedGuarantee = r0
        L8c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_buried_point
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcd
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L9a:
            r2.buriedPoint = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_public_area_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.PublicAreaCommon r0 = (com.bytedance.android.livesdkapi.message.PublicAreaCommon) r0
            r2.publicAreaCommon = r0
        Lac:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.message.model.RoomMessageExtra r0 = (com.bytedance.android.livesdk.message.model.RoomMessageExtra) r0
            r2.extra = r0
        Lbc:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.RoomMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcc
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lcc:
            return r2
        Lcd:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.buriedPoint
            if (r0 != 0) goto L9c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L9a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2536609q5.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.RoomMessage");
    }
}
