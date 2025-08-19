package X;

/* renamed from: X.1De8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2264891De8 {
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(final int r7, com.ss.android.ugc.aweme.feed.model.Aweme r8) {
        /*
            long r1 = android.os.SystemClock.uptimeMillis()
            java.lang.String r4 = "/aweme/v1/long/video/aweme/list"
            r3 = 0
            java.lang.String r0 = "start"
            X.C2264761Ddv.LJ(r3, r4, r0, r3, r3)
            if (r8 == 0) goto L5d
            com.ss.ugc.aweme.LVideoBriefStruct r3 = r8.lvideoBrief
            if (r3 == 0) goto L5d
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r3.albumInfo
            if (r0 == 0) goto L5d
            java.lang.String r6 = r0.albumId
            if (r6 == 0) goto L5d
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r3.episodeInfo
            r4 = 0
            if (r0 == 0) goto L65
            int r0 = r0.rank
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L65
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r8.lvideoBrief
            if (r0 == 0) goto L35
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r0.albumInfo
            if (r0 == 0) goto L35
            int r0 = r0.episodeUpdateAt
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
        L35:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r4)
            if (r0 == 0) goto L3c
            return
        L3c:
            int r0 = r3.intValue()
            if (r0 <= 0) goto L65
            r0 = 2
            if (r7 != r0) goto L5e
            int r5 = r3.intValue()
        L49:
            com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi$Api r4 = com.ss.android.ugc.aweme.projectscreen_impl.inner.net.CastInnerFeedApi.LIZ()
            java.lang.String r3 = ""
            r0 = 10
            com.bytedance.retrofit2.Call r3 = r4.getLongVideoCastAwemes(r6, r3, r5, r0)
            X.1De3 r0 = new X.1De3
            r0.<init>()
            r3.enqueue(r0)
        L5d:
            return
        L5e:
            int r0 = r3.intValue()
            int r5 = r0 + (-1)
            goto L49
        L65:
            r5 = 0
            goto L49
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2264891De8.LIZ(int, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
