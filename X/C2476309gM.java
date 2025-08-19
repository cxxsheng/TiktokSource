package X;

import com.bytedance.android.livesdk.message.model.GiftUpdateMessage__ProtoDecoder;

/* renamed from: X.09gM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2476309gM {
    public static InterfaceC21248117ym LIZIZ() {
        return GiftUpdateMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.GiftUpdateMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.GiftUpdateMessage r2 = new com.bytedance.android.livesdk.message.model.GiftUpdateMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09gM r0 = com.bytedance.android.livesdk.message.model.GiftUpdateMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftUpdateMessage__ProtoDecoder.meta_update_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.updateType = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftUpdateMessage__ProtoDecoder.meta_update_gift_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L61
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3e:
            r2.updateGiftIds = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftUpdateMessage__ProtoDecoder.meta_gift_sort_strategy
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.gift.model.IGiftSortStrategy r0 = (com.bytedance.android.livesdk.gift.model.IGiftSortStrategy) r0
            r2.giftSortStrategy = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftUpdateMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L60:
            return r2
        L61:
            java.util.List<java.lang.Long> r0 = r2.updateGiftIds
            if (r0 != 0) goto L40
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2476309gM.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.GiftUpdateMessage");
    }
}
