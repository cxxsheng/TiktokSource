package X;

import com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder;

/* renamed from: X.09bI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2444909bI {
    public static InterfaceC21248117ym LIZIZ() {
        return LotteryDrawResultEventMessage__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage r2 = new com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.internal.FlexModelDelegate r0 = r2.getDelegate()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r0.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.09bI r0 = com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder.meta_lottery_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L30
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.lotteryId = r0
        L30:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder.meta_user_ids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3e:
            r2.userIds = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder.meta_user_openids
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L71
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4e:
            r2.userOpenIds = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder.meta_extra
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L60
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.extra = r0
        L60:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L70
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        L70:
            return r2
        L71:
            java.util.List<java.lang.String> r0 = r2.userOpenIds
            if (r0 != 0) goto L50
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4e
        L7b:
            java.util.List<java.lang.Long> r0 = r2.userIds
            if (r0 != 0) goto L40
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2444909bI.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.LotteryDrawResultEventMessage");
    }
}
