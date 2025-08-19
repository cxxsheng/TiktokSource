package X;

import android.text.TextUtils;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.ss.ttvideoengine.model.VideoModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0726, reason: invalid class name */
/* loaded from: classes34.dex */
public final class AnonymousClass0726 implements AnonymousClass0725 {
    public final C071I LIZ;
    public final long LIZIZ;
    public VideoModel LIZJ;
    public String LIZLLL;

    @Override // X.AnonymousClass0725
    public final long id() {
        return this.LIZIZ;
    }

    @Override // X.AnonymousClass0725
    public final boolean LIZIZ() {
        return this.LIZ.LJIILLIIL;
    }

    @Override // X.AnonymousClass0725
    public final String LIZ() {
        String str = this.LIZLLL;
        if (str.length() <= 0) {
            LJFF();
            return this.LIZLLL;
        }
        return str;
    }

    @Override // X.AnonymousClass0725
    public final VideoModel LIZLLL() {
        VideoModel videoModel = this.LIZJ;
        if (videoModel == null) {
            LJFF();
            return this.LIZJ;
        }
        return videoModel;
    }

    /* JADX WARN: Removed duplicated region for block: B:6:0x000b A[PHI: r1
      0x000b: PHI (r1v1 com.ss.ttvideoengine.model.VideoModel) = (r1v0 com.ss.ttvideoengine.model.VideoModel), (r1v5 com.ss.ttvideoengine.model.VideoModel) binds: [B:3:0x0002, B:5:0x0009] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AnonymousClass0725
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r2 = this;
            com.ss.ttvideoengine.model.VideoModel r1 = r2.LIZJ
            if (r1 != 0) goto Lb
            r2.LJFF()
            com.ss.ttvideoengine.model.VideoModel r1 = r2.LIZJ
            if (r1 == 0) goto L18
        Lb:
            r0 = 2
            java.lang.String r1 = r1.getVideoRefStr(r0)
            if (r1 == 0) goto L18
            int r0 = r1.length()
            if (r0 != 0) goto L20
        L18:
            X.071I r0 = r2.LIZ
            java.lang.String r1 = r0.LJJ
            if (r1 != 0) goto L20
            java.lang.String r1 = ""
        L20:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0726.LIZJ():java.lang.String");
    }

    public final void LJFF() {
        C073D c073dLIZIZ;
        C071I c071i = this.LIZ;
        String strLIZJ = c071i.LJIL;
        if (strLIZJ == null) {
            Episode episode = c071i.LJIIJJI;
            if (episode != null) {
                strLIZJ = episode.getPlayVideoModel();
            } else {
                strLIZJ = null;
            }
        }
        if (TextUtils.isEmpty(strLIZJ) && this.LIZ.LIZIZ != 0) {
            C071T c071tLIZLLL = C1739306km.LIZLLL();
            if (c071tLIZLLL != null && (c073dLIZIZ = c071tLIZLLL.LIZIZ()) != null) {
                strLIZJ = c073dLIZIZ.LIZJ(this.LIZ.LIZIZ);
            } else {
                return;
            }
        }
        if (strLIZJ != null && !TextUtils.isEmpty(strLIZJ)) {
            this.LIZLLL = strLIZJ;
            VideoModel videoModelLJ = AnonymousClass0732.LJ(strLIZJ);
            if (videoModelLJ != null) {
                this.LIZJ = videoModelLJ;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0033  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x009c A[PHI: r18
      0x009c: PHI (r18v1 boolean) = (r18v0 boolean), (r18v3 boolean), (r18v3 boolean) binds: [B:39:0x007b, B:41:0x0085, B:43:0x008b] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00b6 A[PHI: r6
      0x00b6: PHI (r6v1 com.ss.ttvideoengine.model.VideoModel) = (r6v0 com.ss.ttvideoengine.model.VideoModel), (r6v2 com.ss.ttvideoengine.model.VideoModel) binds: [B:15:0x0031, B:17:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00c2 A[PHI: r7
      0x00c2: PHI (r7v1 long) = (r7v0 long), (r7v3 long), (r7v3 long) binds: [B:54:0x00be, B:10:0x0026, B:12:0x002a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.AnonymousClass0725
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AnonymousClass0724 LJ() {
        /*
            r20 = this;
            r5 = r20
            long r0 = r5.LIZIZ
            X.06j6 r9 = com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil.LIZ(r0)
            X.071I r4 = r5.LIZ
            X.071J r2 = r4.LJIIIIZZ
            long r12 = r2.LJII
            r3 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r3
            long r12 = r12 * r0
            long r14 = r2.LJIIIIZZ
            long r14 = r14 * r0
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r4 = r4.LJIIJJI
            if (r4 == 0) goto Lbc
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo r2 = r4.video
            if (r2 == 0) goto Lbc
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo$StartLocation r2 = r2.startPosition
            if (r2 == 0) goto Lbc
            long r7 = r2.time
            long r7 = r7 * r0
        L24:
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo r2 = r4.video
            if (r2 == 0) goto Lc2
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo$StartLocation r2 = r2.startPosition
            if (r2 == 0) goto Lc2
            long r10 = r2.loc
            long r10 = r10 * r0
        L2f:
            com.ss.ttvideoengine.model.VideoModel r6 = r5.LIZJ
            if (r6 != 0) goto Lb6
            r5.LJFF()
            com.ss.ttvideoengine.model.VideoModel r6 = r5.LIZJ
            if (r6 != 0) goto Lb6
            r16 = 0
        L3c:
            int r16 = r16 * r3
            X.071I r2 = r5.LIZ
            com.bytedance.android.livesdkapi.depend.model.live.episode.Episode r2 = r2.LJIIJJI
            if (r2 == 0) goto Lb3
            com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo r2 = r2.video
            if (r2 == 0) goto Lb3
            com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayStreamUrl r2 = r2.replayStreamUrl
            if (r2 == 0) goto Lb3
            long r2 = r2.playAlignOffset
        L4e:
            long r2 = r2 * r0
            int r0 = (int) r2
            r2 = 1
            if (r4 == 0) goto L79
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode> r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode.class
            X.17yn r1 = r4.castToOrNull(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode) r1
            if (r1 == 0) goto L79
            boolean r1 = r1.isPaidReplay()
            if (r1 != r2) goto L79
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode> r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode.class
            X.17yn r1 = r4.castToOrNull(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode) r1
            if (r1 == 0) goto L9f
            com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo r1 = r1.getReplayPaidInfo()
            if (r1 == 0) goto L9f
            int r1 = r1.getDelivery()
            if (r1 != r2) goto L9f
        L79:
            r18 = 1
            if (r4 == 0) goto L9c
        L7d:
            java.lang.Class<com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode> r1 = com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode.class
            X.17yn r1 = r4.castToOrNull(r1)
            com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode r1 = (com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode) r1
            if (r1 == 0) goto L9c
            com.bytedance.android.livesdkapi.depend.model.live.episode.ReplayPaidInfo r1 = r1.getReplayPaidInfo()
            if (r1 == 0) goto L9c
            long r1 = r1.getFreeDuration()
            java.lang.Long r19 = java.lang.Long.valueOf(r1)
        L95:
            r17 = r0
            X.0724 r0 = X.AnonymousClass0732.LIZIZ(r7, r9, r10, r12, r14, r16, r17, r18, r19)
            return r0
        L9c:
            r19 = 0
            goto L95
        L9f:
            X.071I r1 = r5.LIZ
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r1.LIZLLL
            X.07PA r3 = X.C07NN.LIZLLL(r1)
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r2 = com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum.SUBSCRIBE_REPLAY_ROOM
            r1 = 0
            boolean r1 = r3.Dg(r2, r1)
            if (r1 != 0) goto L79
            r18 = 0
            goto L7d
        Lb3:
            r2 = 0
            goto L4e
        Lb6:
            r2 = 3
            int r16 = r6.getVideoRefInt(r2)
            goto L3c
        Lbc:
            r7 = 0
            if (r4 == 0) goto Lc2
            goto L24
        Lc2:
            r10 = -1
            goto L2f
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass0726.LJ():X.0724");
    }

    public AnonymousClass0726(long j, C071I session) {
        Intrinsics.checkNotNullParameter(session, "session");
        this.LIZ = session;
        this.LIZIZ = j;
        this.LIZLLL = "";
    }
}
