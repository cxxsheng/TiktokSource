package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.trackevent.CeContentType;

/* renamed from: X.0u2s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1692870u2s extends C03O2 {
    public final Aweme LIZJ;

    public final String LIZLLL() {
        Aweme aweme = this.LIZJ;
        if (aweme != null && aweme.isSeriesAweme()) {
            return CeContentType.SERIES.getValue();
        }
        Aweme aweme2 = this.LIZJ;
        if (aweme2 != null && aweme2.isMixAweme()) {
            return CeContentType.MIX.getValue();
        }
        Aweme aweme3 = this.LIZJ;
        if (aweme3 != null && aweme3.isCopyRightLongVideo()) {
            return CeContentType.LVIDEO.getValue();
        }
        return "null";
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0259  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0285  */
    /* JADX WARN: Removed duplicated region for block: B:170:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0356  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x011a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x013a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x017e  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0190  */
    @Override // X.C03O2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LIZIZ() {
        /*
            Method dump skipped, instructions count: 894
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692870u2s.LIZIZ():java.util.Map");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C1692870u2s(com.ss.android.ugc.aweme.feed.model.Aweme r13, java.lang.String r14) {
        /*
            r12 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            r0 = 6
            X.03O3[] r1 = new X.C03O3[r0]
            X.03O5 r2 = new X.03O5
            java.lang.String r3 = "creator_id"
            java.lang.String r4 = "group_id"
            java.lang.String r5 = "author_id"
            java.lang.String r6 = "ce_content_id"
            java.lang.String r7 = "ce_content_type"
            java.lang.String r8 = "episode_rank"
            java.lang.String r9 = "is_trailer"
            java.lang.String r10 = "ce_highlight_id"
            java.lang.String r11 = "is_charge_video_origin"
            java.lang.String[] r0 = new java.lang.String[]{r3, r4, r5, r6, r7, r8, r9, r10, r11}
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.setOf(r0)
            r2.<init>(r0)
            r6 = 0
            r1[r6] = r2
            X.03O4 r7 = new X.03O4
            r5 = 3
            java.lang.String[] r2 = new java.lang.String[r5]
            com.ss.android.ugc.aweme.payment.trackevent.CeContentType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentType.SERIES
            java.lang.String r0 = r0.getValue()
            r2[r6] = r0
            com.ss.android.ugc.aweme.payment.trackevent.CeContentType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentType.MIX
            java.lang.String r0 = r0.getValue()
            r3 = 1
            r2[r3] = r0
            com.ss.android.ugc.aweme.payment.trackevent.CeContentType r0 = com.ss.android.ugc.aweme.payment.trackevent.CeContentType.LVIDEO
            java.lang.String r0 = r0.getValue()
            r4 = 2
            r2[r4] = r0
            java.util.Set r2 = kotlin.collections.SetsKt__SetsKt.setOf(r2)
            java.lang.String r0 = "ce_content_type"
            r7.<init>(r0, r2)
            r1[r3] = r7
            X.03O6 r2 = new X.03O6
            if (r13 == 0) goto Lce
            boolean r0 = r13.isMixAweme()
            if (r0 != r3) goto Lce
            r0 = 1
        L5f:
            java.lang.String r3 = "is_playlet_compilation"
            r2.<init>(r3, r0)
            r1[r4] = r2
            X.03O6 r4 = new X.03O6
            X.0u5X r2 = X.C1694520u5X.LIZIZ
            boolean r0 = r2.LJIIIIZZ(r13)
            if (r0 == 0) goto Lb0
            boolean r0 = r2.LJI(r13)
            if (r0 != 0) goto Lb0
        L76:
            r6 = 1
        L77:
            java.lang.String r0 = "trytime"
            r4.<init>(r0, r6)
            r1[r5] = r4
            X.03O4 r5 = new X.03O4
            java.lang.String r0 = "null"
            java.lang.String r4 = "0"
            java.lang.String r2 = "1"
            java.lang.String[] r0 = new java.lang.String[]{r4, r2, r0}
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.setOf(r0)
            r5.<init>(r3, r0)
            r0 = 4
            r1[r0] = r5
            X.03O4 r3 = new X.03O4
            java.lang.String[] r0 = new java.lang.String[]{r4, r2}
            java.util.Set r2 = kotlin.collections.SetsKt__SetsKt.setOf(r0)
            java.lang.String r0 = "is_trailer"
            r3.<init>(r0, r2)
            r0 = 5
            r1[r0] = r3
            java.util.List r0 = kotlin.collections.CollectionsKt.listOf(r1)
            r12.<init>(r14, r0)
            r12.LIZJ = r13
            return
        Lb0:
            X.0u0f r2 = X.C1691500u0f.LIZIZ
            boolean r0 = r2.LJIIL(r13)
            if (r0 == 0) goto Lbf
            boolean r0 = r2.LJIIIZ(r13)
            if (r0 != 0) goto Lbf
            goto L76
        Lbf:
            X.0uAl r0 = X.C1697760uAl.LIZIZ
            boolean r0 = r0.LJI(r13)
            if (r0 == 0) goto L77
            boolean r0 = X.C1693090u3E.LJII(r13)
            if (r0 == 0) goto L77
            goto L76
        Lce:
            r0 = 0
            goto L5f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1692870u2s.<init>(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.String):void");
    }
}
