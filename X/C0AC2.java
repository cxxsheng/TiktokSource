package X;

/* renamed from: X.0AC2, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AC2 {
    /* JADX WARN: Removed duplicated region for block: B:11:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0060  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail r2 = new com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail
            r2.<init>()
            com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r0 = r2.getDataNode()
            com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode r0 = (com.bytedance.tools.kcp.modelx.runtime.ReflectiveFlexDataNode) r0
            r0.setupFieldValueMapFrom(r3)
            X.0AC2 r0 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_platformPriceList
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld5
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L26:
            r2.platformPriceList = r0
        L28:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemTitle
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L38
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.itemTitle = r0
        L38:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_MarkInfo
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L48
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.MarkDetail r0 = (com.bytedance.android.livesdkapi.depend.model.live.episode.MarkDetail) r0
            r2.markInfo = r0
        L48:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemID
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L58
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.itemId = r0
        L58:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemIconUri
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L68
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.itemIconUri = r0
        L68:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_OrderType
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7c
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.orderType = r0
        L7c:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemType
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.itemType = r0
        L90:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemIcon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La0
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.itemIcon = r0
        La0:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemSaleType
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb4
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.itemSaleType = r0
        Lb4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_Description
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lc4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.description = r0
        Lc4:
            X.17zR r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail__ProtoDecoder.meta_ItemSKU
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Ld4
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.skuId = r0
        Ld4:
            return r2
        Ld5:
            java.util.Map<java.lang.Integer, com.bytedance.android.livesdkapi.depend.model.live.episode.PriceInfo> r0 = r2.platformPriceList
            if (r0 != 0) goto L28
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AC2.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdkapi.depend.model.live.episode.ItemDetail");
    }
}
