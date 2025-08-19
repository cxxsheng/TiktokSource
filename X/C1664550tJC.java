package X;

/* renamed from: X.0tJC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1664550tJC {
    /* JADX WARN: Removed duplicated region for block: B:12:0x0017  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x002f A[PHI: r1
      0x002f: PHI (r1v4 int) = (r1v3 int), (r1v11 int) binds: [B:25:0x002c, B:9:0x0011] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static int LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r4, X.InterfaceC1659530tB6 r5) {
        /*
            boolean r0 = X.C21629519e6.LJJJIL(r4)
            r3 = 0
            if (r0 == 0) goto L40
            if (r4 == 0) goto L3d
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r4.imageAlbumMusicInfo
            if (r0 == 0) goto L2b
            int r1 = r0.endTime
        Lf:
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r4.imageAlbumMusicInfo
            if (r0 == 0) goto L2f
            int r0 = r0.beginTime
        L15:
            if (r1 <= r0) goto L31
            if (r4 == 0) goto L27
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r4.imageAlbumMusicInfo
            if (r0 == 0) goto L27
            int r1 = r0.endTime
        L1f:
            com.ss.ugc.aweme.ImageAlbumMusicInfo r0 = r4.imageAlbumMusicInfo
            if (r0 == 0) goto L25
            int r3 = r0.beginTime
        L25:
            int r1 = r1 - r3
            return r1
        L27:
            r1 = 0
            if (r4 == 0) goto L25
            goto L1f
        L2b:
            r1 = 0
            if (r4 == 0) goto L2f
            goto Lf
        L2f:
            r0 = 0
            goto L15
        L31:
            if (r4 == 0) goto L3d
            com.ss.android.ugc.aweme.music.model.Music r0 = r4.getMusic()
            if (r0 == 0) goto L3d
            int r3 = r0.getDuration()
        L3d:
            int r1 = r3 * 1000
            return r1
        L40:
            X.1454 r1 = X.AnonymousClass1454.LIZIZ
            if (r5 == 0) goto L8a
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r5.getFeedParamP()
            if (r0 == 0) goto L8a
            java.lang.String r0 = r0.getEventType()
        L4e:
            boolean r0 = r1.LJIIJJI(r4, r0)
            if (r0 != 0) goto L61
            if (r4 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L60
            int r3 = r0.getDuration()
        L60:
            return r3
        L61:
            if (r5 == 0) goto L7d
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r5.feedPlayerContext()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LJIIJJI()
            if (r0 == 0) goto L7d
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r0 = r0.getVideoInfoProvider()
            if (r0 == 0) goto L7d
            long r1 = r0.getDuration()
            int r0 = (int) r1
            if (r0 <= 0) goto L7d
            return r0
        L7d:
            if (r4 == 0) goto L60
            com.ss.android.ugc.aweme.feed.model.Video r0 = r4.getVideo()
            if (r0 == 0) goto L60
            int r3 = r0.getDuration()
            return r3
        L8a:
            r0 = 0
            goto L4e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1664550tJC.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme, X.0tB6):int");
    }
}
