package com.bytedance.android.livesdk.chatroom.replay.player.seekbar;

import X.AnonymousClass0710;
import X.C06YB;
import X.C06YM;
import X.C1704406f9;
import X.C1704906fE;
import X.C1716306h4;
import X.C1716606h7;
import X.C1716806h9;
import X.C1718006hL;
import X.C1721606hv;
import X.C1721806hx;
import X.C1827406yz;
import X.C18444074d;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1616790s4A;
import X.InterfaceC1669606Yx;
import X.InterfaceC1717506hG;
import X.InterfaceC1717706hI;
import X.InterfaceC1717806hJ;
import X.InterfaceC1734406jz;
import Y.AConsumerS91S0100000_3;
import android.content.Context;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.kt.DataContextExtensionKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.VSSeekBarMarkRepelStack;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.model.ReplayEpisodeLog;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.videoshop.context.VideoContext;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class ReplayProgressBarHelper {
    public final ReplaySeekBar LIZ;
    public final DataCenter LIZIZ;
    public final boolean LIZJ;
    public final InterfaceC1717506hG LIZLLL;
    public final IReplayInnerProgressService LJ;
    public final C06YM LJFF;
    public C1718006hL LJI;
    public final C1716806h9 LJII;
    public final CompositeDisposable LJIIIIZZ;
    public InterfaceC1717806hJ LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public float LJIILJJIL;
    public float LJIILL;
    public long LJIILLIIL;
    public long LJIIZILJ;
    public long LJIJ;
    public final Lazy LJIJI;

    public static final class PlayerProgressListener implements InterfaceC1717706hI {
        public final C1718006hL LIZ;
        public final IReplayInnerProgressService LIZIZ;
        public final InterfaceC1734406jz LIZJ;

        @Override // X.InterfaceC1717706hI
        public final void LIZIZ() {
            IReplayInnerProgressService iReplayInnerProgressService = this.LIZIZ;
            if (iReplayInnerProgressService != null) {
                iReplayInnerProgressService.handleProgressListener(ReplayProgressBarHelper$PlayerProgressListener$onPlayerSeekStart$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1717706hI
        public final void LJIJ() {
            IReplayInnerProgressService iReplayInnerProgressService = this.LIZIZ;
            if (iReplayInnerProgressService != null) {
                iReplayInnerProgressService.handleProgressListener(ReplayProgressBarHelper$PlayerProgressListener$onVideoEnd$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1717706hI
        public final void onRenderStart() {
            IReplayInnerProgressService iReplayInnerProgressService = this.LIZIZ;
            if (iReplayInnerProgressService != null) {
                iReplayInnerProgressService.handleProgressListener(ReplayProgressBarHelper$PlayerProgressListener$onRenderStart$1.INSTANCE);
            }
        }

        @Override // X.InterfaceC1717706hI
        public final void LIZ() {
            Long currentTimeInContext;
            IReplayInnerProgressService iReplayInnerProgressService = this.LIZIZ;
            if (iReplayInnerProgressService != null) {
                iReplayInnerProgressService.handleProgressListener(ReplayProgressBarHelper$PlayerProgressListener$onPlayerSeekComplete$1.INSTANCE);
            }
            IReplayInnerProgressService iReplayInnerProgressService2 = this.LIZIZ;
            if (iReplayInnerProgressService2 != null && (currentTimeInContext = iReplayInnerProgressService2.getCurrentTimeInContext()) != null) {
                currentTimeInContext.longValue();
            }
        }

        @Override // X.InterfaceC1717706hI
        public final void onProgressUpdate(long j, long j2) {
            C1718006hL c1718006hL = this.LIZ;
            if (c1718006hL != null) {
                c1718006hL.bl1().setValue(Long.valueOf(j));
                c1718006hL.pl1().setValue(Long.valueOf(j2));
                c1718006hL.gl1().setValue(new C1716606h7(j, j2));
            }
        }

        public PlayerProgressListener(C1718006hL c1718006hL, IReplayInnerProgressService iReplayInnerProgressService, DataCenter dataCenter) {
            InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService;
            this.LIZ = c1718006hL;
            this.LIZIZ = iReplayInnerProgressService;
            InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
            if (interfaceC1669606YxLJ != null) {
                interfaceC1734406jzProvideVSPlayerTipService = interfaceC1669606YxLJ.provideVSPlayerTipService(dataCenter);
            } else {
                interfaceC1734406jzProvideVSPlayerTipService = null;
            }
            this.LIZJ = interfaceC1734406jzProvideVSPlayerTipService;
        }
    }

    public final void LJFF() {
        if (this.LJIIJ && this.LJIIL && !this.LJIILIIL && System.currentTimeMillis() - this.LJIJ > 50) {
            this.LJIILIIL = true;
            this.LJIIL = false;
            C06YM c06ym = this.LJFF;
            if (c06ym != null) {
                this.LJIIJJI = c06ym.getVisibilityStatus();
            }
            ALogger.d("VSProgressBarHelper", "start expand seek bar.");
            InterfaceC1717806hJ interfaceC1717806hJ = this.LJIIIZ;
            if (interfaceC1717806hJ != null) {
                interfaceC1717806hJ.LIZ();
            }
        }
    }

    public final void LJI() {
        this.LJIIIIZZ.dispose();
        this.LJIIIIZZ.clear();
        C1716806h9 c1716806h9 = this.LJII;
        if (c1716806h9 != null) {
            ((ArrayList) c1716806h9.LJ).clear();
            VideoContext videoContext = c1716806h9.LIZIZ;
            if (videoContext != null) {
                videoContext.unregisterVideoPlayListener(c1716806h9.LIZJ);
            }
        }
        this.LJI = null;
    }

    public final void LIZLLL(boolean z) {
        float fFloatValue;
        long j;
        IReplayInnerProgressService iReplayInnerProgressService;
        InterfaceC1162704Zy<C1716606h7> interfaceC1162704ZyGl1;
        C1716606h7 value;
        InterfaceC1162204Zt<Float> interfaceC1162204ZtHl1;
        if (this.LJIIJ) {
            this.LJIJ = System.currentTimeMillis();
            this.LJIIL = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VSProgressBarHelper");
        sb.append(hashCode());
        ALogger.e(StringBuilderCache.release(sb), "onStartTracking");
        C1718006hL c1718006hL = this.LJI;
        if (c1718006hL != null) {
            c1718006hL.j = true;
            InterfaceC1162204Zt<Boolean> interfaceC1162204ZtRl1 = c1718006hL.rl1();
            if (interfaceC1162204ZtRl1 != null) {
                interfaceC1162204ZtRl1.setValue(Boolean.TRUE);
            }
        }
        C1718006hL c1718006hL2 = this.LJI;
        if (c1718006hL2 != null && (interfaceC1162204ZtHl1 = c1718006hL2.hl1()) != null) {
            fFloatValue = interfaceC1162204ZtHl1.getValue().floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        this.LJIILL = fFloatValue;
        this.LJIILJJIL = -1.0f;
        this.LJIILLIIL = System.currentTimeMillis();
        C1718006hL c1718006hL3 = this.LJI;
        if (c1718006hL3 != null && (interfaceC1162704ZyGl1 = c1718006hL3.gl1()) != null && (value = interfaceC1162704ZyGl1.getValue()) != null) {
            j = value.LIZ;
        } else {
            j = 0;
        }
        this.LJIIZILJ = j;
        DataCenter dataCenter = this.LIZIZ;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("video_pre_seek_record", Long.valueOf(j));
        }
        this.LIZ.LJIILJJIL();
        if (z && (iReplayInnerProgressService = this.LJ) != null) {
            iReplayInnerProgressService.handleProgressListener2(ReplayProgressBarHelper$onStartTracking$1.INSTANCE, Boolean.FALSE);
        }
    }

    public final void LIZ(C1827406yz vsSeekBarMark) {
        InterfaceC1162704Zy<List<EpisodeHighLight>> interfaceC1162704ZyCl1;
        List<EpisodeHighLight> value;
        Object next;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        long jLongValue;
        boolean zAreEqual;
        String str;
        String str2;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C1721606hv c1721606hv;
        ReplayEpisodeLog replayEpisodeLog;
        Intrinsics.checkNotNullParameter(vsSeekBarMark, "vsSeekBarMark");
        C1718006hL c1718006hL = this.LJI;
        boolean z = false;
        if (c1718006hL != null) {
            c1718006hL.j = false;
            if (c1718006hL != null && (interfaceC1162704ZyCl1 = c1718006hL.cl1()) != null && (value = interfaceC1162704ZyCl1.getValue()) != null) {
                Iterator<T> it = value.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((EpisodeHighLight) next).location * 1000 == vsSeekBarMark.c) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                EpisodeHighLight episodeHighLight = (EpisodeHighLight) next;
                if (episodeHighLight != null) {
                    DataCenter dataCenter = this.LIZIZ;
                    if (dataCenter != null) {
                        Intrinsics.checkNotNull(dataCenter);
                        ILiveLogFilter iLiveLogFilterLIZJ = C1721806hx.LIZ(dataCenter).LIZJ(ReplayEpisodeLog.class);
                        if ((iLiveLogFilterLIZJ instanceof C1721606hv) && (c1721606hv = (C1721606hv) iLiveLogFilterLIZJ) != null && (replayEpisodeLog = c1721606hv.LIZIZ) != null) {
                            replayEpisodeLog.LJJIIZ = true;
                            c1721606hv.LIZIZ = replayEpisodeLog;
                            c1721606hv.putAll(replayEpisodeLog.LIZ());
                        }
                        C1721806hx.LIZ(dataCenter).LIZLLL("livesdk_replay_video_progress_bar_bubble_point_click", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("bubble_type", "point")), new Object[0]);
                        C1718006hL c1718006hL2 = this.LJI;
                        if (c1718006hL2 != null && (interfaceC1162204ZtBl1 = c1718006hL2.bl1()) != null) {
                            jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
                        } else {
                            jLongValue = 0;
                        }
                        C1721806hx c1721806hxLIZ = C1721806hx.LIZ(dataCenter);
                        Pair[] pairArr = new Pair[7];
                        C1718006hL c1718006hL3 = this.LJI;
                        if (c1718006hL3 != null) {
                            zAreEqual = Intrinsics.areEqual(c1718006hL3.b, Boolean.TRUE);
                        } else {
                            zAreEqual = false;
                        }
                        if (zAreEqual) {
                            str = "0";
                        } else {
                            str = ProfileManager.VERSION;
                        }
                        pairArr[0] = TuplesKt.to("vs_is_pause", str);
                        pairArr[1] = TuplesKt.to("vs_slide_duration", String.valueOf(Math.abs((episodeHighLight.location * 1000) - jLongValue)));
                        if (episodeHighLight.location * 1000 > jLongValue) {
                            str2 = "forward";
                        } else {
                            str2 = "back";
                        }
                        pairArr[2] = TuplesKt.to("vs_slide_direction", str2);
                        pairArr[3] = TuplesKt.to("duration", "0");
                        pairArr[4] = TuplesKt.to("vs_start_watch_record", String.valueOf(jLongValue));
                        pairArr[5] = TuplesKt.to("vs_exit_watch_record", String.valueOf(episodeHighLight.location * 1000));
                        pairArr[6] = TuplesKt.to("seek_type", "click_vs_point");
                        c1721806hxLIZ.LIZLLL("progress_bar_slide", MapsKt__MapsKt.mapOf(pairArr), new Object[0]);
                    }
                    DataCenter dataCenter2 = this.LIZIZ;
                    if (dataCenter2 != null && DataCenterExtensionsKt.LIZLLL(dataCenter2, true) && !this.LIZJ) {
                        IReplayInnerProgressService iReplayInnerProgressService = this.LJ;
                        if (iReplayInnerProgressService != null) {
                            iReplayInnerProgressService.seekTo(episodeHighLight.location * 1000);
                        }
                    } else {
                        IReplayInnerProgressService iReplayInnerProgressService2 = this.LJ;
                        if (iReplayInnerProgressService2 != null) {
                            iReplayInnerProgressService2.seekTo(episodeHighLight.location * 1000);
                        }
                    }
                    C06YM c06ym = this.LJFF;
                    if (c06ym != null && (c06ybProvideContext = c06ym.provideContext()) != null && (interfaceC1162204ZtDl1 = c06ybProvideContext.dl1()) != null && interfaceC1162204ZtDl1.getValue().booleanValue()) {
                        z = true;
                    }
                    IReplayInnerProgressService iReplayInnerProgressService3 = this.LJ;
                    if (iReplayInnerProgressService3 != null) {
                        iReplayInnerProgressService3.handleProgressListener3(ReplayProgressBarHelper$onCustomMarkClicked$2.INSTANCE, episodeHighLight, Boolean.valueOf(z));
                    }
                    C06YM c06ym2 = this.LJFF;
                    if (c06ym2 != null) {
                        c06ym2.resetHideTask();
                        return;
                    }
                    return;
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showHighLightBubbleView: can not find highLightItem for ");
        sb.append(vsSeekBarMark.a);
        ALogger.e("VSProgressBarHelper", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ca  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(boolean r15) {
        /*
            Method dump skipped, instructions count: 492
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.player.seekbar.ReplayProgressBarHelper.LJ(boolean):void");
    }

    public final void LIZIZ(ReplaySeekBar seekBar, boolean z, C1827406yz c1827406yz) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtLl1;
        InterfaceC1162204Zt<String> interfaceC1162204ZtOl1;
        Intrinsics.checkNotNullParameter(seekBar, "seekBar");
        if (z) {
            C1718006hL c1718006hL = this.LJI;
            if (c1718006hL != null && c1827406yz != null) {
                c1718006hL.ol1().setValue(c1827406yz.a);
                c1718006hL.ll1().setValue(Boolean.valueOf(c1827406yz.l));
                return;
            }
            return;
        }
        if (seekBar.D) {
            return;
        }
        C1718006hL c1718006hL2 = this.LJI;
        if (c1718006hL2 != null && (interfaceC1162204ZtOl1 = c1718006hL2.ol1()) != null) {
            interfaceC1162204ZtOl1.setValue("");
        }
        C1718006hL c1718006hL3 = this.LJI;
        if (c1718006hL3 == null || (interfaceC1162204ZtLl1 = c1718006hL3.ll1()) == null) {
            return;
        }
        interfaceC1162204ZtLl1.setValue(Boolean.FALSE);
    }

    public final boolean LIZJ(float f, float f2, boolean z) {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        C1718006hL c1718006hL = this.LJI;
        if (c1718006hL != null && c1718006hL.isCleared()) {
            return false;
        }
        C1718006hL c1718006hL2 = this.LJI;
        if (c1718006hL2 != null) {
            c1718006hL2.hl1().setValue(Float.valueOf(f));
            ((InterfaceC1162304Zu) c1718006hL2.o.LIZ(c1718006hL2, C1718006hL.F[11])).setValue(Float.valueOf(f2));
        }
        IReplayInnerProgressService iReplayInnerProgressService = this.LJ;
        if (iReplayInnerProgressService != null) {
            ReplayProgressBarHelper$onProgressChanged$2 replayProgressBarHelper$onProgressChanged$2 = ReplayProgressBarHelper$onProgressChanged$2.INSTANCE;
            Float fValueOf = Float.valueOf(f);
            Boolean boolValueOf = Boolean.valueOf(z);
            C1718006hL c1718006hL3 = this.LJI;
            if (c1718006hL3 != null && (interfaceC1162204ZtPl1 = c1718006hL3.pl1()) != null) {
                jLongValue = interfaceC1162204ZtPl1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            iReplayInnerProgressService.handleProgressListener3(replayProgressBarHelper$onProgressChanged$2, fValueOf, boolValueOf, Long.valueOf(jLongValue));
        }
        if (z) {
            C1718006hL c1718006hL4 = this.LJI;
            if (c1718006hL4 != null) {
                c1718006hL4.al1().setValue(Long.valueOf((long) ((c1718006hL4.pl1().getValue().floatValue() * f) / 100)));
            }
            this.LJIILJJIL = f;
            IReplayInnerProgressService iReplayInnerProgressService2 = this.LJ;
            if (iReplayInnerProgressService2 != null) {
                iReplayInnerProgressService2.showThumbProcessViewDelay(100L);
            }
        }
        return true;
    }

    public ReplayProgressBarHelper(ReplaySeekBar progressBar, DataCenter dataCenter, Context context, boolean z, InterfaceC1717506hG progressBarCallback) {
        C06YM c06ymProvideVSPlayerViewControlService;
        C1716806h9 c1716806h9LJII;
        VSSeekBarMarkRepelStack vSSeekBarMarkRepelStack;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
        Disposable disposableLIZ;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        Disposable disposableLIZ2;
        Disposable disposableLIZ3;
        C06YB c06ybProvideContext;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtDl1;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        InterfaceC1616790s4A<C1716306h4> interfaceC1616790s4AIl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe2;
        C1718006hL c1718006hLProvideContext;
        Intrinsics.checkNotNullParameter(progressBar, "progressBar");
        Intrinsics.checkNotNullParameter(progressBarCallback, "progressBarCallback");
        this.LIZ = progressBar;
        this.LIZIZ = dataCenter;
        this.LIZJ = z;
        this.LIZLLL = progressBarCallback;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJIIIIZZ = compositeDisposable;
        Lazy lazyLIZ = C18444074d.LIZ(AFLambdaS299S0000000_3.get$arr$(142));
        this.LJIJI = lazyLIZ;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        VideoContext videoContext = null;
        if (interfaceC1669606YxLJ != null) {
            c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(dataCenter);
        } else {
            c06ymProvideVSPlayerViewControlService = null;
        }
        this.LJFF = c06ymProvideVSPlayerViewControlService;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(dataCenter);
        this.LJ = iReplayInnerProgressServiceProvideVSProgressService;
        if (dataCenter != null) {
            if (iReplayInnerProgressServiceProvideVSProgressService != null) {
                c1718006hLProvideContext = iReplayInnerProgressServiceProvideVSProgressService.provideContext(dataCenter);
            } else {
                c1718006hLProvideContext = null;
            }
            this.LJI = c1718006hLProvideContext;
        }
        C1718006hL c1718006hL = this.LJI;
        if (c1718006hL != null && (interfaceC1616790s4AIl1 = c1718006hL.il1()) != null && (publishSubjectOnEvent = interfaceC1616790s4AIl1.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 337), 182))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe2, compositeDisposable);
        }
        if (c06ymProvideVSPlayerViewControlService != null && (c06ybProvideContext = c06ymProvideVSPlayerViewControlService.provideContext()) != null && (interfaceC1162204ZtDl1 = c06ybProvideContext.dl1()) != null && (observableOnValueChanged = interfaceC1162204ZtDl1.onValueChanged()) != null) {
            final AFLambdaS355S0000000_3 aFLambdaS355S0000000_3 = AFLambdaS355S0000000_3.get$arr$(206);
            Observable<Boolean> observableFilter = observableOnValueChanged.filter(new Predicate(aFLambdaS355S0000000_3) { // from class: X.06hH
                public final /* synthetic */ Function1 a;

                {
                    Intrinsics.checkNotNullParameter(aFLambdaS355S0000000_3, "function");
                    this.a = aFLambdaS355S0000000_3;
                }

                @Override // io.reactivex.functions.Predicate
                public final /* synthetic */ boolean test(Object obj) {
                    return ((Boolean) this.a.invoke(obj)).booleanValue();
                }
            });
            if (observableFilter != null && (disposableSubscribe = observableFilter.subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 338), 182))) != null) {
                RxUtilKt.LIZIZ(disposableSubscribe, compositeDisposable);
            }
        }
        C1718006hL c1718006hL2 = this.LJI;
        if (c1718006hL2 != null) {
            InterfaceC1162204Zt<Long> interfaceC1162204ZtAl1 = c1718006hL2.al1();
            if (interfaceC1162204ZtAl1 != null && (disposableLIZ3 = DataContextExtensionKt.LIZ(interfaceC1162204ZtAl1, new ALambdaS887S0100000_3(this, 333))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ3, compositeDisposable);
            }
            C1718006hL c1718006hL3 = this.LJI;
            if (c1718006hL3 != null && (interfaceC1162204ZtBl1 = c1718006hL3.bl1()) != null && (disposableLIZ2 = DataContextExtensionKt.LIZ(interfaceC1162204ZtBl1, new ALambdaS887S0100000_3(this, 334))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ2, compositeDisposable);
            }
            C1718006hL c1718006hL4 = this.LJI;
            if (c1718006hL4 != null && (interfaceC1162204ZtPl1 = c1718006hL4.pl1()) != null && (disposableLIZ = DataContextExtensionKt.LIZ(interfaceC1162204ZtPl1, new ALambdaS887S0100000_3(this, 335))) != null) {
                RxUtilKt.LIZIZ(disposableLIZ, compositeDisposable);
            }
            C1718006hL c1718006hL5 = this.LJI;
            if (c1718006hL5 != null && (vSSeekBarMarkRepelStack = c1718006hL5.z) != null) {
                ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(this, 336);
                aLambdaS887S0100000_3.invoke(vSSeekBarMarkRepelStack);
                Disposable disposableSubscribe3 = vSSeekBarMarkRepelStack.LIZJ.subscribe(new AConsumerS91S0100000_3((Function1) aLambdaS887S0100000_3, 449));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe3, "subscribe(...)");
                RxUtilKt.LIZIZ(disposableSubscribe3, compositeDisposable);
            }
        }
        if (context != null) {
            AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) lazyLIZ.getValue();
            if (anonymousClass0710 != null) {
                ReplayDataContext.Q.getClass();
                c1716806h9LJII = anonymousClass0710.LJII(context, C1704406f9.LIZIZ(dataCenter), this.LJI);
            } else {
                c1716806h9LJII = null;
            }
            this.LJII = c1716806h9LJII;
        }
        PlayerProgressListener playerProgressListener = new PlayerProgressListener(this.LJI, iReplayInnerProgressServiceProvideVSProgressService, dataCenter);
        C1716806h9 c1716806h9 = this.LJII;
        if (c1716806h9 != null) {
            ((ArrayList) c1716806h9.LJ).add(playerProgressListener);
        }
        C1716806h9 c1716806h92 = this.LJII;
        if (c1716806h92 != null) {
            VideoContext videoContext2 = VideoContext.getVideoContext(c1716806h92.LIZ);
            if (videoContext2 != null) {
                videoContext2.registerVideoPlayListener(c1716806h92.LIZJ);
                videoContext = videoContext2;
            }
            c1716806h92.LIZIZ = videoContext;
        }
    }
}
