package X;

import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder;

/* renamed from: X.0APv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C266520APv {
    public static InterfaceC21248117ym LIZIZ() {
        return CurrentRankListResponse__ProtoDecoder.META;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0027  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.livesdk.rank.model.CurrentRankListResponse LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode r3) {
        /*
            java.lang.String r0 = "dataNode"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.bytedance.android.livesdk.rank.model.CurrentRankListResponse r2 = new com.bytedance.android.livesdk.rank.model.CurrentRankListResponse
            r2.<init>()
            X.0APv r0 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.Companion
            r0.getClass()
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_ranks
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto La2
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L1d:
            r2.ranks = r0
        L1f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_seats
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L98
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
        L2d:
            r2.seats = r0
        L2f:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_has_more
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L43
            java.lang.Object r0 = r3.get(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            r2.hasMore = r0
        L43:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_music_wave
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L53
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.musicWave = r0
        L53:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_total
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L67
            java.lang.Object r0 = r3.get(r1)
            java.lang.Long r0 = (java.lang.Long) r0
            long r0 = r0.longValue()
            r2.total = r0
        L67:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_currency
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L77
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.currency = r0
        L77:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_rules_url
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L87
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.rulesUrl = r0
        L87:
            X.17zR r1 = com.bytedance.android.livesdk.rank.model.CurrentRankListResponse__ProtoDecoder.meta_user_count_desc
            boolean r0 = r3.contains(r1)
            if (r0 == 0) goto L97
            java.lang.Object r0 = r3.get(r1)
            java.lang.String r0 = (java.lang.String) r0
            r2.userCountStr = r0
        L97:
            return r2
        L98:
            java.util.List<com.bytedance.android.livesdk.rank.model.CurrentRankItem> r0 = r2.seats
            if (r0 != 0) goto L2f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L2d
        La2:
            java.util.List<com.bytedance.android.livesdk.rank.model.CurrentRankItem> r0 = r2.ranks
            if (r0 != 0) goto L1f
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C266520APv.LIZ(com.bytedance.tools.kcp.modelx.runtime.FlexDataNode):com.bytedance.android.livesdk.rank.model.CurrentRankListResponse");
    }
}
