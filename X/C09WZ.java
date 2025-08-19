package X;

import com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent__ProtoDecoder;

/* renamed from: X.09WZ, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C09WZ {
    public static InterfaceC21248117ym LIZIZ() {
        return LinkMicPositionVerifyContent__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent r2 = new com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09WZ r0 = com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent__ProtoDecoder.meta_current_verify_position
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.currentVerifyPosition = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent__ProtoDecoder.meta_verify_position_items
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3e:
            r2.verifyPositionItems = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent__ProtoDecoder.meta_final_position_items
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4e:
            r2.finalPositionItems = r0
        L50:
            return r2
        L51:
            java.util.List<com.bytedance.android.live.liveinteract.multianchor.model.LinkmicPositionItem> r0 = r2.finalPositionItems
            if (r0 != 0) goto L50
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4e
        L5b:
            java.util.List<com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyItem> r0 = r2.verifyPositionItems
            if (r0 != 0) goto L40
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C09WZ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LinkMicPositionVerifyContent");
    }
}
