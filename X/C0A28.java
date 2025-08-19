package X;

import com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder;

/* renamed from: X.0A28, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A28 {
    public static InterfaceC21248117ym LIZIZ() {
        return ToolBarControlMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00f1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.ToolBarControlMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.ToolBarControlMessage r2 = new com.bytedance.android.livesdk.message.model.ToolBarControlMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A28 r0 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_component_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.componentType = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_event_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L44
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.eventType = r0
        L44:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_op_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.opType = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.text = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L78
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.icon = r0
        L78:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_schema_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L88
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.schema = r0
        L88:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L98
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.extraData = r0
        L98:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_group_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lac
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.groupId = r0
        Lac:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_show_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc0
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.showType = r0
        Lc0:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_low_priority_exclusion_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lfb
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lce:
            r2.lowList = r0
        Ld0:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_high_priority_exclusion_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lf1
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Lde:
            r2.highList = r0
        Le0:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ToolBarControlMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lf0
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        Lf0:
            return r2
        Lf1:
            java.util.List<com.bytedance.android.live.base.model.message.IToolBarExclusionComponent> r0 = r2.highList
            if (r0 != 0) goto Le0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lde
        Lfb:
            java.util.List<com.bytedance.android.live.base.model.message.IToolBarExclusionComponent> r0 = r2.lowList
            if (r0 != 0) goto Ld0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Lce
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A28.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.ToolBarControlMessage");
    }
}
