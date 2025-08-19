package X;

import com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder;

/* renamed from: X.0A0E, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A0E {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkMicGuideMessage.JoinGroupChatGuideContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkMicGuideMessage$JoinGroupChatGuideContent r2 = new com.bytedance.android.livesdk.message.model.LinkMicGuideMessage$JoinGroupChatGuideContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A0E r0 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_group_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L28
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            r2.conversationShortID = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_conversation_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.conversationID = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_header_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.headerText = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_body_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.bodyText = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_icons
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L91
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L66:
            r2.iconsList = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_group_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.group_type = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicGuideMessage_JoinGroupChatGuideContent__ProtoDecoder.meta_guide_source
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.guide_source = r0
        L90:
            return r2
        L91:
            java.util.List<com.bytedance.android.live.base.model.ImageModel> r0 = r2.iconsList
            if (r0 != 0) goto L68
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L66
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A0E.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkMicGuideMessage$JoinGroupChatGuideContent");
    }
}
