package X;

/* renamed from: X.0slN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643580slN {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0077  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1643570slM LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            X.0slM r2 = new X.0slM
            r2.<init>()
            X.0slN r0 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_gifts
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lae
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.LIZ = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_gift_sort_strategy
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La4
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.LJFF = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_image_template
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.gift.model.IImageTemplate r0 = (com.bytedance.android.livesdk.gift.model.IImageTemplate) r0
            r2.LJI = r0
        L3f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_gift_base_data
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L4f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.gift.model.IGiftBaseData r0 = (com.bytedance.android.livesdk.gift.model.IGiftBaseData) r0
            r2.LJ = r0
        L4f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_event_track
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r3.get(r1)
            java.util.Map r0 = (java.util.Map) r0
        L5d:
            r2.LJII = r0
        L5f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_default_tab_id
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L6f
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            r2.LIZLLL = r0
        L6f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_gifts_info
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L7f
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo r0 = (com.bytedance.android.livesdk.gift.platform.core.model.IGiftsInfo) r0
            r2.LIZIZ = r0
        L7f:
            X.17zR r1 = com.bytedance.android.livesdk.gift.platform.core.model.GiftListResult__ProtoDecoder.meta_pages
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L90
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L8d:
            r2.LIZJ = r0
        L8f:
            return r2
        L90:
            java.util.List<com.bytedance.android.livesdk.gift.model.IGiftPage> r0 = r2.LIZJ
            if (r0 != 0) goto L8f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L8d
        L9a:
            java.util.Map<java.lang.String, java.lang.String> r0 = r2.LJII
            if (r0 != 0) goto L5f
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            goto L5d
        La4:
            java.util.List<com.bytedance.android.livesdk.gift.model.IGiftSortStrategy> r0 = r2.LJFF
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        Lae:
            java.util.List<com.bytedance.android.livesdk.gift.model.IGift> r0 = r2.LIZ
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1643580slN.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):X.0slM");
    }
}
