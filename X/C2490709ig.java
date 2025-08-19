package X;

import com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder;

/* renamed from: X.09ig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2490709ig {
    public static InterfaceC21248117ym LIZIZ() {
        return LuckyBoxRewardMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage r2 = new com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09ig r0 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_box_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.boxId = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_box_id_str
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.boxIdStr = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_rewarded_user_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb9
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4e:
            r2.rewardUserId = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_rewarded_user_openid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L5e:
            r2.rewardUserOpenId = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_rewarded_detail
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La5
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L6e:
            r2.rewardedDetail = r0
        L70:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_reward_message_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L84
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.rewardMessageType = r0
        L84:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_related_item_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.relatedItemId = r0
        L94:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        La4:
            return r2
        La5:
            java.util.List<java.lang.String> r0 = r2.rewardedDetail
            if (r0 != 0) goto L70
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L6e
        Laf:
            java.util.List<java.lang.String> r0 = r2.rewardUserOpenId
            if (r0 != 0) goto L60
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L5e
        Lb9:
            java.util.List<java.lang.String> r0 = r2.rewardUserId
            if (r0 != 0) goto L50
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2490709ig.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LuckyBoxRewardMessage");
    }
}
