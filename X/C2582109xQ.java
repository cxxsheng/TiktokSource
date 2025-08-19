package X;

import com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder;

/* renamed from: X.09xQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2582109xQ {
    public static InterfaceC21248117ym LIZIZ() {
        return ItemShareMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.ItemShareMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.ItemShareMessage r2 = new com.bytedance.android.livesdk.message.model.ItemShareMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09xQ r0 = com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder.meta_item_style
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.data.ShareItemStyle r0 = (com.bytedance.android.live.base.model.data.ShareItemStyle) r0
            r2.itemStyle = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder.meta_share_text
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.Text r0 = (com.bytedance.android.livesdkapi.message.Text) r0
            r2.shareText = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder.meta_tracking_params
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6d
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L4a:
            r2.trackingParams = r0
        L4c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder.meta_public_area_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.PublicAreaCommon r0 = (com.bytedance.android.livesdkapi.message.PublicAreaCommon) r0
            r2.publicAreaCommon = r0
        L5c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.ItemShareMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6c
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L6c:
            return r2
        L6d:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.trackingParams
            if (r0 != 0) goto L4c
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2582109xQ.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.ItemShareMessage");
    }
}
