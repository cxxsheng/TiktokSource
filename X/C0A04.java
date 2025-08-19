package X;

import com.bytedance.android.livesdk.message.model.GiftIMPriority__ProtoDecoder;

/* renamed from: X.0A04, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0A04 {
    public static InterfaceC21248117ym LIZIZ() {
        return GiftIMPriority__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0044  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.message.model.GiftIMPriority LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.message.model.GiftIMPriority r2 = new com.bytedance.android.livesdk.message.model.GiftIMPriority
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0A04 r0 = com.bytedance.android.livesdk.message.model.GiftIMPriority__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftIMPriority__ProtoDecoder.meta_queue_sizes
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L51
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L26:
            r2.queueSizes = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftIMPriority__ProtoDecoder.meta_self_queue_priority
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.selfQueuePriority = r0
        L3c:
            X.17zR r1 = com.bytedance.android.livesdk.message.model.GiftIMPriority__ProtoDecoder.meta_priority
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.priority = r0
        L50:
            return r2
        L51:
            java.util.List<java.lang.Long> r0 = r2.queueSizes
            if (r0 != 0) goto L28
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0A04.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.message.model.GiftIMPriority");
    }
}
