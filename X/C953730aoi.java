package X;

/* renamed from: X.0aoi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C953730aoi {
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.live.base.model.user.EcomInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.live.base.model.user.EcomInfo r2 = new com.bytedance.android.live.base.model.user.EcomInfo
            r2.<init>()
            X.0aoi r0 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.meta_ecom_type
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L23
            java.lang.Object r0 = r3.get(r1)
            java.lang.Integer r0 = (java.lang.Integer) r0
            int r0 = r0.intValue()
            r2.ecomType = r0
        L23:
            X.17zR r1 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.meta_shop_header_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L33
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.ShopHeaderInfo r0 = (com.bytedance.android.live.base.model.user.ShopHeaderInfo) r0
            r2.shopHeaderInfo = r0
        L33:
            X.17zR r1 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.meta_window_header_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.WindowHeaderInfo r0 = (com.bytedance.android.live.base.model.user.WindowHeaderInfo) r0
            r2.windowHeaderInfo = r0
        L43:
            X.17zR r1 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.meta_ecom_wall_bgs
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L74
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L51:
            r2.ecomWallBgs = r0
        L53:
            X.17zR r1 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.meta_title_color
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.titleColor = r0
        L63:
            X.17zR r1 = com.bytedance.android.live.base.model.user.EcomInfo__ProtoDecoder.meta_content_color
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L73
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.contentColor = r0
        L73:
            return r2
        L74:
            java.util.Map<java.lang.Integer, com.bytedance.android.live.base.model.user.HonorWallUi$HonorWallBg> r0 = r2.ecomWallBgs
            if (r0 != 0) goto L53
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L51
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C953730aoi.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.live.base.model.user.EcomInfo");
    }
}
