package X;

import Y.AObjectS158S0100000_20;
import android.os.Build;
import android.widget.SeekBar;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.SeekBarState;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm.EPSeekbarTrackEvent;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C843120Wvb extends AbstractC843130Wvc implements InterfaceC2362161HRz {
    public EPSeekBar e;
    public boolean f;
    public long g;
    public final C843050WvU h;
    public final AObjectS158S0100000_20 i;
    public final AObjectS158S0100000_20 j;
    public final C843080WvX k;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0WvU] */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0WvX] */
    public C843120Wvb(C843180Wvh config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        this.g = -1L;
        this.h = new SeekBar.OnSeekBarChangeListener() { // from class: X.0WvU
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onStartTrackingTouch(SeekBar seekBar) {
                C09B9<C842350WuM> c09b9;
                boolean z;
                EPSeekBar ePSeekBar;
                C843120Wvb c843120Wvb = this.a;
                c843120Wvb.f = true;
                C843040WvT c843040WvTT = c843120Wvb.T();
                if (c843040WvTT != null && (c09b9 = c843040WvTT.a) != null) {
                    C842350WuM c842350WuM = new C842350WuM();
                    if ((seekBar instanceof EPSeekBar) && (ePSeekBar = (EPSeekBar) seekBar) != null) {
                        z = ePSeekBar.s;
                    } else {
                        z = false;
                    }
                    c842350WuM.LIZIZ = z;
                    c842350WuM.LIZ = EPSeekbarTrackEvent.START_TOUCH;
                    c09b9.setValue(c842350WuM);
                }
                C843120Wvb c843120Wvb2 = this.a;
                EPSeekBar ePSeekBar2 = c843120Wvb2.e;
                if (ePSeekBar2 != null) {
                    ePSeekBar2.getProgress();
                }
                c843120Wvb2.getClass();
            }

            /* JADX WARN: Removed duplicated region for block: B:67:0x00d2  */
            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void onStopTrackingTouch(android.widget.SeekBar r10) {
                /*
                    r9 = this;
                    X.0Wvb r3 = r9.a
                    r0 = 0
                    r3.f = r0
                    com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar r2 = r3.e
                    r1 = 1
                    if (r2 == 0) goto L24
                    X.0WvT r0 = r3.T()
                    if (r0 == 0) goto L5e
                    X.0Wwf r0 = r0.d
                    if (r0 == 0) goto L5e
                    X.0Wv7 r0 = r0.getVideoStateInquirer()
                    if (r0 == 0) goto L5e
                    boolean r0 = r0.isPlaying()
                    if (r0 != r1) goto L5e
                    r0 = 1
                L21:
                    r2.setEnableTimeOut(r0)
                L24:
                    X.0Wvb r0 = r9.a
                    X.0WvT r0 = r0.T()
                    if (r0 == 0) goto L49
                    X.09B9<X.0WuM> r3 = r0.a
                    if (r3 == 0) goto L49
                    X.0WuM r2 = new X.0WuM
                    r2.<init>()
                    boolean r0 = r10 instanceof com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar
                    if (r0 == 0) goto L5c
                    r0 = r10
                    com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar r0 = (com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar) r0
                    if (r0 == 0) goto L5c
                    boolean r0 = r0.s
                L40:
                    r2.LIZIZ = r0
                    com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm.EPSeekbarTrackEvent r0 = com.bytedance.ies.ugc.aweme.classroom.player.seekbar.vm.EPSeekbarTrackEvent.END_TOUCH
                    r2.LIZ = r0
                    r3.setValue(r2)
                L49:
                    if (r10 == 0) goto L5a
                    int r2 = r10.getProgress()
                L4f:
                    X.0Wvb r5 = r9.a
                    long r3 = r5.g
                    r7 = 0
                    int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                    if (r0 > 0) goto L60
                    return
                L5a:
                    r2 = 0
                    goto L4f
                L5c:
                    r0 = 0
                    goto L40
                L5e:
                    r0 = 0
                    goto L21
                L60:
                    X.0WvT r0 = r5.T()
                    if (r0 == 0) goto Ld2
                    X.0Wwf r0 = r0.d
                    if (r0 == 0) goto Ld2
                    X.0Wv7 r0 = r0.getVideoStateInquirer()
                    if (r0 == 0) goto Ld2
                    long r3 = r0.LJFF()
                    java.lang.Long r5 = java.lang.Long.valueOf(r3)
                    long r3 = r5.longValue()
                    int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                    if (r0 <= 0) goto Ld2
                    long r3 = r5.longValue()
                L84:
                    X.0Wvb r6 = r9.a
                    int r0 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
                    if (r0 <= 0) goto Lc3
                    float r5 = (float) r2
                    float r0 = (float) r3
                    float r5 = r5 / r0
                    r0 = 100
                    float r0 = (float) r0
                    float r5 = r5 * r0
                    r0 = 1120403456(0x42c80000, float:100.0)
                    int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
                    if (r0 > 0) goto Lc3
                    X.0WvT r0 = r6.T()
                    if (r0 == 0) goto Lc4
                    X.0Wwf r0 = r0.d
                    if (r0 == 0) goto Lc4
                    X.0Wv7 r0 = r0.getVideoStateInquirer()
                    if (r0 == 0) goto Lc4
                    boolean r0 = r0.isLoop()
                    if (r0 != r1) goto Lc4
                    long r0 = (long) r2
                    long r3 = r3 - r0
                    r1 = 200(0xc8, double:9.9E-322)
                    int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
                    if (r0 >= 0) goto Lc4
                    X.0WvT r0 = r6.T()
                    if (r0 == 0) goto Lc3
                    X.0Wwf r1 = r0.d
                    if (r1 == 0) goto Lc3
                    r0 = 0
                    r1.seek(r0)
                Lc3:
                    return
                Lc4:
                    X.0WvT r0 = r6.T()
                    if (r0 == 0) goto Lc3
                    X.0Wwf r0 = r0.d
                    if (r0 == 0) goto Lc3
                    r0.seek(r5)
                    return
                Ld2:
                    X.0Wvb r0 = r9.a
                    long r3 = r0.g
                    goto L84
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C843050WvU.onStopTrackingTouch(android.widget.SeekBar):void");
            }

            @Override // android.widget.SeekBar.OnSeekBarChangeListener
            public final void onProgressChanged(SeekBar seekBar, int i, boolean z) {
                C09B9<C843060WvV> c09b9;
                C09B9<C843060WvV> c09b92;
                C843120Wvb c843120Wvb = this.a;
                if (c843120Wvb.f) {
                    C843040WvT c843040WvTT = c843120Wvb.T();
                    if (c843040WvTT != null && (c09b92 = c843040WvTT.b) != null) {
                        C843060WvV c843060WvV = new C843060WvV();
                        c843060WvV.LIZ = i;
                        c843060WvV.LIZIZ = true;
                        c843060WvV.LIZJ = false;
                        c09b92.setValue(c843060WvV);
                        return;
                    }
                    return;
                }
                C843040WvT c843040WvTT2 = c843120Wvb.T();
                if (c843040WvTT2 == null || (c09b9 = c843040WvTT2.b) == null) {
                    return;
                }
                C843060WvV c843060WvV2 = new C843060WvV();
                c843060WvV2.LIZ = i;
                c843060WvV2.LIZIZ = false;
                c843060WvV2.LIZJ = false;
                c09b9.setValue(c843060WvV2);
            }
        };
        this.i = new AObjectS158S0100000_20(this, 8);
        this.j = new AObjectS158S0100000_20(this, 9);
        this.k = new InterfaceC843150Wve() { // from class: X.0WvX
            @Override // X.InterfaceC843150Wve
            public final void LIZ(int i) {
                C09B9<C843060WvV> c09b9;
                C843060WvV value;
                EPSeekBar ePSeekBar;
                C843040WvT c843040WvTT = this.LIZ.T();
                if (c843040WvTT != null && (c09b9 = c843040WvTT.b) != null && (value = c09b9.getValue()) != null) {
                    int i2 = value.LIZ;
                    if (i == 0) {
                        EPSeekBar ePSeekBar2 = this.LIZ.e;
                        if ((ePSeekBar2 != null && ePSeekBar2.getProgress() == i2) || (ePSeekBar = this.LIZ.e) == null) {
                            return;
                        }
                        ePSeekBar.setProgress(i2);
                    }
                }
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.player.seekbar.presenter.BaseEPSeekbarPresenter
    public final void U(InterfaceC843090WvY interfaceC843090WvY) {
        boolean zIsDebug;
        Throwable th;
        C843040WvT c843040WvTT;
        C843040WvT c843040WvTT2;
        C09B9<C843030WvS> c09b9;
        C09B9<C843060WvV> c09b92;
        long jDuration;
        EPSeekBar ePSeekBar;
        InterfaceC843780Wwf interfaceC843780Wwf;
        C843040WvT c843040WvTT3 = T();
        if (c843040WvTT3 != null && (interfaceC843780Wwf = c843040WvTT3.d) != null) {
            interfaceC843780Wwf.LJIILIIL(this);
        }
        try {
            this.e = (EPSeekBar) getQuery().find(R.id.ff8).view();
            InterfaceC843090WvY interfaceC843090WvY2 = this.a;
            if (interfaceC843090WvY2 != null) {
                jDuration = interfaceC843090WvY2.duration();
            } else {
                jDuration = -1;
            }
            this.g = jDuration;
            if (jDuration > 0 && (ePSeekBar = this.e) != null) {
                ePSeekBar.setMax((int) jDuration);
                ePSeekBar.setProgress(0);
                C843210Wvk c843210Wvk = this.d.a;
                if (c843210Wvk != null) {
                    ePSeekBar.a = c843210Wvk.LIZ;
                    ePSeekBar.b = c843210Wvk.LIZIZ;
                    ePSeekBar.c = c843210Wvk.LIZJ;
                    ePSeekBar.d = c843210Wvk.LIZLLL;
                    ePSeekBar.o = c843210Wvk.LJ;
                    ePSeekBar.setEnabled(c843210Wvk.LJII);
                    ePSeekBar.l = c843210Wvk.LJFF;
                    ePSeekBar.f7643m = c843210Wvk.LJI;
                    ePSeekBar.LIZIZ(c843210Wvk.LIZ);
                }
                ePSeekBar.setChangeListener(this.h);
                ePSeekBar.setOnVisibilityChangeListener(this.k);
            }
        } finally {
            if (zIsDebug) {
            }
            c843040WvTT = T();
            if (c843040WvTT != null) {
                c09b92.observe(getQContext().lifecycleOwner(), this.i);
            }
            c843040WvTT2 = T();
            if (c843040WvTT2 == null) {
            } else {
                return;
            }
        }
        c843040WvTT = T();
        if (c843040WvTT != null && (c09b92 = c843040WvTT.b) != null) {
            c09b92.observe(getQContext().lifecycleOwner(), this.i);
        }
        c843040WvTT2 = T();
        if (c843040WvTT2 == null && (c09b9 = c843040WvTT2.c) != null) {
            c09b9.observe(getQContext().lifecycleOwner(), this.j);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        EPSeekBar ePSeekBar = this.e;
        if (ePSeekBar != null) {
            ePSeekBar.LIZJ(SeekBarState.Action.PAUSE);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        EPSeekBar ePSeekBar = this.e;
        if (ePSeekBar != null) {
            ePSeekBar.LIZJ(SeekBarState.Action.RESUME);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        EPSeekBar ePSeekBar = this.e;
        if (ePSeekBar != null) {
            ePSeekBar.LIZJ(SeekBarState.Action.VIDEO_CHANGE);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        long j2 = this.g;
        if (j2 > 0) {
            if (j > j2) {
                j = j2;
            }
            EPSeekBar ePSeekBar = this.e;
            if (ePSeekBar != null) {
                ePSeekBar.setSecondaryProgress((int) j);
            }
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        InterfaceC843780Wwf interfaceC843780Wwf;
        InterfaceC842820Wv7 videoStateInquirer2;
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        if (this.f) {
            return;
        }
        C843040WvT c843040WvTT = T();
        if (c843040WvTT != null && (interfaceC843780Wwf = c843040WvTT.d) != null && (videoStateInquirer2 = interfaceC843780Wwf.getVideoStateInquirer()) != null) {
            j2 = videoStateInquirer2.getDurationMs();
        }
        long progress = 0;
        if (j >= 0) {
            EPSeekBar ePSeekBar = this.e;
            if (ePSeekBar != null) {
                progress = ePSeekBar.getProgress();
            }
            if (j != progress && j <= j2) {
                if (j2 - j < 300) {
                    j = j2;
                }
                if (Build.VERSION.SDK_INT >= 24) {
                    this.d.a.getClass();
                }
                EPSeekBar ePSeekBar2 = this.e;
                if (ePSeekBar2 != null) {
                    ePSeekBar2.setProgress((int) j);
                }
            }
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }
}
