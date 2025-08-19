package X;

/* renamed from: X.0l7t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1350020l7t {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:22:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r8, com.ss.android.ugc.aweme.feed.model.VideoItemParams r9) {
        /*
            r7 = 0
            if (r9 != 0) goto L4
            return r7
        L4:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForDuration.LIZ
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForDuration.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            java.lang.String r4 = "homepage_hot"
            r3 = 1
            if (r0 == 0) goto L79
            java.lang.String r0 = r9.getEventType()
            if (r0 == 0) goto L79
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L79
            if (r8 == 0) goto L79
            java.lang.Integer r0 = r8.duration
            if (r0 == 0) goto L79
            int r2 = r0.intValue()
            java.lang.StringBuilder r6 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "isTooLong() called 当前长度 "
            r6.append(r0)
            r6.append(r2)
            r5 = 32
            r6.append(r5)
            kotlin.Lazy r1 = com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForDuration.LIZIZ
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 * 1000
            r6.append(r0)
            r6.append(r5)
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 * 1000
            if (r2 <= r0) goto L77
            r0 = 1
        L61:
            r6.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r6)
            java.lang.Object r0 = r1.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 * 1000
            if (r2 <= r0) goto L79
        L75:
            r7 = 1
        L76:
            return r7
        L77:
            r0 = 0
            goto L61
        L79:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForUsage.LIZ
            java.lang.String r0 = r9.getEventType()
            if (r0 == 0) goto L76
            boolean r0 = r0.equals(r4)
            if (r0 == 0) goto L76
            if (r8 == 0) goto L76
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForUsage.LIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)
            boolean r0 = r8.isAd()
            if (r0 == 0) goto Lad
            com.ss.android.ugc.aweme.feed.model.AwemeRawAd r0 = com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions.LIZIZ(r8)
            if (r0 == 0) goto Lad
            boolean r0 = r0.isHardAd()
            if (r0 != r3) goto Lad
            goto L75
        Lad:
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.feed.quick.uimodule.music.FeedMusicHideForUsage.LIZIZ
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            int r1 = r0.intValue()
            r0 = 2
            if (r1 != r0) goto L76
            X.0l3u r0 = X.C1347550l3u.LIZ
            r0.getClass()
            com.ss.android.ugc.aweme.util.MusicCoverUnavailableReason r2 = X.C1347550l3u.LIZJ(r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "开始检查 shouldHide() called with: aweme = "
            r1.append(r0)
            com.ss.android.ugc.aweme.profile.model.User r0 = r8.getAuthor()
            if (r0 == 0) goto Led
            java.lang.String r0 = r0.getNickname()
        Ld8:
            r1.append(r0)
            java.lang.String r0 = ", params = "
            r1.append(r0)
            r1.append(r2)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            boolean r0 = X.C1347550l3u.LJFF(r2)
            if (r0 != 0) goto L76
            goto L75
        Led:
            r0 = 0
            goto Ld8
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1350020l7t.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams):boolean");
    }
}
