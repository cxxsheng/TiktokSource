package X;

import com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder;

/* renamed from: X.0AMu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C265730AMu {
    public static InterfaceC21248117ym LIZIZ() {
        return ChatResult_LandscapeAreaCommon__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.chatroom.model.ChatResult.LandscapeAreaCommon LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.chatroom.model.ChatResult$LandscapeAreaCommon r2 = new com.bytedance.android.livesdk.chatroom.model.ChatResult$LandscapeAreaCommon
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AMu r0 = com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder.meta_show_head
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showHead = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder.meta_show_nickname
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showNickName = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder.meta_show_font_color
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L54
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.showFontColor = r0
        L54:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder.meta_color_value
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L62:
            r2.colorList = r0
        L64:
            X.17zR r1 = com.bytedance.android.livesdk.chatroom.model.ChatResult_LandscapeAreaCommon__ProtoDecoder.meta_comment_type_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L75
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L72:
            r2.commentTypeTag = r0
        L74:
            return r2
        L75:
            java.util.List<java.lang.Integer> r0 = r2.commentTypeTag
            if (r0 != 0) goto L74
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L72
        L7f:
            java.util.List<java.lang.String> r0 = r2.colorList
            if (r0 != 0) goto L64
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C265730AMu.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.chatroom.model.ChatResult$LandscapeAreaCommon");
    }
}
