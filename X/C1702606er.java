package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayDataContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.cache.historyprogress.ReplayProgressUtil;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeVideo;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06er, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1702606er extends LiveRecyclableWidget implements InterfaceC18375071m {
    public Episode a;
    public IReplayInnerProgressService b;
    public C1718006hL c;
    public long e;
    public int d = 1;
    public final long f = 5000;
    public final C1702706es g = new InterfaceC1716706h8() { // from class: X.06es
        @Override // X.InterfaceC1716706h8
        public final void LJIJ() {
        }

        @Override // X.InterfaceC1716706h8
        public final void LJJIJL() {
        }

        @Override // X.InterfaceC1716706h8
        public final void LLIILZL() {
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
            long jLongValue;
            InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
            C1702606er c1702606er = this.a;
            IReplayInnerProgressService iReplayInnerProgressService = c1702606er.b;
            if (iReplayInnerProgressService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressService");
                iReplayInnerProgressService = null;
            }
            DataCenter dataCenter = c1702606er.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C1718006hL c1718006hLProvideContext = iReplayInnerProgressService.provideContext(dataCenter);
            if (c1718006hLProvideContext != null && (interfaceC1162204ZtBl1 = c1718006hLProvideContext.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            c1702606er.Ig(jLongValue);
        }

        @Override // X.InterfaceC1716706h8
        public final void onPlayPause() {
            long jLongValue;
            InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
            C1702606er c1702606er = this.a;
            IReplayInnerProgressService iReplayInnerProgressService = c1702606er.b;
            if (iReplayInnerProgressService == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressService");
                iReplayInnerProgressService = null;
            }
            DataCenter dataCenter = c1702606er.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            C1718006hL c1718006hLProvideContext = iReplayInnerProgressService.provideContext(dataCenter);
            if (c1718006hLProvideContext != null && (interfaceC1162204ZtBl1 = c1718006hLProvideContext.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            c1702606er.Ig(jLongValue);
        }

        @Override // X.InterfaceC1716706h8
        public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
            Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
        }

        @Override // X.InterfaceC1716706h8
        public final void ye(float f, long j, boolean z) {
            long jLongValue;
            InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
            C1718006hL c1718006hL = this.a.c;
            if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
                jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
            } else {
                jLongValue = 0;
            }
            long jCurrentTimeMillis = System.currentTimeMillis();
            C1702606er c1702606er = this.a;
            if (jCurrentTimeMillis - c1702606er.e > c1702606er.f) {
                c1702606er.e = System.currentTimeMillis();
                this.a.Ig(jLongValue);
            }
        }
    };

    @Override // X.InterfaceC18375071m
    public final void JO(C1706906fY c1706906fY) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // X.InterfaceC18375071m
    public final void Vy() {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        IReplayInnerProgressService iReplayInnerProgressService = this.b;
        if (iReplayInnerProgressService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressService");
            iReplayInnerProgressService = null;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1718006hL c1718006hLProvideContext = iReplayInnerProgressService.provideContext(dataCenter);
        if (c1718006hLProvideContext != null && (interfaceC1162204ZtBl1 = c1718006hLProvideContext.bl1()) != null) {
            jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        Ig(jLongValue);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        long jLongValue;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        super.onPause();
        IReplayInnerProgressService iReplayInnerProgressService = this.b;
        if (iReplayInnerProgressService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressService");
            iReplayInnerProgressService = null;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        C1718006hL c1718006hLProvideContext = iReplayInnerProgressService.provideContext(dataCenter);
        if (c1718006hLProvideContext != null && (interfaceC1162204ZtBl1 = c1718006hLProvideContext.bl1()) != null) {
            jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
        } else {
            jLongValue = 0;
        }
        Ig(jLongValue);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        boolean z;
        InterfaceC1162704Zy<Episode> episode;
        Episode value;
        long jLongValue;
        Integer numValueOf;
        EpisodeVideo episodeVideo;
        InterfaceC1162204Zt<Long> interfaceC1162204ZtBl1;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        if (replayDataContextLIZIZ != null && (interfaceC1162204ZtDl1 = replayDataContextLIZIZ.dl1()) != null && this.d == interfaceC1162204ZtDl1.getValue().intValue()) {
            z = true;
        } else {
            z = false;
        }
        IReplayInnerProgressService iReplayInnerProgressService = null;
        if (z) {
            DataCenter dataCenter2 = this.dataCenter;
            c1704406f9.getClass();
            ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
            if (replayDataContextLIZIZ2 != null && (episode = replayDataContextLIZIZ2.getEpisode()) != null && (value = episode.getValue()) != null) {
                long id = value.getId();
                C1718006hL c1718006hL = this.c;
                if (c1718006hL != null && (interfaceC1162204ZtBl1 = c1718006hL.bl1()) != null) {
                    jLongValue = interfaceC1162204ZtBl1.getValue().longValue();
                } else {
                    jLongValue = 0;
                }
                Episode episode2 = this.a;
                if (episode2 != null && (episodeVideo = episode2.video) != null) {
                    numValueOf = Integer.valueOf(episodeVideo.videoCode);
                } else {
                    numValueOf = null;
                }
                ReplayProgressUtil.LIZIZ(id, jLongValue, 0, numValueOf);
            }
        }
        IReplayInnerProgressService iReplayInnerProgressService2 = this.b;
        if (iReplayInnerProgressService2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("progressService");
        } else {
            iReplayInnerProgressService = iReplayInnerProgressService2;
        }
        iReplayInnerProgressService.removeProgressChangeListener(this.g);
    }

    public final void Ig(long j) {
        InterfaceC1702406ep<InterfaceC1732506jg> interfaceC1702406epEl1;
        InterfaceC1732506jg value;
        C1819406xh c1819406xhLIZLLL;
        NextLiveData<Boolean> nextLiveData;
        if (j > 0) {
            InterfaceC1819206xf interfaceC1819206xfLIZJ = C1704906fE.LIZJ();
            boolean z = true;
            if (interfaceC1819206xfLIZJ == null || !interfaceC1819206xfLIZJ.LJIJI(this.dataCenter)) {
                C1704406f9 c1704406f9 = ReplayDataContext.Q;
                DataCenter dataCenter = this.dataCenter;
                c1704406f9.getClass();
                ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
                if (replayDataContextLIZIZ == null || (interfaceC1702406epEl1 = replayDataContextLIZIZ.el1()) == null || (value = interfaceC1702406epEl1.getValue()) == null || (c1819406xhLIZLLL = value.LIZLLL()) == null || (nextLiveData = c1819406xhLIZLLL.LIZIZ) == null || !Intrinsics.areEqual(nextLiveData.getValue(), Boolean.TRUE)) {
                    z = false;
                }
            }
            Episode episode = this.a;
            if (episode != null) {
                long id = episode.getId();
                if (z) {
                    j = 0;
                }
                ReplayProgressUtil.LIZJ(id, j);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Episode value;
        int iIntValue;
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtDl1;
        InterfaceC1162704Zy<Episode> episode;
        C1704406f9 c1704406f9 = ReplayDataContext.Q;
        DataCenter dataCenter = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ = C1704406f9.LIZIZ(dataCenter);
        IReplayInnerProgressService iReplayInnerProgressService = null;
        if (replayDataContextLIZIZ != null && (episode = replayDataContextLIZIZ.getEpisode()) != null) {
            value = episode.getValue();
        } else {
            value = null;
        }
        this.a = value;
        DataCenter dataCenter2 = this.dataCenter;
        c1704406f9.getClass();
        ReplayDataContext replayDataContextLIZIZ2 = C1704406f9.LIZIZ(dataCenter2);
        if (replayDataContextLIZIZ2 != null && (interfaceC1162204ZtDl1 = replayDataContextLIZIZ2.dl1()) != null) {
            iIntValue = interfaceC1162204ZtDl1.getValue().intValue();
        } else {
            iIntValue = 1;
        }
        this.d = iIntValue;
        InterfaceC1669606Yx interfaceC1669606YxLJ = C1704906fE.LJ();
        if (interfaceC1669606YxLJ != null && (iReplayInnerProgressServiceProvideVSProgressService = interfaceC1669606YxLJ.provideVSProgressService(this.dataCenter)) != null) {
            this.b = iReplayInnerProgressServiceProvideVSProgressService;
            DataCenter dataCenter3 = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter3, "dataCenter");
            this.c = iReplayInnerProgressServiceProvideVSProgressService.provideContext(dataCenter3);
            IReplayInnerProgressService iReplayInnerProgressService2 = this.b;
            if (iReplayInnerProgressService2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("progressService");
            } else {
                iReplayInnerProgressService = iReplayInnerProgressService2;
            }
            iReplayInnerProgressService.addProgressChangeListener(this.g);
        }
    }
}
