package X;

/* renamed from: X.1Ajx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2192061Ajx {
    /* JADX WARN: Removed duplicated region for block: B:14:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String LIZIZ(com.ss.android.ugc.aweme.player.player.PageContext r1) {
        /*
            if (r1 == 0) goto L28
            com.ss.android.ugc.aweme.dsp.MDPageKey r0 = r1.b
            if (r0 == 0) goto L28
            X.1Aib r0 = X.C2191621AjF.LIZLLL(r0)
            if (r0 == 0) goto L26
            boolean r0 = r0.LJ
            java.lang.Boolean r1 = java.lang.Boolean.valueOf(r0)
        L12:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L28
            X.1AkT r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.LIBRARY
        L21:
            java.lang.String r0 = r0.getSceneName()
            return r0
        L26:
            r1 = 0
            goto L12
        L28:
            X.1AkT r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.Companion
            r0.getClass()
            com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName r0 = com.ss.android.ugc.aweme.dsp.luna.MiniLunaSceneName.USER
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2192061Ajx.LIZIZ(com.ss.android.ugc.aweme.player.player.PageContext):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams LIZ(com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource r18, com.ss.android.ugc.aweme.player.queue.PlayMode r19, java.lang.String r20, java.lang.Boolean r21, java.lang.String r22) {
        /*
            java.lang.String r0 = "<this>"
            r3 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r0)
            com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable r1 = r3.getLunaOriginData()
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable
            if (r0 == 0) goto L89
            r2 = r1
            com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable r2 = (com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable) r2
            com.ss.android.ugc.aweme.miniluna.idl.media.Track r0 = r2.getTrack()
            boolean r0 = r0.isExpired()
            if (r0 != 0) goto La3
            com.ss.android.ugc.aweme.miniluna.idl.media.Track r0 = r2.getTrack()
            int r4 = r0.getPreRiskResult()
        L24:
            boolean r0 = X.C2193281Alv.LIZJ(r3)
            if (r0 == 0) goto L86
            java.lang.String r5 = "douyin_test_play"
        L2c:
            X.1AeA r2 = com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType.Companion
            java.lang.String r0 = r3.LIZLLL
            r2.getClass()
            com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaType r0 = X.C2188471AeA.LIZ(r0)
            java.lang.String r11 = ""
            if (r0 == 0) goto L84
            java.lang.String r6 = X.C2188451Ae8.LIZ(r0)
        L3f:
            java.lang.String r7 = r3.LIZLLL
            if (r7 != 0) goto L44
            r7 = r11
        L44:
            java.lang.String r8 = r1.getOriginalID()
            java.lang.String r9 = r3.getId()
            java.lang.String r10 = java.lang.String.valueOf(r4)
            java.lang.String r0 = r1.getGroupPaymentLevel()
            if (r0 == 0) goto L57
            r11 = r0
        L57:
            if (r21 == 0) goto L7f
            boolean r12 = r21.booleanValue()
        L5d:
            if (r19 == 0) goto L7d
            java.lang.String r13 = X.C2194691AoC.LJFF(r19)
        L63:
            java.lang.String r15 = r1.getGroupPlayableLevel()
            java.lang.String r16 = r1.getGroupDownloadLevel()
            java.lang.String r18 = X.C2194531Anw.LJ(r1)
            java.util.List r19 = r1.getArtistIds()
            com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams r4 = new com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams
            r17 = r22
            r14 = r20
            r4.<init>(r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            return r4
        L7d:
            r13 = 0
            goto L63
        L7f:
            boolean r12 = X.C2193501AmH.LIZIZ(r1)
            goto L5d
        L84:
            r6 = r11
            goto L3f
        L86:
            java.lang.String r5 = "douyin+luna_streaming"
            goto L2c
        L89:
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable
            if (r0 == 0) goto La3
            r2 = r1
            com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable r2 = (com.ss.android.ugc.aweme.miniluna.idl.media.VideoPlayable) r2
            com.ss.android.ugc.aweme.miniluna.idl.media.Video r0 = r2.getVideo()
            boolean r0 = r0.isExpired()
            if (r0 != 0) goto La3
            com.ss.android.ugc.aweme.miniluna.idl.media.Video r0 = r2.getVideo()
            int r4 = r0.getPreRiskResult()
            goto L24
        La3:
            r4 = -1
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2192061Ajx.LIZ(com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource, com.ss.android.ugc.aweme.player.queue.PlayMode, java.lang.String, java.lang.Boolean, java.lang.String):com.ss.android.ugc.aweme.dsp.common.utils.MiniLunaPlayParams");
    }
}
