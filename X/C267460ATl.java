package X;

/* renamed from: X.0ATl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267460ATl {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.gamecp.common.model.feed.FeedItem LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.gamecp.common.model.feed.FeedItem r2 = new com.bytedance.android.gamecp.common.model.feed.FeedItem
            r2.<init>()
            X.0ATl r0 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.meta_rid
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.resId = r0
        L1f:
            X.17zR r1 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.meta_is_ad
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.isAd = r0
        L33:
            X.17zR r1 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.meta_banner
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            X.1IFL r0 = (X.C1IFL) r0
            r2.bannerContainer = r0
        L43:
            X.17zR r1 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.meta_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7b
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L51:
            r2.tags = r0
        L53:
            X.17zR r1 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.meta_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.type = r0
        L67:
            X.17zR r1 = com.bytedance.android.gamecp.common.model.feed.FeedItem__ProtoDecoder.meta_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.gamecp.host_api.model.Room r0 = (com.bytedance.android.gamecp.host_api.model.Room) r0
            r2.room = r0
        L77:
            r2.init()
            return r2
        L7b:
            java.util.List<java.lang.String> r0 = r2.tags
            if (r0 != 0) goto L53
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C267460ATl.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.gamecp.common.model.feed.FeedItem");
    }
}
