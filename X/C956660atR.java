package X;

/* renamed from: X.0atR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C956660atR {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x008b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.ShopHeaderInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.ShopHeaderInfo r2 = new com.bytedance.android.live.base.model.user.ShopHeaderInfo
            r2.<init>()
            X.0atR r0 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_shop_name
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L1f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.shopName = r0
        L1f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_brand_tag
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.api.IImageModel r0 = (com.bytedance.android.live.api.IImageModel) r0
            r2.brandTag = r0
        L2f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_shop_header_icon_list
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L94
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3d:
            r2.shopHeaderIconList = r0
        L3f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_shop_reputation
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.AuthorReputation r0 = (com.bytedance.android.live.base.model.user.AuthorReputation) r0
            r2.shopReputation = r0
        L4f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_store_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L5f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.storeUrl = r0
        L5f:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_icon_show_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.iconShowType = r0
        L73:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_heart_diamond_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L83
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.HeartDiamondInfo r0 = (com.bytedance.android.live.base.model.user.HeartDiamondInfo) r0
            r2.heartDiamondInfo = r0
        L83:
            X.17zR r1 = com.bytedance.android.live.base.model.user.ShopHeaderInfo__ProtoDecoder.meta_jump_guide_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L93
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.ProfileText r0 = (com.bytedance.android.live.base.model.user.ProfileText) r0
            r2.jumpGuideInfo = r0
        L93:
            return r2
        L94:
            java.util.List<com.bytedance.android.live.base.model.user.ShopHeaderIcon> r0 = r2.shopHeaderIconList
            if (r0 != 0) goto L3f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C956660atR.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.ShopHeaderInfo");
    }
}
