package X;

/* renamed from: X.0A1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C260160A1j {
    /* JADX WARN: Removed duplicated region for block: B:14:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00a8  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage r2 = new com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage
            r2.<init>()
            X.0A1j r0 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_commerce_authority_change_toast
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.commerceAuthorityChangeToast = r0
        L1f:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_msg_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.msgType = r0
        L33:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_target_uid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb2
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L41:
            r2.targetUid = r0
        L43:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_sec_target_uid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La8
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L51:
            r2.secTargetUid = r0
        L53:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_ecom_notice
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.ecomNotice = r0
        L63:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_trace_time_metric
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric r0 = (com.bytedance.android.ec.adapter.api.message.model.TraceTimeMetric) r0
            r2.traceTimeMetric = r0
        L73:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_updated_cart_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo r0 = (com.bytedance.android.ec.adapter.api.message.model.UpdatedCartInfo) r0
            r2.updatedCartInfo = r0
        L83:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_update_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.updateType = r0
        L97:
            X.17zR r1 = com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage__ProtoDecoder.meta_common
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La7
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.message.CommonMessageData r0 = (com.bytedance.android.livesdkapi.message.CommonMessageData) r0
            r2.baseMessage = r0
        La7:
            return r2
        La8:
            java.util.List<java.lang.String> r0 = r2.secTargetUid
            if (r0 != 0) goto L53
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L51
        Lb2:
            java.util.List<java.lang.Long> r0 = r2.targetUid
            if (r0 != 0) goto L43
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L41
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C260160A1j.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.ec.adapter.impl.message.LiveShoppingMessage");
    }
}
