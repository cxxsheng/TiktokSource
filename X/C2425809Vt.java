package X;

import com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder;

/* renamed from: X.09Vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2425809Vt {
    public static InterfaceC21248117ym LIZIZ() {
        return HighlightItem__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00f7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem r2 = new com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem
            r2.<init>()
            X.09Vt r0 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_item_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.itemId = r0
        L23:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_version
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L37
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.version = r0
        L37:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_end_time
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.endTime = r0
        L4b:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_position
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5b
            java.lang.Object r0 = r3.get(r1)
            X.09cd r0 = (X.C2453209cd) r0
            r2.position = r0
        L5b:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_data_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.dataType = r0
        L6f:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_appointment_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            X.0AGn r0 = (X.C264100AGn) r0
            r2.appointmentData = r0
        L7f:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_answer_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8f
            java.lang.Object r0 = r3.get(r1)
            X.09jk r0 = (X.C2497309jk) r0
            r2.answerData = r0
        L8f:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_comment_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9f
            java.lang.Object r0 = r3.get(r1)
            X.09jg r0 = (X.C2496909jg) r0
            r2.commentData = r0
        L9f:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_video_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Laf
            java.lang.Object r0 = r3.get(r1)
            X.09jm r0 = (X.C2497509jm) r0
            r2.videoData = r0
        Laf:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_micro_app_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbf
            java.lang.Object r0 = r3.get(r1)
            X.09ji r0 = (X.C2497109ji) r0
            r2.microAppData = r0
        Lbf:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_common_picture_text_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lcf
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightDataCommonPictureText r0 = (com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightDataCommonPictureText) r0
            r2.commonPictureTextData = r0
        Lcf:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_im_common_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ldf
            java.lang.Object r0 = r3.get(r1)
            X.09Vw r0 = (X.C2426109Vw) r0
            r2.imData = r0
        Ldf:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_buried_point
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L100
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        Led:
            r2.buriedPoint = r0
        Lef:
            X.17zR r1 = com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem__ProtoDecoder.meta_highlight_area_priority_config
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lff
            java.lang.Object r0 = r3.get(r1)
            X.09Xr r0 = (X.C2430809Xr) r0
            r2.highlightAreaPriorityConfig = r0
        Lff:
            return r2
        L100:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.buriedPoint
            if (r0 != 0) goto Lef
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto Led
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2425809Vt.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.wrds.syncdata.highlight.HighlightItem");
    }
}
