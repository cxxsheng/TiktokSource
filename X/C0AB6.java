package X;

/* renamed from: X.0AB6, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AB6 {
    /* JADX WARN: Removed duplicated region for block: B:20:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00ad  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AB6 r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_view_right
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.viewRight = r0
        L2c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_IsDelivery
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L40
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isDelivery = r0
        L40:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_video_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L50
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo) r0
            r2.videoInfo = r0
        L50:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L64
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.freeDuration = r0
        L64:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_free_view_ranges
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb7
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L72:
            r2.freeViewRanges = r0
        L74:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_feed_duration
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L88
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.feedFreeDuration = r0
        L88:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_paid_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.paidType = r0
        L9c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo__ProtoDecoder.meta_goods_infos_v2
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lad
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        Laa:
            r2.itemsDetail = r0
        Lac:
            return r2
        Lad:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail> r0 = r2.itemsDetail
            if (r0 != 0) goto Lac
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto Laa
        Lb7:
            java.util.List<com.bytedance.android.livesdkapi.depend.model.live.episode.VSFreeViewRange> r0 = r2.freeViewRanges
            if (r0 != 0) goto L74
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L72
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AB6.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodePaidInfo");
    }
}
