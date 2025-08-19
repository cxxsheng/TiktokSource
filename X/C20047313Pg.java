package X;

/* renamed from: X.13Pg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20047313Pg {
    /* JADX WARN: Removed duplicated region for block: B:31:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0092 A[PHI: r3
      0x0092: PHI (r3v4 X.13OG) = (r3v10 X.13OG), (r3v11 X.13OG), (r3v12 X.13OG), (r3v13 X.13OG), (r3v6 X.13OG), (r3v6 X.13OG) binds: [B:17:0x0048, B:19:0x004e, B:21:0x0054, B:23:0x005a, B:25:0x0060, B:38:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.video.urlselector.VideoResolution LIZ(com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r5 = X.C13S7.LIZIZ(r5)
            if (r5 != 0) goto L9
            com.ss.android.ugc.aweme.video.urlselector.VideoResolution r0 = com.ss.android.ugc.aweme.video.urlselector.VideoResolution.VKnown
            return r0
        L9:
            X.13OA r4 = new X.13OA
            r4.<init>()
            r4.LIZ = r5
            r2 = 0
            r4.LIZIZ = r2
            r0 = 1
            r4.LIZJ = r0
            r4.LJIIIIZZ = r2
            r4.LJ = r0
            r4.LJII = r0
            boolean r0 = r5.hasValidDash()
            r3 = 0
            if (r0 == 0) goto L3e
            com.ss.android.ugc.playerkit.simapicommon.model.SimDashVideoInfo r1 = r5.getDashVideoInfo()
            if (r1 == 0) goto L96
            java.lang.String r0 = r1.getVideoModelStrDirectly()
        L2d:
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L3e
            com.ss.ttvideoengine.model.VideoModel r1 = com.ss.android.ugc.aweme.video.simplayer.tt.DashPlayHelper.LIZIZ(r1)
            X.13R3 r0 = new X.13R3
            r0.<init>(r1)
            r4.LIZLLL = r0
        L3e:
            boolean r0 = r5.hasValidDash()
            if (r0 == 0) goto L98
            X.13Sv r0 = X.C01VX.LIZ()
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.simkit.ISimKitConfig r0 = r0.getConfig()
            if (r0 == 0) goto L92
            com.ss.android.ugc.aweme.video.config.ISimPlayerConfig r0 = r0.getSimPlayerConfig()
            if (r0 == 0) goto L92
            X.13Pi r0 = r0.createVideoUrlProcessor()
            if (r0 == 0) goto L92
            X.13OG r3 = r0.LIZJ(r4)
            if (r3 == 0) goto L92
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = r3.LIZ
            if (r0 == 0) goto L89
            int r1 = r0.getVideoWidth()
        L6a:
            com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate r0 = r3.LIZ
            if (r0 == 0) goto L80
            int r2 = r0.getVideoHeight()
        L72:
            int r1 = java.lang.Math.min(r1, r2)
            X.03A7 r0 = com.ss.android.ugc.aweme.video.urlselector.VideoResolution.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.video.urlselector.VideoResolution r0 = X.C03A7.LIZ(r1)
            return r0
        L80:
            com.ss.android.ugc.aweme.player.sdk.model.IResolution r0 = r3.LJ
            if (r0 == 0) goto L72
            int r2 = r0.getResolutionInt()
            goto L72
        L89:
            com.ss.android.ugc.aweme.player.sdk.model.IResolution r0 = r3.LJ
            if (r0 == 0) goto L92
            int r1 = r0.getResolutionInt()
            goto L6a
        L92:
            r1 = 0
            if (r3 == 0) goto L72
            goto L6a
        L96:
            r0 = r3
            goto L2d
        L98:
            X.13Sv r0 = X.C01VX.LIZ()
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.simkit.ISimKitConfig r0 = r0.getConfig()
            if (r0 == 0) goto Ld0
            com.ss.android.ugc.aweme.video.config.ISimPlayerConfig r0 = r0.getSimPlayerConfig()
            if (r0 == 0) goto Ld0
            X.13Pi r0 = r0.createVideoUrlProcessor()
            if (r0 == 0) goto Ld0
            X.13O3 r3 = r0.LJI(r4)
            if (r3 == 0) goto Ld0
            X.13Oh r0 = r3.LIZLLL
            if (r0 == 0) goto Ld0
            int r1 = r0.LJIIL
        Lbc:
            X.13Oh r0 = r3.LIZLLL
            if (r0 == 0) goto Lc2
            int r2 = r0.LJIILIIL
        Lc2:
            int r1 = java.lang.Math.min(r1, r2)
            X.03A7 r0 = com.ss.android.ugc.aweme.video.urlselector.VideoResolution.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.video.urlselector.VideoResolution r0 = X.C03A7.LIZ(r1)
            return r0
        Ld0:
            r1 = 0
            if (r3 == 0) goto Lc2
            goto Lbc
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20047313Pg.LIZ(com.ss.android.ugc.aweme.feed.model.Aweme):com.ss.android.ugc.aweme.video.urlselector.VideoResolution");
    }
}
