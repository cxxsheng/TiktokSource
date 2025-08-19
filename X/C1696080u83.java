package X;

/* renamed from: X.0u83, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1696080u83 {
    /* JADX WARN: Removed duplicated region for block: B:45:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.feed.model.Aweme LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam r4, com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam r5, com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel r6) {
        /*
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r3 = r4.getAid()
            r2 = 0
            if (r3 == 0) goto L99
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = X.C1696090u84.LIZ
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.getAid()
        L14:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto L99
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = X.C1696090u84.LIZ
        L1c:
            X.C1696090u84.LIZ = r2
            if (r4 != 0) goto L5e
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r0 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAwemeById(r3)
            if (r4 == 0) goto L33
            boolean r0 = r4.isAd()
            r0 = r0 ^ 1
            if (r0 == 0) goto L33
        L32:
            return r4
        L33:
            r4 = r2
            if (r5 == 0) goto L94
            java.lang.String r0 = r5.getHighlighAwemeId()
            if (r0 == 0) goto L73
            com.ss.android.ugc.aweme.awemeservice.api.IAwemeService r1 = com.ss.android.ugc.aweme.awemeservice.AwemeService.LJIJI()
            java.lang.String r0 = r5.getHighlighAwemeId()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r1.getAwemeById(r0)
            if (r1 == 0) goto L72
            boolean r0 = r1.isAd()
            r0 = r0 ^ 1
            if (r0 == 0) goto L72
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r1.m838clone()
            if (r4 == 0) goto L72
            r4.seriesHighlight = r2
            r4.setAid(r3)
            return r4
        L5e:
            if (r5 == 0) goto L32
            java.lang.String r0 = r5.getHighlighAwemeId()
            if (r0 == 0) goto L32
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r4.m838clone()
            if (r4 == 0) goto L72
            r4.seriesHighlight = r2
            r4.setAid(r3)
            return r4
        L72:
            r4 = r2
        L73:
            if (r5 == 0) goto L94
            java.lang.String r1 = r5.getEnterMethod()
        L79:
            java.lang.String r0 = "feed_watch_free"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L32
            boolean r0 = com.ss.android.ugc.aweme.playlet.experiment.PlayletFeedFreeBtnPreload.LIZ()
            if (r0 == 0) goto L32
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.playlet.preload.FeedFreeBtnPreload.LIZ
            if (r6 == 0) goto L8f
            java.lang.String r2 = r6.Ul1()
        L8f:
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = com.ss.android.ugc.aweme.playlet.preload.FeedFreeBtnPreload.LIZ(r3, r2)
            return r4
        L94:
            r1 = r2
            goto L79
        L96:
            r0 = r2
            goto L14
        L99:
            r4 = r2
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1696080u83.LIZ(com.ss.android.ugc.aweme.feed.param.FeedParam, com.ss.android.ugc.aweme.playlet.model.PlayletVideoParam, com.ss.android.ugc.aweme.playlet.pocket.SeriesViewModel):com.ss.android.ugc.aweme.feed.model.Aweme");
    }
}
