package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AbstractC1711206gF;
import X.C06YM;
import X.C1669806Yz;
import X.C1678306aw;
import X.C1678906b2;
import X.C1701206ed;
import X.C1704306f8;
import X.C1704406f9;
import X.C1704806fD;
import X.C1704906fE;
import X.C1718006hL;
import X.C1721806hx;
import X.C18365071c;
import X.InterfaceC1162204Zt;
import X.InterfaceC1669606Yx;
import X.InterfaceC1679306b6;
import X.InterfaceC1679906bC;
import X.InterfaceC1702406ep;
import X.InterfaceC1716706h8;
import X.InterfaceC1734406jz;
import X.InterfaceC18373071k;
import Y.ACListenerS41S0100000_3;
import android.widget.ImageView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayControlWidget;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayPlayPauseView;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.vs_base.util.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.vsplayer.model.PlayerViewControl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import io.reactivex.disposables.CompositeDisposable;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public final class ReplayPlayControlWidget extends LiveRecyclableWidget implements InterfaceC18373071k {
    public final String a;
    public ReplayPlayPauseView b;
    public ImageView c;
    public int d;
    public boolean e;
    public CompositeDisposable f;
    public IReplayInnerProgressService g;
    public C06YM h;
    public VideoContext i;
    public C1718006hL j;
    public long k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public int f6292m;
    public int n;
    public int o;
    public boolean p;
    public final C1678906b2 q;
    public final ReplayPlayControlWidget$videoPlayListener$1 r;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d43a4;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // X.InterfaceC18373071k
    public final void onPullDataFailed(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [X.06b2] */
    /* JADX WARN: Type inference failed for: r0v7, types: [com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayControlWidget$videoPlayListener$1] */
    public ReplayPlayControlWidget() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPlayControlWidget[");
        sb.append(hashCode());
        sb.append(']');
        this.a = StringBuilderCache.release(sb);
        this.d = 1;
        this.f = new CompositeDisposable();
        this.l = 1;
        this.f6292m = -1;
        this.q = new InterfaceC1716706h8() { // from class: X.06b2
            @Override // X.InterfaceC1716706h8
            public final void LJIJ() {
            }

            @Override // X.InterfaceC1716706h8
            public final void N9(boolean z) {
            }

            @Override // X.InterfaceC1716706h8
            public final void onRenderStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void onSeekStart() {
            }

            @Override // X.InterfaceC1716706h8
            public final void S() {
                final ReplayPlayControlWidget replayPlayControlWidget = this.a;
                TimonTransmit.android_view_View_post(replayPlayControlWidget.containerView, new Runnable() { // from class: X.06b3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        VideoContext videoContext = replayPlayControlWidget.i;
                        if (videoContext != null && videoContext.isPaused()) {
                            videoContext.play();
                        }
                    }
                });
            }

            @Override // X.InterfaceC1716706h8
            public final void LJJIJL() {
                this.a.Ig(true);
                C1718006hL c1718006hL = this.a.j;
                if (c1718006hL != null) {
                    c1718006hL.b = Boolean.TRUE;
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void LLIILZL() {
                C1718006hL c1718006hL = this.a.j;
                if (c1718006hL != null && Intrinsics.areEqual(c1718006hL.b, Boolean.FALSE)) {
                    ReplayPlayPauseView replayPlayPauseView = this.a.b;
                    if (replayPlayPauseView == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                        replayPlayPauseView = null;
                    }
                    replayPlayPauseView.LIZJ();
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void onPlayPause() {
                this.a.Ig(false);
                C1718006hL c1718006hL = this.a.j;
                if (c1718006hL != null) {
                    c1718006hL.b = Boolean.FALSE;
                }
            }

            @Override // X.InterfaceC1716706h8
            public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
                Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
            }

            @Override // X.InterfaceC1716706h8
            public final void ye(float f, long j, boolean z) {
                long jLongValue;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
                ReplayPlayControlWidget replayPlayControlWidget = this.a;
                long j2 = replayPlayControlWidget.k;
                C1718006hL c1718006hL = replayPlayControlWidget.j;
                if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
                    jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
                } else {
                    jLongValue = 0;
                }
                replayPlayControlWidget.k = Math.max(j2, jLongValue);
            }
        };
        this.r = new IVideoPlayListener.Stub() { // from class: com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayControlWidget$videoPlayListener$1
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                IReplayInnerProgressService iReplayInnerProgressService = this.a.g;
                if (iReplayInnerProgressService != null) {
                    iReplayInnerProgressService.handleProgressListener(ReplayPlayControlWidget$videoPlayListener$1$onVideoPause$1.INSTANCE);
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                this.a.Ig(false);
                C1718006hL c1718006hL = this.a.j;
                if (c1718006hL != null) {
                    c1718006hL.b = Boolean.FALSE;
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                String videoId;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtPl1;
                InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
                long currentPosition;
                String str = this.a.a;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("receive onVideoPlay: ");
                String title = null;
                if (playEntity != null) {
                    videoId = playEntity.getVideoId();
                } else {
                    videoId = null;
                }
                sb2.append(videoId);
                sb2.append('-');
                if (playEntity != null) {
                    title = playEntity.getTitle();
                }
                sb2.append(title);
                ALogger.d(str, StringBuilderCache.release(sb2));
                C1718006hL c1718006hL = this.a.j;
                if (c1718006hL != null && c1718006hL.isCleared()) {
                    ALogger.w(this.a.a, "receive onVideoPlay in onCleared viewModel state, skip");
                    return;
                }
                C1718006hL c1718006hL2 = this.a.j;
                long duration = 0;
                if (c1718006hL2 != null && (interfaceC1162204ZtBl1 = c1718006hL2.bl1()) != null) {
                    if (videoStateInquirer != null) {
                        currentPosition = videoStateInquirer.getCurrentPosition();
                    } else {
                        currentPosition = 0;
                    }
                    interfaceC1162204ZtBl1.setValue(Long.valueOf(currentPosition));
                }
                C1718006hL c1718006hL3 = this.a.j;
                if (c1718006hL3 != null && (interfaceC1162204ZtPl1 = c1718006hL3.pl1()) != null) {
                    if (videoStateInquirer != null) {
                        duration = videoStateInquirer.getDuration();
                    }
                    interfaceC1162204ZtPl1.setValue(Long.valueOf(duration));
                }
                IReplayInnerProgressService iReplayInnerProgressService = this.a.g;
                if (iReplayInnerProgressService != null) {
                    iReplayInnerProgressService.handleProgressListener(ReplayPlayControlWidget$videoPlayListener$1$onVideoPlay$1.INSTANCE);
                }
            }
        };
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        int iCurrentWatchDuration;
        VideoContext videoContext;
        super.onPause();
        ALogger.d(this.a, "start onPause");
        if (C1704306f8.LIZIZ(this.context) && (videoContext = this.i) != null) {
            videoContext.unregisterVideoPlayListener(this.r);
        }
        this.p = true;
        InterfaceC1679306b6 interfaceC1679306b6 = (InterfaceC1679306b6) this.dataCenter.get("video_watch_record_logger_key", (String) null);
        if (interfaceC1679306b6 != null) {
            iCurrentWatchDuration = interfaceC1679306b6.currentWatchDuration();
        } else {
            iCurrentWatchDuration = 0;
        }
        this.o = iCurrentWatchDuration;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        boolean z;
        InterfaceC1702406ep<C1678306aw> interfaceC1702406epBl1;
        int iCurrentWatchDuration;
        VideoContext videoContext;
        DataCenter dataCenter;
        Episode episodeLIZ;
        super.onResume();
        VideoContext videoContext2 = this.i;
        if (videoContext2 != null && videoContext2.isPlaying()) {
            z = true;
        } else {
            z = false;
        }
        if (z && (dataCenter = this.dataCenter) != null && (episodeLIZ = DataCenterExtensionsKt.LIZ(dataCenter)) != null && C1704306f8.LIZIZ == episodeLIZ.getId()) {
            ReplayPlayPauseView replayPlayPauseView = this.b;
            if (replayPlayPauseView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                replayPlayPauseView = null;
            }
            replayPlayPauseView.LIZ();
            replayPlayPauseView.setProgress(0.0f);
            replayPlayPauseView.f6314m = true;
            Ig(true);
        } else {
            long j = C1704306f8.LIZIZ;
            DataCenter dataCenter2 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
            if (j == DataCenterExtensionsKt.LIZ(dataCenter2).getId()) {
                ReplayPlayPauseView replayPlayPauseView2 = this.b;
                if (replayPlayPauseView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                    replayPlayPauseView2 = null;
                }
                replayPlayPauseView2.LIZ();
                replayPlayPauseView2.setProgress(50.0f);
                replayPlayPauseView2.f6314m = false;
                Ig(false);
            }
        }
        if (C1704306f8.LIZIZ(this.context) && (videoContext = this.i) != null) {
            videoContext.registerVideoPlayListener(this.r);
        }
        if (this.p) {
            InterfaceC1679306b6 interfaceC1679306b6 = (InterfaceC1679306b6) this.dataCenter.get("video_watch_record_logger_key", (String) null);
            if (interfaceC1679306b6 != null) {
                iCurrentWatchDuration = interfaceC1679306b6.currentWatchDuration();
            } else {
                iCurrentWatchDuration = 0;
            }
            this.n += iCurrentWatchDuration - this.o;
            this.o = 0;
        }
        this.p = false;
        if (!this.e) {
            C1704406f9 c1704406f9 = ReplayDataContext.Q;
            DataCenter dataCenter3 = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter3);
            if (replayDataContextLIZIZ != null && (interfaceC1702406epBl1 = replayDataContextLIZIZ.bl1()) != null) {
                interfaceC1702406epBl1.LIZ(new ALambdaS887S0100000_3(this, 278));
            }
        }
    }

    public final void Jg() {
        long id;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtTl1;
        ImageView imageView;
        InterfaceC1679906bC interfaceC1679906bCLIZ;
        Episode episodeNextReplayItem;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (interfaceC1679906bCLIZ = interfaceC1669606YxLJ.LIZ(this.dataCenter)) != null && (episodeNextReplayItem = interfaceC1679906bCLIZ.nextReplayItem()) != null) {
            id = episodeNextReplayItem.getId();
        } else {
            id = 0;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C1701206ed.class);
        boolean z = true;
        if ((abstractC1711206gFLIZ.LIZJ() || (abstractC1711206gFLIZ.LJII() && abstractC1711206gFLIZ.LJIIL())) && id > 0) {
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            if (id != DataCenterExtensionsKt.LIZ(dataCenter).getId()) {
                z = false;
            }
        }
        ReplayPlayPauseView replayPlayPauseView = null;
        if (z) {
            ImageView imageView2 = this.c;
            if (imageView2 != null) {
                UtilityKotlinExtentionsKt.LJII(imageView2);
            }
            ReplayPlayPauseView replayPlayPauseView2 = this.b;
            if (replayPlayPauseView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                replayPlayPauseView2 = null;
            }
            C1669806Yz.LJFF(replayPlayPauseView2, UtilityKotlinExtentionsKt.LIZJ(36));
            ReplayPlayPauseView replayPlayPauseView3 = this.b;
            if (replayPlayPauseView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
            } else {
                replayPlayPauseView = replayPlayPauseView3;
            }
            C1669806Yz.LIZIZ(replayPlayPauseView, UtilityKotlinExtentionsKt.LIZJ(36));
        } else {
            ImageView imageView3 = this.c;
            if (imageView3 != null) {
                UtilityKotlinExtentionsKt.LJIIIZ(imageView3);
            }
            ReplayPlayPauseView replayPlayPauseView4 = this.b;
            if (replayPlayPauseView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                replayPlayPauseView4 = null;
            }
            C1669806Yz.LJFF(replayPlayPauseView4, UtilityKotlinExtentionsKt.LIZJ(36));
            ReplayPlayPauseView replayPlayPauseView5 = this.b;
            if (replayPlayPauseView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                replayPlayPauseView5 = null;
            }
            C1669806Yz.LIZIZ(replayPlayPauseView5, UtilityKotlinExtentionsKt.LIZJ(36));
            ImageView imageView4 = this.c;
            if (imageView4 != null) {
                C1669806Yz.LJFF(imageView4, UtilityKotlinExtentionsKt.LIZJ(36));
            }
            ImageView imageView5 = this.c;
            if (imageView5 != null) {
                C1669806Yz.LIZIZ(imageView5, UtilityKotlinExtentionsKt.LIZJ(36));
            }
            ImageView imageView6 = this.c;
            if (imageView6 != null) {
                C1669806Yz.LIZLLL(imageView6, UtilityKotlinExtentionsKt.LIZJ(6));
            }
            ImageView imageView7 = this.c;
            if (imageView7 != null) {
                imageView7.setBackgroundResource(R.drawable.__res_0x7f0870e5);
            }
            ReplayPlayPauseView replayPlayPauseView6 = this.b;
            if (replayPlayPauseView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
            } else {
                replayPlayPauseView = replayPlayPauseView6;
            }
            replayPlayPauseView.setMPauseWidth(UtilityKotlinExtentionsKt.LIZIZ(4.5f));
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtTl1 = replayDataContextLIZIZ.tl1()) != null && interfaceC1162204ZtTl1.getValue().booleanValue() && (imageView = this.c) != null) {
            imageView.setVisibility(8);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        InterfaceC1734406jz interfaceC1734406jzProvideVSPlayerTipService;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        long jLongValue;
        int iCurrentWatchDuration;
        C18365071c c18365071c;
        NextLiveData<Boolean> nextLiveData;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        C06YM c06ymProvideVSPlayerViewControlService;
        ALogger.d(this.a, "start onUnload");
        this.f.dispose();
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (c06ymProvideVSPlayerViewControlService = interfaceC1669606YxLJ.provideVSPlayerViewControlService(this.dataCenter)) != null) {
            c06ymProvideVSPlayerViewControlService.LJ(PlayerViewControl.KEY.VideoPlayControl);
        }
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtDl1 = replayDataContextLIZIZ.dl1()) != null && this.l == interfaceC1162204ZtDl1.getValue().intValue()) {
            InterfaceC1679306b6 interfaceC1679306b6 = (InterfaceC1679306b6) this.dataCenter.get("video_watch_record_logger_key", (String) null);
            C1718006hL c1718006hL = this.j;
            if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            if (interfaceC1679306b6 != null) {
                iCurrentWatchDuration = interfaceC1679306b6.currentWatchDuration();
            } else {
                iCurrentWatchDuration = (int) jLongValue;
            }
            int i = this.n;
            if (i < iCurrentWatchDuration) {
                iCurrentWatchDuration -= i;
            } else if (i <= iCurrentWatchDuration) {
                iCurrentWatchDuration = 0;
            }
            DataCenter dataCenter2 = this.dataCenter;
            if (dataCenter2 != null && (c18365071c = (C18365071c) dataCenter2.get("zygote_event_hub", (String) null)) != null && (nextLiveData = c18365071c.LIZIZ) != null && Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
                C1721806hx.LIZ(this.dataCenter).LIZLLL("play_time_v2", MapsKt__MapsKt.mapOf(TuplesKt.to("duration", String.valueOf(iCurrentWatchDuration)), TuplesKt.to("vs_start_watch_record", String.valueOf(this.f6292m)), TuplesKt.to("vs_exit_watch_record", String.valueOf(jLongValue)), TuplesKt.to("vs_max_watch_record", String.valueOf(this.k))), new Object[0]);
            }
            this.f6292m = -1;
            this.n = 0;
            this.contentView.setVisibility(0);
            this.contentView.setAlpha(1.0f);
            this.k = 0L;
        }
        VideoContext videoContext = this.i;
        if (videoContext != null) {
            videoContext.unregisterVideoPlayListener(this.r);
        }
        IReplayInnerProgressService iReplayInnerProgressService = this.g;
        if (iReplayInnerProgressService != null) {
            iReplayInnerProgressService.removeProgressChangeListener(this.q);
        }
        InterfaceC1669606Yx interfaceC1669606YxLJ2 = C1704906fE.LJ();
        if (interfaceC1669606YxLJ2 != null && (interfaceC1734406jzProvideVSPlayerTipService = interfaceC1669606YxLJ2.provideVSPlayerTipService(this.dataCenter)) != null) {
            interfaceC1734406jzProvideVSPlayerTipService.hidePlayerTip("ready_to_play_next");
        }
    }

    @Override // X.InterfaceC18373071k
    public final void onListDataChanged(List<? extends EpisodeGroup> list) {
        Jg();
    }

    public final void Ig(boolean z) {
        IReplayInnerProgressService iReplayInnerProgressService;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        long currentPosition;
        VideoStateInquirer videoStateInquirer;
        this.d--;
        ReplayPlayPauseView replayPlayPauseView = null;
        if (z) {
            ReplayPlayPauseView replayPlayPauseView2 = this.b;
            if (replayPlayPauseView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                replayPlayPauseView2 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(replayPlayPauseView2, new ACListenerS41S0100000_3(this, 115));
            if (!C1704806fD.LIZ(this.dataCenter) && (iReplayInnerProgressService = this.g) != null) {
                DataCenter dataCenter = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
                C1718006hL c1718006hLProvideContext = iReplayInnerProgressService.provideContext(dataCenter);
                if (c1718006hLProvideContext != null && (interfaceC1162204ZtBl1 = c1718006hLProvideContext.bl1()) != null) {
                    VideoContext videoContext = this.i;
                    if (videoContext != null && (videoStateInquirer = videoContext.getVideoStateInquirer()) != null) {
                        currentPosition = videoStateInquirer.getCurrentPosition();
                    } else {
                        currentPosition = 0;
                    }
                    interfaceC1162204ZtBl1.setValue(Long.valueOf(currentPosition));
                }
            }
            ReplayPlayPauseView replayPlayPauseView3 = this.b;
            if (replayPlayPauseView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                replayPlayPauseView3 = null;
            }
            if (!replayPlayPauseView3.getPlayStatus() && this.d < 0) {
                ReplayPlayPauseView replayPlayPauseView4 = this.b;
                if (replayPlayPauseView4 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
                } else {
                    replayPlayPauseView = replayPlayPauseView4;
                }
                replayPlayPauseView.LIZJ();
                return;
            }
            return;
        }
        ReplayPlayPauseView replayPlayPauseView5 = this.b;
        if (replayPlayPauseView5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
            replayPlayPauseView5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(replayPlayPauseView5, new ACListenerS41S0100000_3(this, 116));
        ReplayPlayPauseView replayPlayPauseView6 = this.b;
        if (replayPlayPauseView6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
            replayPlayPauseView6 = null;
        }
        if (!replayPlayPauseView6.getPlayStatus() || this.d >= 0) {
            return;
        }
        ReplayPlayPauseView replayPlayPauseView7 = this.b;
        if (replayPlayPauseView7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mIvPlay");
        } else {
            replayPlayPauseView = replayPlayPauseView7;
        }
        replayPlayPauseView.LIZIZ();
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0230  */
    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onLoad(java.lang.Object[] r21) {
        /*
            Method dump skipped, instructions count: 758
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.chatroom.replay.element.ReplayPlayControlWidget.onLoad(java.lang.Object[]):void");
    }
}
