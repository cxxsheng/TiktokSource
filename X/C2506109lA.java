package X;

import com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder;

/* renamed from: X.09lA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C2506109lA {
    public static InterfaceC21248117ym LIZIZ() {
        return RankEntranceInfo__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009c  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a6  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.rank.RankEntranceInfo LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.rank.RankEntranceInfo r2 = new com.bytedance.android.livesdk.rank.RankEntranceInfo
            r2.<init>()
            X.09lA r0 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_rank_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lbb
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.rankPages = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_rank_infos_without_shop
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto Lb0
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.rankPagesNoShop = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_default_rank_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La6
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L3d:
            r2.defaultPages = r0
        L3f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_customized_default_rank_infos
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9c
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L4d:
            r2.defaultPagesNoShop = r0
        L4f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_period_remaining_second
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L63
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.deltaTime = r0
        L63:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_hidden_enter
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.hiddenEntrance = r0
        L77:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_icon
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            com.bytedance.android.live.base.model.ImageModel r0 = (com.bytedance.android.live.base.model.ImageModel) r0
            r2.icon = r0
        L87:
            X.17zR r1 = com.bytedance.android.livesdk.rank.RankEntranceInfo__ProtoDecoder.meta_display_ktv_rank
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L9b
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.displayKtv = r0
        L9b:
            return r2
        L9c:
            java.util.List<com.bytedance.android.livesdk.rank.RankEntranceSingleInfo> r0 = r2.defaultPagesNoShop
            if (r0 != 0) goto L4f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L4d
        La6:
            java.util.List<com.bytedance.android.livesdk.rank.RankEntranceSingleInfo> r0 = r2.defaultPages
            if (r0 != 0) goto L3f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L3d
        Lb0:
            java.util.List<com.bytedance.android.livesdk.rank.RankEntranceSingleInfo> r0 = r2.rankPagesNoShop
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        Lbb:
            java.util.List<com.bytedance.android.livesdk.rank.RankEntranceSingleInfo> r0 = r2.rankPages
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2506109lA.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.rank.RankEntranceInfo");
    }
}
