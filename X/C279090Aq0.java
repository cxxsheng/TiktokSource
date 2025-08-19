package X;

/* renamed from: X.0Aq0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C279090Aq0 {
    /* JADX WARN: Removed duplicated region for block: B:37:0x00db  */
    /* JADX WARN: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(java.util.Map r10, X.C279140Aq5 r11) {
        /*
            android.os.SystemClock.elapsedRealtime()
            java.lang.System.currentTimeMillis()
            X.0ArX r0 = X.InterfaceC279100Aq1.LIZ
            r0.getClass()
            X.0Arb<com.bytedance.android.livelite.feed.LiveFeedUrlLiveMergeClickConfig> r0 = X.C280040ArX.LIZIZ
            java.lang.Object r0 = r0.LIZ()
            com.bytedance.android.livelite.feed.LiveFeedUrlLiveMergeClickConfig r0 = (com.bytedance.android.livelite.feed.LiveFeedUrlLiveMergeClickConfig) r0
            java.lang.String r6 = r0.getLiveFeedUrl()
            boolean r0 = android.text.TextUtils.isEmpty(r6)
            if (r0 == 0) goto L1f
            java.lang.String r6 = "https://webcast-open.douyin.com/webcast/content_open/feed/?is_draw=1&channel_id=160001"
        L1f:
            r2 = r10
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r1 = "enter_from_merge"
            boolean r0 = r2.containsKey(r1)
            if (r0 == 0) goto L69
            java.lang.Object r3 = r2.get(r1)
            java.lang.String r3 = (java.lang.String) r3
        L30:
            r2 = r10
            java.util.HashMap r2 = (java.util.HashMap) r2
            java.lang.String r1 = "enter_method"
            boolean r0 = r2.containsKey(r1)
            if (r0 == 0) goto L66
            java.lang.Object r5 = r2.get(r1)
            java.lang.String r5 = (java.lang.String) r5
        L41:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            r1.append(r3)
            java.lang.String r0 = "-"
            r1.append(r0)
            r1.append(r5)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r4 = "1"
            if (r11 == 0) goto Lc2
            java.lang.String r9 = r11.LIZ
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "channelId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.String r8 = "channel_id"
            goto L6c
        L66:
            java.lang.String r5 = "live_cover"
            goto L41
        L69:
            java.lang.String r3 = "live_merge"
            goto L30
        L6c:
            android.net.Uri r7 = android.net.Uri.parse(r6)     // Catch: java.lang.Exception -> Lb5
            java.util.Set r1 = r7.getQueryParameterNames()     // Catch: java.lang.Exception -> Lb5
            android.net.Uri$Builder r0 = r7.buildUpon()     // Catch: java.lang.Exception -> Lb5
            android.net.Uri$Builder r6 = r0.clearQuery()     // Catch: java.lang.Exception -> Lb5
            java.util.Iterator r3 = r1.iterator()     // Catch: java.lang.Exception -> Lb5
            r2 = 0
        L81:
            boolean r0 = r3.hasNext()     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto La4
            java.lang.Object r1 = r3.next()     // Catch: java.lang.Exception -> Lb5
            java.lang.String r1 = (java.lang.String) r1     // Catch: java.lang.Exception -> Lb5
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L94
            r2 = 1
        L94:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r8)     // Catch: java.lang.Exception -> Lb5
            if (r0 == 0) goto L9c
            r0 = r9
            goto La0
        L9c:
            java.lang.String r0 = r7.getQueryParameter(r1)     // Catch: java.lang.Exception -> Lb5
        La0:
            r6.appendQueryParameter(r1, r0)     // Catch: java.lang.Exception -> Lb5
            goto L81
        La4:
            if (r2 != 0) goto La9
            r6.appendQueryParameter(r8, r9)     // Catch: java.lang.Exception -> Lb5
        La9:
            android.net.Uri r0 = r6.build()     // Catch: java.lang.Exception -> Lb5
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Exception -> Lb5
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Exception -> Lb5
            goto Lbf
        Lb5:
            r3 = move-exception
            java.lang.String r2 = "repqpar"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "c.b.a.liv12.f.url12"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r4)
        Lbf:
            java.lang.String r3 = "live_merge_task"
            goto Lc4
        Lc2:
            if (r3 == 0) goto Lce
        Lc4:
            com.bytedance.android.livelite.feed.LiveFeedType r0 = com.bytedance.android.livelite.feed.LiveFeedType.INNER_FLOW
            com.bytedance.android.livelite.feed.LiveFeedDynamic r0 = X.C279070Apy.LIZ(r3, r5, r0)
            java.lang.String r6 = r0.getLiveFeedUrl()
        Lce:
            android.text.TextUtils.isEmpty(r6)
            java.util.HashMap r10 = (java.util.HashMap) r10
            java.lang.String r1 = "force_is_draw"
            boolean r0 = r10.containsKey(r1)
            if (r0 == 0) goto Le5
            java.lang.Object r0 = r10.get(r1)
            r4.equals(r0)
            r10.remove(r1)
        Le5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C279090Aq0.LIZ(java.util.Map, X.0Aq5):void");
    }
}
