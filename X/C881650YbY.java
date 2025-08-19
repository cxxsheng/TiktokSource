package X;

import android.graphics.Rect;
import android.graphics.SurfaceTexture;
import android.view.Surface;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityAutoPlayConfig;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.media.SearchVideoDataProvider;
import com.ss.android.ugc.aweme.search.delegates.SearchScrollStateManager;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.CommodityGridPlayManager;
import com.ss.android.ugc.aweme.xsearch.commoditygrid.ILynxCommodityGrid;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import kotlin.Deprecated;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YbY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C881650YbY extends C881420YbB {
    public final CommodityGridPlayManager w;
    public final ILynxCommodityGrid.PlayConfig x;
    public C0Y2H y;

    @Override // X.C881420YbB, com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final void LJI() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.b, LJIJJLI());
        this.g.left = LJIJJLI()[0];
        Rect rect = this.g;
        int i = LJIJJLI()[1];
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        rect.top = i + ((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), this.h.getFocusAreaTop()));
        this.g.right = LJIJJLI()[0] + this.b.getWidth();
        this.g.bottom = (LJIJJLI()[1] + this.b.getHeight()) - ((int) UIUtils.dip2Px(appContextManager.getApplicationContext(), this.h.getFocusAreaBottom()));
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea, com.ss.android.ugc.aweme.flowfeed.utils.IHittingArea
    public final ScrollStateObserver LJIILJJIL(Set<? extends ScrollStateObserver> observers) {
        Intrinsics.checkNotNullParameter(observers, "observers");
        ScrollStateObserver scrollStateObserverLJIILJJIL = super.LJIILJJIL(observers);
        if (scrollStateObserverLJIILJJIL == null) {
            return null;
        }
        return scrollStateObserverLJIILJJIL;
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final void LJJII(long j) {
        Long delayStartPlay;
        LJI();
        ILynxCommodityGrid.PlayConfig playConfig = this.x;
        if (playConfig != null && (delayStartPlay = playConfig.getDelayStartPlay()) != null) {
            long jLongValue = delayStartPlay.longValue();
            if (jLongValue > 0) {
                j = jLongValue;
            }
        }
        super.LJJII(j);
    }

    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final boolean LJIIJ(Queue<ScrollStateObserver> observers) {
        ScrollStateObserver scrollStateObserver;
        Intrinsics.checkNotNullParameter(observers, "observers");
        if (!this.i || (scrollStateObserver = this.f9360m) == null || !((LinkedList) observers).contains(scrollStateObserver) || CollectionsKt___CollectionsKt.indexOf(observers, this.f9360m) == 0) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.0Y2H] */
    @Override // com.ss.android.ugc.aweme.discover.commodity.helper.SearchCommodityHittingArea
    public final void LJJIJ(final ScrollStateObserver scrollStateObserver) {
        long jLongValue;
        Long playNextTime;
        Long delayStartPlay;
        Long delayStartPlay2;
        Long playNextTime2;
        if (scrollStateObserver == 0) {
            return;
        }
        long jLongValue2 = 0;
        if (scrollStateObserver instanceof InterfaceC881830Ybq) {
            InterfaceC881830Ybq interfaceC881830Ybq = (InterfaceC881830Ybq) scrollStateObserver;
            if (interfaceC881830Ybq.LIZ()) {
                LJJIIZI(this.h.getLivePlaySession());
                return;
            }
            if (this.h.getVideoPlaySession() > 0) {
                LJJIIZI(this.h.getVideoPlaySession());
                return;
            } else {
                if (Intrinsics.areEqual(scrollStateObserver, this.n)) {
                    return;
                }
                this.n = scrollStateObserver;
                interfaceC881830Ybq.LJI(new Runnable() { // from class: X.0Ybh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ((InterfaceC881830Ybq) scrollStateObserver).LIZLLL();
                        this.LJJII(0L);
                    }
                });
                return;
            }
        }
        if (scrollStateObserver instanceof C0Y9H) {
            long videoPlaySession = this.h.getVideoPlaySession();
            ILynxCommodityGrid.PlayConfig playConfig = this.x;
            if (playConfig != null && (playNextTime2 = playConfig.getPlayNextTime()) != null) {
                long jLongValue3 = playNextTime2.longValue();
                if (jLongValue3 > 0) {
                    videoPlaySession = jLongValue3 + LivePhotoEditExperiments.DEFAULT;
                }
            }
            if (videoPlaySession > 0) {
                ILynxCommodityGrid.PlayConfig playConfig2 = this.x;
                if (playConfig2 != null && (delayStartPlay2 = playConfig2.getDelayStartPlay()) != null) {
                    jLongValue2 = delayStartPlay2.longValue();
                }
                LJJIIZI(videoPlaySession + jLongValue2);
                final SearchVideoDataProvider searchVideoDataProvider = ((C0Y9H) scrollStateObserver).u;
                if (searchVideoDataProvider == null) {
                    return;
                }
                final C0Y2H c0y2h = this.y;
                if (c0y2h != null) {
                    TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler, "SearchCommodityGridHittingArea_tryTriggerNext");
                    transmitHandler.post(new Runnable() { // from class: X.0Y3M
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            searchVideoDataProvider.LIZLLL(c0y2h);
                        }
                    });
                }
                ?? r1 = new C0Y3F() { // from class: X.0Y2H
                    @Override // X.C0Y3F, X.InterfaceC873680Y9b
                    public final void LJIIIIZZ() {
                    }

                    @Override // X.C0Y3F, X.InterfaceC873680Y9b
                    public final void LJIIIZ() {
                    }

                    @Override // X.C0Y3F, X.InterfaceC873680Y9b
                    public final void LJJLI() {
                    }

                    @Override // X.C0Y3F, X.InterfaceC873680Y9b
                    public final void LJJLIIIJLJLI() {
                    }

                    @Override // X.InterfaceC873680Y9b
                    public final View LJJLIIIJLLLLLLLZ() {
                        return null;
                    }

                    @Override // X.C0Y3F
                    public final void LJJLJLI(int i) {
                    }

                    @Override // X.InterfaceC873680Y9b
                    public final void LLIFFJFJJ() {
                    }

                    @Override // X.InterfaceC873680Y9b
                    public final String M1() {
                        return "defaultString";
                    }

                    @Override // X.C0Y3F
                    public final boolean S3() {
                        return true;
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final OnUIPlayListener getWrapperedListener() {
                        return null;
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onBufferedPercent(String str, long j, int i) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onBufferedTimeMs(String str, long j) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onBuffering(String str, boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onBuffering(boolean z) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onCompleteLoaded(String str, boolean z) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onDecoderBuffering(String str, boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onDecoderBuffering(boolean z) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                        OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                        OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                        OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPausePlay(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayCompleted(String str, int i) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayCompletedFirstTime(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onPlayFailed(MediaError mediaError) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayFailed(String str, MediaError mediaError) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayPause(String str) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayPrepare(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayPrepared(String str) {
                        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onPlayProgressChange(float f) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayProgressChange(String str, long j, long j2) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayRelease(String str) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayStop(String str) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayStop(String str, JSONObject jSONObject) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayStop(String str, boolean z) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlaying(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPreRenderSessionMissed(String str) {
                    }

                    @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPreparePlay(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onRenderFirstFrameFromResume(String str) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onRenderReady(PlayerEvent playerEvent) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onResumePlay(String str) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    @Deprecated(message = "")
                    public final void onRetryOnError(MediaError mediaError) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onRetryOnError(String str, MediaError mediaError) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onSeekEnd(String str, boolean z) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onSeekStart(String str, int i, float f) {
                    }

                    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final /* synthetic */ void onSpeedChanged(String str, float f) {
                        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                    }

                    @Override // X.C0Y3F, X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(int i, int i2) {
                    }

                    @Override // X.C0Y3F, X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed() {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                    }

                    @Override // X.C0Y3F, X.InterfaceC20176913qO
                    public final void onSurfaceTextureSizeChanged(int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.C0Y3F, X.InterfaceC20176913qO
                    public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onVideoSizeChanged(String str, int i, int i2) {
                    }

                    @Override // X.C0Y3F, X.InterfaceC873680Y9b
                    public final void releaseMedia() {
                    }

                    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                    }

                    @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public final void onPlayCompleted(String str) {
                        this.a.LJJII(0L);
                        TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler2, "SearchCommodityGridHittingArea$tryTriggerNext$3$2_onPlayCompleted");
                        final SearchVideoDataProvider searchVideoDataProvider2 = searchVideoDataProvider;
                        transmitHandler2.post(new Runnable() { // from class: X.0Y2I
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                searchVideoDataProvider2.LIZLLL(this);
                            }
                        });
                    }

                    @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                    public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                        C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
                    }

                    @Override // X.InterfaceC20176913qO
                    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                        onSurfaceAvailable(i, i2);
                    }
                };
                this.y = r1;
                searchVideoDataProvider.LIZ(r1);
                return;
            }
            if (Intrinsics.areEqual(scrollStateObserver, this.n)) {
                return;
            }
            this.n = scrollStateObserver;
            final SearchVideoDataProvider searchVideoDataProvider2 = ((C0Y9H) scrollStateObserver).u;
            if (searchVideoDataProvider2 == null) {
                return;
            }
            searchVideoDataProvider2.LIZ(new C0Y3F() { // from class: X.0Y2J
                @Override // X.C0Y3F, X.InterfaceC873680Y9b
                public final void LJIIIIZZ() {
                }

                @Override // X.C0Y3F, X.InterfaceC873680Y9b
                public final void LJIIIZ() {
                }

                @Override // X.C0Y3F, X.InterfaceC873680Y9b
                public final void LJJLI() {
                }

                @Override // X.C0Y3F, X.InterfaceC873680Y9b
                public final void LJJLIIIJLJLI() {
                }

                @Override // X.InterfaceC873680Y9b
                public final View LJJLIIIJLLLLLLLZ() {
                    return null;
                }

                @Override // X.C0Y3F
                public final void LJJLJLI(int i) {
                }

                @Override // X.InterfaceC873680Y9b
                public final void LLIFFJFJJ() {
                }

                @Override // X.InterfaceC873680Y9b
                public final String M1() {
                    return "defaultString";
                }

                @Override // X.C0Y3F
                public final boolean S3() {
                    return true;
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final OnUIPlayListener getWrapperedListener() {
                    return null;
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBufferedPercent(String str, long j, int i) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBufferedTimeMs(String str, long j) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBuffering(String str, boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onBuffering(boolean z) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onCompleteLoaded(String str, boolean z) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onDecoderBuffering(String str, boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onDecoderBuffering(boolean z) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onFrameAboutToBeRendered(int i, long j, long j2, Map map) {
                    OnUIPlayListener.CC.$default$onFrameAboutToBeRendered(this, i, j, j2, map);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    OnUIPlayListener.CC.$default$onManualResolutionChanged(this, str, manualResolution, i);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onMaskInfoCallback(String str, BarrageMaskData barrageMaskData) {
                    OnUIPlayListener.CC.$default$onMaskInfoCallback(this, str, barrageMaskData);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPausePlay(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str, int i) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onPlayFailed(MediaError mediaError) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayFailed(String str, MediaError mediaError) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayPause(String str) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayPrepare(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayPrepared(String str) {
                    OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onPlayProgressChange(float f) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
                    OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayRelease(String str) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayStop(String str) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayStop(String str, JSONObject jSONObject) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayStop(String str, boolean z) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlaying(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPreRenderSessionMissed(String str) {
                }

                @Override // X.C0Y3F, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPreparePlay(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPreparePlay(String str, PlayerEvent playerEvent) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrameFromResume(String str) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onRenderReady(PlayerEvent playerEvent) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onResumePlay(String str) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                @Deprecated(message = "")
                public final void onRetryOnError(MediaError mediaError) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onRetryOnError(String str, MediaError mediaError) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
                    OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onSeekEnd(String str, boolean z) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onSeekStart(String str, int i, float f) {
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final /* synthetic */ void onSpeedChanged(String str, float f) {
                    OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
                }

                @Override // X.C0Y3F, X.InterfaceC20176913qO
                public final void onSurfaceAvailable(int i, int i2) {
                }

                @Override // X.C0Y3F, X.InterfaceC20176913qO
                public final void onSurfaceDestroyed() {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
                }

                @Override // X.C0Y3F, X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
                }

                @Override // X.C0Y3F, X.InterfaceC20176913qO
                public final void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onVideoSizeChanged(String str, int i, int i2) {
                }

                @Override // X.C0Y3F, X.InterfaceC873680Y9b
                public final void releaseMedia() {
                }

                @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
                public final void onViewAttachedToWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // X.C0Y3F, android.view.View.OnAttachStateChangeListener
                public final void onViewDetachedFromWindow(View v) {
                    Intrinsics.checkNotNullParameter(v, "v");
                }

                @Override // X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onPlayCompleted(String str) {
                    C881650YbY c881650YbY = this.a;
                    c881650YbY.w.c = true;
                    c881650YbY.LJI();
                    this.a.LJJII(0L);
                    TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                    QmiHandler.setName2(transmitHandler2, "SearchCommodityGridHittingArea$tryTriggerNext$4_onPlayCompleted");
                    final SearchVideoDataProvider searchVideoDataProvider3 = searchVideoDataProvider2;
                    transmitHandler2.post(new Runnable() { // from class: X.0Y2K
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            searchVideoDataProvider3.LIZLLL(this);
                        }
                    });
                }

                @Override // X.C0Y3F, X.C0Y3G, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    C0Y3H.onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // X.InterfaceC20176913qO
                public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
                    onSurfaceAvailable(i, i2);
                }
            });
            return;
        }
        if (scrollStateObserver instanceof C0Y9G) {
            ILynxCommodityGrid.PlayConfig playConfig3 = this.x;
            if (playConfig3 != null && (delayStartPlay = playConfig3.getDelayStartPlay()) != null) {
                jLongValue = delayStartPlay.longValue();
            } else {
                jLongValue = 0;
            }
            long livePlaySession = this.h.getLivePlaySession();
            ILynxCommodityGrid.PlayConfig playConfig4 = this.x;
            if (playConfig4 != null && (playNextTime = playConfig4.getPlayNextTime()) != null) {
                long jLongValue4 = playNextTime.longValue();
                if (jLongValue4 > 0) {
                    livePlaySession = jLongValue4 + LivePhotoEditExperiments.DEFAULT;
                }
            }
            LJJIIZI(jLongValue + livePlaySession);
            return;
        }
        LJJIIZ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C881650YbY(FragmentActivity fragmentActivity, View view, SearchScrollStateManager manager, CommodityGridPlayManager parentPlayManager, ILynxCommodityGrid.PlayConfig playConfig, C2290951Ef4 backFromDetailPositionGetter) {
        int iLIZIZ;
        int iLIZLLL;
        Lifecycle lifecycle;
        Integer playWithoutCover;
        Integer session;
        Integer session2;
        super(fragmentActivity, view, manager, backFromDetailPositionGetter);
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(manager, "manager");
        Intrinsics.checkNotNullParameter(parentPlayManager, "parentPlayManager");
        Intrinsics.checkNotNullParameter(backFromDetailPositionGetter, "backFromDetailPositionGetter");
        this.w = parentPlayManager;
        this.x = playConfig;
        C881820Ybp c881820Ybp = C881810Ybo.LIZ;
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig = this.h;
        if (playConfig != null && (session2 = playConfig.getSession()) != null) {
            iLIZIZ = session2.intValue();
        } else {
            iLIZIZ = c881820Ybp.LIZIZ();
        }
        searchCommodityAutoPlayConfig.setLivePlaySession(iLIZIZ * 1000);
        SearchCommodityAutoPlayConfig searchCommodityAutoPlayConfig2 = this.h;
        if (playConfig != null && (session = playConfig.getSession()) != null) {
            iLIZLLL = session.intValue();
        } else {
            iLIZLLL = c881820Ybp.LIZLLL();
        }
        searchCommodityAutoPlayConfig2.setVideoPlaySession(iLIZLLL * 1000);
        boolean z = false;
        if (playConfig != null && (playWithoutCover = playConfig.getPlayWithoutCover()) != null && playWithoutCover.intValue() == 1) {
            z = true;
        }
        this.i = z;
        if (fragmentActivity != null && (lifecycle = fragmentActivity.getLifecycle()) != null) {
            final WeakReference weakReference = new WeakReference(this);
            lifecycle.addObserver(new ByteXGenericLifecycleObserver(weakReference) { // from class: X.0YX5
                public final WeakReference<C881650YbY> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_PAUSE) {
                        onPause();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
                public final void onPause() {
                    C881650YbY c881650YbY = this.a.get();
                    if (c881650YbY != null) {
                        c881650YbY.LIZIZ();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "searchCommodityGridHittingArea");
                    this.a = weakReference;
                }
            });
        }
    }
}
