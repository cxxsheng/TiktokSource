package X;

import Y.AContinuationS664S0100000_13;
import androidx.fragment.app.FragmentActivity;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.AVMusic;
import com.ss.android.ugc.aweme.shortvideo.cut.model.StickPointVideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.model.VideoSegment;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler;
import com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter;
import com.ss.android.ugc.tools.utils.FileUtils;
import com.ss.android.vesdk.clipparam.VEAlgorithmPath;
import com.ss.android.vesdk.clipparam.VEClipAlgorithmParam;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0S6d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C720040S6d {
    public final FragmentActivity LIZ;
    public final InterfaceC720080S6h LIZIZ;
    public final C720050S6e LIZJ;
    public final C1AM7 LIZLLL;
    public final CompositeDisposable LJ;
    public AVMusic LJFF;
    public long LJI;

    public final void LIZIZ(final int i, AVMusic aVMusic) {
        CompositeDisposable compositeDisposable = C1879590yu2.LIZ;
        Disposable disposableLIZJ = C1879590yu2.LIZJ(this.LIZ, aVMusic, new InterfaceC1879520ytv() { // from class: X.0S6g
            @Override // X.InterfaceC1879520ytv
            public final void LIZIZ(AVMusic aVMusic2, boolean z) {
                if (!z) {
                    this.LIZ.LIZIZ.H();
                    this.LIZ.LIZIZ.showLoading(false);
                }
                this.LIZ.LIZIZ.LLLLLILLIL(z);
            }

            @Override // X.InterfaceC1879520ytv
            public final void LIZ(AVMusic aVMusic2, boolean z) {
                C0S6S c0s6s = C0S6S.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("algorithmDownloadFinish ");
                sb.append(z);
                C1G59.LJIILIIL(c0s6s, StringBuilderCache.release(sb));
                boolean z2 = false;
                if (z) {
                    final C720040S6d c720040S6d = this.LIZ;
                    int i2 = i;
                    c720040S6d.getClass();
                    C1G59.LJIILIIL(c0s6s, "startDefaultMusicSync start");
                    c720040S6d.LJFF = aVMusic2;
                    C720050S6e c720050S6e = c720040S6d.LIZJ;
                    if (i2 != 0) {
                        z2 = true;
                    }
                    c720050S6e.LJIIIZ(aVMusic2, 2, i2, z2, new InterfaceC546680LPj() { // from class: X.0S6i
                        public final /* synthetic */ boolean LIZIZ = true;

                        @Override // X.InterfaceC546680LPj
                        public final void onFailed() {
                            C1G59.LJIILIIL(C0S6S.LIZIZ, "startDefaultMusicSync fail");
                            c720040S6d.LIZIZ.H();
                            c720040S6d.LIZIZ.showLoading(false);
                            c720040S6d.LIZIZ.LLJILJIL(false);
                        }

                        @Override // X.InterfaceC546680LPj
                        public final void LIZ(int i3) {
                            C1G59.LJIILIIL(C0S6S.LIZIZ, "startDefaultMusicSync onSucc");
                            c720040S6d.LIZIZ.k0();
                            c720040S6d.LIZIZ.showLoading(false);
                            c720040S6d.LIZIZ.F(i3);
                            c720040S6d.LIZIZ.LLJJJIL(this.LIZIZ);
                            c720040S6d.LIZIZ.LLJILJIL(true);
                        }
                    });
                } else {
                    this.LIZ.LIZIZ.H();
                    this.LIZ.LIZIZ.showLoading(false);
                }
                this.LIZ.LIZIZ.LJJJJLL(z);
            }
        });
        if (disposableLIZJ != null) {
            CompositeDisposable compositeDisposable2 = this.LJ;
            if (!compositeDisposable2.isDisposed()) {
                compositeDisposable2.add(disposableLIZJ);
            }
        }
    }

    public final void LIZJ(int i, AVMusic aVMusic) {
        if (aVMusic == null) {
            LJII();
            LJFF();
            this.LIZIZ.t();
            this.LIZIZ.LLJJJIL(true);
            return;
        }
        C1900810zSG.LJIIIIZZ(aVMusic);
        LIZIZ(i, aVMusic);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0S6e] */
    public C720040S6d(FragmentActivity activity, InterfaceC720080S6h editMusicSyncProvider) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(editMusicSyncProvider, "editMusicSyncProvider");
        this.LIZ = activity;
        this.LIZIZ = editMusicSyncProvider;
        this.LIZJ = new StickPointVideoPresenter() { // from class: X.0S6e
            @Override // com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter
            public final void LJ(int i, List videoSegments, List veClipAlgorithmParams) {
                boolean zLIZ;
                Intrinsics.checkNotNullParameter(videoSegments, "videoSegments");
                Intrinsics.checkNotNullParameter(veClipAlgorithmParams, "veClipAlgorithmParams");
                Iterator it = videoSegments.iterator();
                while (it.hasNext()) {
                    VideoSegment videoSegment = (VideoSegment) it.next();
                    Iterator it2 = veClipAlgorithmParams.iterator();
                    while (it2.hasNext()) {
                        VEClipAlgorithmParam vEClipAlgorithmParam = (VEClipAlgorithmParam) it2.next();
                        if (vEClipAlgorithmParam.index == videoSegment.a) {
                            StickPointVideoPresenter.LJI(vEClipAlgorithmParam, videoSegment);
                            StickPointVideoSegment stickPointVideoSegment = videoSegment.p;
                            long j = 0;
                            if (stickPointVideoSegment == null) {
                                if (i == 5) {
                                    j = vEClipAlgorithmParam.trimIn;
                                }
                                videoSegment.p = new StickPointVideoSegment(videoSegment.a, j, vEClipAlgorithmParam.range, videoSegment.c);
                                InterfaceC720030S6c interfaceC720030S6c = this.LIZLLL;
                                if (interfaceC720030S6c != null) {
                                    zLIZ = interfaceC720030S6c.LIZ();
                                } else {
                                    zLIZ = false;
                                }
                                videoSegment.q = zLIZ;
                            } else if (i == 5) {
                                stickPointVideoSegment.resetVideoStartTime(vEClipAlgorithmParam.trimIn, vEClipAlgorithmParam.range);
                            } else if (i != 2 && i != 6) {
                                if (i == 1 || i == 4 || i == 3) {
                                    stickPointVideoSegment.updateVideoStartTime(vEClipAlgorithmParam.range);
                                    if (C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false))) {
                                        long videoEnd = videoSegment.p.getVideoEnd();
                                        videoSegment.c = videoEnd;
                                        videoSegment.p.setVideoDuration(videoEnd);
                                    }
                                }
                            } else {
                                HashMap<String, List<StickPointVideoSegment>> map = this.LIZJ;
                                AVMusic aVMusic = this.LIZIZ;
                                Intrinsics.checkNotNull(aVMusic);
                                String musicId = aVMusic.getMusicId();
                                if (musicId == null) {
                                    musicId = "";
                                }
                                List<StickPointVideoSegment> list = map.get(musicId);
                                if (C676810QZw.LIZ(list)) {
                                    videoSegment.p.updateVideoStartTime(vEClipAlgorithmParam.range);
                                    if (C429380Glp.LIZIZ(C429380Glp.LIZ, videoSegment.LJI(false))) {
                                        long videoEnd2 = videoSegment.p.getVideoEnd();
                                        videoSegment.c = videoEnd2;
                                        videoSegment.p.setVideoDuration(videoEnd2);
                                    }
                                } else {
                                    Intrinsics.checkNotNull(list);
                                    StickPointVideoSegment stickPointVideoSegment2 = null;
                                    for (StickPointVideoSegment stickPointVideoSegment3 : list) {
                                        if (stickPointVideoSegment3.getVideoIndex() == videoSegment.a) {
                                            stickPointVideoSegment2 = stickPointVideoSegment3;
                                        }
                                    }
                                    if (stickPointVideoSegment2 != null) {
                                        videoSegment.p.resetVideoStartTime(stickPointVideoSegment2.getVideoStart(), stickPointVideoSegment2.getVideoRange());
                                    } else {
                                        videoSegment.p.resetVideoStartTime(0L, vEClipAlgorithmParam.range);
                                    }
                                }
                            }
                            videoSegment.LJIIL(videoSegment.p.getVideoStart());
                            videoSegment.LJIIJ(videoSegment.p.getVideoEnd());
                        }
                    }
                }
            }
        };
        this.LIZLLL = new C1AM7();
        this.LJ = new CompositeDisposable();
    }

    public final void LIZ(final int i, final int i2) {
        if (this.LJFF == null) {
            return;
        }
        this.LIZIZ.showLoading(true);
        final C720050S6e c720050S6e = this.LIZJ;
        final AVMusic aVMusic = this.LJFF;
        InterfaceC546680LPj interfaceC546680LPj = new InterfaceC546680LPj() { // from class: X.0S6k
            @Override // X.InterfaceC546680LPj
            public final void onFailed() {
                this.LIZ.LIZIZ.showLoading(false);
            }

            @Override // X.InterfaceC546680LPj
            public final void LIZ(int i3) {
                this.LIZ.LIZIZ.showLoading(false);
                this.LIZ.LIZIZ.LLJJJIL(true);
            }
        };
        c720050S6e.getClass();
        String strLJFF = C1900810zSG.LJFF(aVMusic);
        if (!C720120S6l.LIZ(strLJFF) && !FileUtils.LIZJ(strLJFF)) {
            interfaceC546680LPj.onFailed();
        }
        c720050S6e.LJI.getClass();
        final VEAlgorithmPath vEAlgorithmPathLIZIZ = StickPointAlgorithmHandler.LIZIZ(aVMusic);
        Task.callInBackground(new Callable() { // from class: X.0SAT
            /* JADX WARN: Removed duplicated region for block: B:13:0x0049  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00ad  */
            @Override // java.util.concurrent.Callable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object call() {
                /*
                    r16 = this;
                    r2 = r16
                    com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointVideoPresenter r0 = r1
                    com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler r5 = r0.LJI
                    com.ss.android.ugc.aweme.shortvideo.AVMusic r4 = r2
                    com.ss.android.vesdk.clipparam.VEAlgorithmPath r1 = r3
                    int r7 = r4
                    int r8 = r5
                    r5.getClass()
                    java.lang.String r6 = X.C1900810zSG.LJFF(r4)
                    X.0Tsv r0 = X.C2268221DjV.LIZ()
                    X.1AOH r0 = r0.LJLJLLL()
                    int r0 = r0.LJJJJZI(r4, r6)
                    if (r0 <= 0) goto Lb2
                    com.ss.android.vesdk.clipparam.VEAlgorithmPath r14 = com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler.LIZ(r1)
                    com.ss.android.vesdk.clipparam.VEAlgorithmPath r9 = com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointAlgorithmHandler.LIZ(r1)
                    int r3 = r5.LJ(r6, r7, r8, r1)
                    r0 = -10006(0xffffffffffffd8ea, float:NaN)
                    r1 = 1
                    if (r3 == r0) goto L49
                    if (r3 < 0) goto L47
                    r2 = 1
                L37:
                    com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r5.LIZIZ
                    java.lang.String r0 = X.C1900810zSG.LIZJ(r0)
                    com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper.LJI(r3, r0, r2)
                    if (r3 < 0) goto L49
                L42:
                    java.lang.Integer r0 = java.lang.Integer.valueOf(r3)
                    return r0
                L47:
                    r2 = 0
                    goto L37
                L49:
                    r2 = 0
                    if (r4 == 0) goto La4
                    java.lang.String r15 = r4.getMusicId()
                L50:
                    boolean r0 = android.text.TextUtils.isEmpty(r6)
                    if (r0 == 0) goto L69
                    r3 = -10001(0xffffffffffffd8ef, float:NaN)
                L58:
                    if (r3 < 0) goto L67
                    r2 = 1
                L5b:
                    com.ss.android.ugc.aweme.shortvideo.AVMusic r0 = r5.LIZIZ
                    java.lang.String r0 = X.C1900810zSG.LIZJ(r0)
                    com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper.LIZIZ(r3, r0, r2)
                    if (r3 < 0) goto La6
                    goto L42
                L67:
                    r2 = 0
                    goto L5b
                L69:
                    java.lang.String r0 = r14.getVeBeatsPath()
                    boolean r0 = android.text.TextUtils.isEmpty(r0)
                    if (r0 != 0) goto La6
                    java.lang.String r0 = r14.getVeBeatsPath()
                    boolean r0 = com.ss.android.ugc.tools.utils.FileUtils.LIZJ(r0)
                    if (r0 != 0) goto L80
                    r3 = -10003(0xffffffffffffd8ed, float:NaN)
                    goto L58
                L80:
                    int r0 = com.ss.android.vesdk.clipparam.VEAlgorithmPath.BEATES_FILE_DEFAULT
                    r14.setType(r0)
                    int r0 = com.ss.android.vesdk.clipparam.VEAlgorithmPath.INTMODE_ONSET
                    r14.setMode(r0)
                    r14.setManMadePath(r2)
                    r14.setOnlineBeatsPath(r2)
                    X.0S6t r10 = r5.LIZ
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r10)
                    kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
                    r0 = -10007(0xffffffffffffd8e9, float:NaN)
                    r11 = r6
                    r12 = r7
                    r13 = r8
                    int r3 = r10.LIZIZ(r11, r12, r13, r14, r15)
                    if (r3 == r0) goto La6
                    goto L58
                La4:
                    r15 = r2
                    goto L50
                La6:
                    r10 = 0
                    int r3 = r5.LIZJ(r6, r7, r8, r9, r10)
                    if (r3 >= 0) goto Lae
                    r1 = 0
                Lae:
                    com.ss.android.ugc.aweme.shortvideo.cut.stickingpoint.StickPointMonitorHelper.LIZJ(r3, r1)
                    goto L42
                Lb2:
                    r3 = -1
                    goto L42
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0SAT.call():java.lang.Object");
            }
        }).continueWith(new AContinuationS664S0100000_13(interfaceC546680LPj, 2), Task.UI_THREAD_EXECUTOR);
    }

    public static void LIZLLL(final C720040S6d c720040S6d, final AVMusic aVMusic, final int i, int i2) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        c720040S6d.getClass();
        if (aVMusic != null) {
            c720040S6d.LIZIZ.showLoading(true);
            C1G59.LJIILIIL(C0S6S.LIZIZ, "music sync start");
            c720040S6d.LIZJ.LJIIL(new InterfaceC546680LPj() { // from class: X.0S6j
                @Override // X.InterfaceC546680LPj
                public final void onFailed() {
                    C1G59.LJIILIIL(C0S6S.LIZIZ, "updateAlgorithmFromNormal fail");
                    this.LIZ.LIZIZ.showLoading(false);
                    this.LIZ.LIZIZ.H();
                    this.LIZ.LIZIZ.LLLZI(false);
                }

                @Override // X.InterfaceC546680LPj
                public final void LIZ(int i3) {
                    C1G59.LJIILIIL(C0S6S.LIZIZ, "updateAlgorithmFromNormal success");
                    this.LIZ.LIZIZ.LLLZI(true);
                    this.LIZ.LIZIZ(i, aVMusic);
                }
            }, false);
        }
    }
}
