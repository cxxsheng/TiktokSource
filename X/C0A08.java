package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder;

/* renamed from: X.0A08, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A08 {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0088  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkMicGuideMessage.PlayModeGuideBubbleContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkMicGuideMessage$PlayModeGuideBubbleContent r2 = new com.bytedance.android.livesdk.message.model.LinkMicGuideMessage$PlayModeGuideBubbleContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A08 r0 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_play_mode
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.playMode = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_toast
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.toast = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_play_mode_enhance_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.enhanceType = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.Text r0 = (com.bytedance.android.livesdkapi.message.Text) r0
            r2.richText = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_schema
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L70
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.schema = r0
        L70:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L95
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L7e:
            r2.extra = r0
        L80:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_PlayModeGuideBubbleContent__ProtoDecoder.meta_anchor_show_position
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.anchorShowPosition = r0
        L94:
            return r2
        L95:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.extra
            if (r0 != 0) goto L80
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L7e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A08.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkMicGuideMessage$PlayModeGuideBubbleContent");
    }
}
