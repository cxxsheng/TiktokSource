package X;

/* renamed from: X.0cYp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1020760cYp {
    /* JADX WARN: Removed duplicated region for block: B:46:0x00cc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(X.AbstractC1022640cbr<? extends X.AbstractC1023460cdB<com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.FeedItemList>> r9, X.C1022650cbs r10) {
        /*
            if (r9 == 0) goto L108
            if (r10 == 0) goto L108
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "warm_boot_feed_reuse_enable"
            r5 = 1
            r3 = 31744(0x7c00, float:4.4483E-41)
            boolean r0 = r1.getBooleanValue(r5, r0, r3, r5)
            if (r0 == 0) goto L108
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            boolean r0 = r0.isAppBackground()
            if (r0 == 0) goto L108
            java.lang.Object r1 = r9.getData()
            com.ss.android.ugc.aweme.feed.model.FeedItemList r1 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r1
            java.util.List r4 = r9.getItems()
            int r0 = r10.LIZ
            int r2 = r0 + 1
            if (r4 == 0) goto L108
            int r0 = r4.size()
            if (r2 >= r0) goto L108
            int r0 = r4.size()
            r6 = 0
            if (r2 >= r0) goto L3f
            java.util.List r0 = r4.subList(r6, r2)
            r0.clear()
        L3f:
            int r0 = r4.size()
            if (r0 <= 0) goto L61
            java.util.Iterator r2 = r4.iterator()
        L49:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L61
            java.lang.Object r0 = r2.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L49
            boolean r0 = r0.isRelieve()
            if (r0 == 0) goto L49
            r2.remove()
            goto L49
        L61:
            int r0 = r4.size()
            r7 = 2
            if (r0 <= 0) goto L7a
            int r0 = r4.size()
            if (r0 <= r7) goto L7a
            int r0 = r4.size()
            int r0 = r0 - r7
            java.util.List r0 = r4.subList(r6, r0)
            r0.clear()
        L7a:
            if (r1 == 0) goto L88
            r1.setFromUnusedFeed(r5)
            X.0ccl r0 = X.C1023200ccl.LIZIZ
            X.0iIp r0 = r0.LIZ()
            r0.LIZIZ(r1)
        L88:
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r8 = "enable_preload_more_video_cover"
            int r0 = r0.getIntValue(r5, r8, r3, r6)
            r2 = 3
            if (r0 == r5) goto Lf4
            if (r0 == r2) goto Lf4
            com.bytedance.ies.abmock.ABManager r1 = com.bytedance.ies.abmock.ABManager.getInstance()
            java.lang.String r0 = "enable_preload_video_cover"
            int r0 = r1.getIntValue(r5, r0, r3, r6)
            if (r0 != r7) goto Lc6
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lc6
            java.lang.Object r0 = r4.get(r6)
            java.util.List r10 = java.util.Collections.singletonList(r0)
            if (r10 == 0) goto Lc6
        Lb3:
            boolean r0 = r10.isEmpty()
            if (r0 != 0) goto Lc6
            java.util.concurrent.ExecutorService r9 = com.ss.android.ugc.aweme.thread.ThreadPoolHelper.getIOExecutor()
            Y.ARunnableS340S0100000_1 r1 = new Y.ARunnableS340S0100000_1
            r0 = 2
            r1.<init>(r10, r0)
            r9.execute(r1)
        Lc6:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto L105
            com.bytedance.ies.abmock.ABManager r0 = com.bytedance.ies.abmock.ABManager.getInstance()
            int r0 = r0.getIntValue(r5, r8, r3, r6)
            if (r0 == r7) goto Ld9
            if (r0 == r2) goto Ld9
            r5 = 0
        Ld9:
            r2 = 819200(0xc8000, double:4.047386E-318)
            if (r5 == 0) goto Lfa
            java.util.Iterator r1 = r4.iterator()
        Le2:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L105
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto Le2
            X.C13S7.LJIIJ(r2, r0)
            goto Le2
        Lf4:
            java.util.ArrayList r10 = new java.util.ArrayList
            r10.<init>(r4)
            goto Lb3
        Lfa:
            java.lang.Object r0 = r4.get(r6)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L105
            X.C13S7.LJIIJ(r2, r0)
        L105:
            com.ss.android.ugc.aweme.experiment.WarmBootPreloadImageAB.LIZ(r4)
        L108:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1020760cYp.LIZ(X.0cbr, X.0cbs):void");
    }
}
