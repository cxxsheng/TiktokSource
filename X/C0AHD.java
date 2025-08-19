package X;

import com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder;

/* renamed from: X.0AHD, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AHD {
    public static InterfaceC21248117ym LIZIZ() {
        return RankItem__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.rank.model.RankItem LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.rank.model.RankItem r2 = new com.bytedance.android.livesdk.rank.model.RankItem
            r2.<init>()
            X.0AHD r0 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_shop_tags
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbc
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.LJI = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_city_code
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L2f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJ = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_gap_rich_description
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L3f
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJFF = r0
        L3f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_score
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZ = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_rank
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            int r0 = r0.intValue()
            r2.rank = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_fixed_footer_description
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LJII = r0
        L77:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_delta
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L8b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.LIZJ = r0
        L8b:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_rich_description
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZLLL = r0
        L9b:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_user
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lab
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.user.User r0 = (com.bytedance.android.live.base.model.user.User) r0
            r2.user = r0
        Lab:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.RankItem__ProtoDecoder.meta_gap_description
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.LIZIZ = r0
        Lbb:
            return r2
        Lbc:
            java.util.List<java.lang.String> r0 = r2.LJI
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0AHD.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.rank.model.RankItem");
    }
}
