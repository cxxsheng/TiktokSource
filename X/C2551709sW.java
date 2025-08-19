package X;

/* renamed from: X.09sW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2551709sW {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.broadcast.model.WaitingReviewInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.broadcast.model.WaitingReviewInfo r2 = new com.bytedance.android.live.broadcast.model.WaitingReviewInfo
            r2.<init>()
            X.09sW r0 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.meta_audit_status
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.status = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.meta_audit_content
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.content = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.meta_total_queue_cnt
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L47
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.totalWaitingCount = r0
        L47:
            X.17zR r1 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.meta_rule_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L80
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L55:
            r2.waitingReviewRules = r0
        L57:
            X.17zR r1 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.meta_cur_wait_cnt
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.waitingCount = r0
        L6b:
            X.17zR r1 = com.bytedance.android.live.broadcast.model.WaitingReviewInfo__ProtoDecoder.meta_to_wait_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.waitingTime = r0
        L7f:
            return r2
        L80:
            java.util.List<X.09sY> r0 = r2.waitingReviewRules
            if (r0 != 0) goto L57
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L55
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2551709sW.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.broadcast.model.WaitingReviewInfo");
    }
}
