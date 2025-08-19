package X;

import Y.ARunnableS387S0100000_51;
import android.os.SystemClock;
import android.view.Surface;
import com.GlobalProxyLancet;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.ErrorCode;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.LoadingState;
import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.texturerender.VideoSurface;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.VideoEngineListener;
import com.ss.ttvideoengine.utils.Error;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GsF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2350081GsF implements VideoEngineListener {
    public final C2350071GsE a;
    public final InterfaceC2350101GsH b;
    public long c;
    public long d;
    public final TransmitHandler e;

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onFirstAVSyncFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onFirstAVSyncFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onRefreshSurface(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onRefreshSurface(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ int onSetSurface(TTVideoEngine tTVideoEngine, VideoSurface videoSurface, Surface surface) {
        return VideoEngineListener.CC.$default$onSetSurface(this, tTVideoEngine, videoSurface, surface);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final /* synthetic */ void onVideoSecondFrame(TTVideoEngine tTVideoEngine) {
        VideoEngineListener.CC.$default$onVideoSecondFrame(this, tTVideoEngine);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoSizeChanged(TTVideoEngine tTVideoEngine, int i, int i2) {
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onVideoStatusException(int i) {
    }

    public final void LIZ() {
        long currentPlaybackTime = this.a.getCurrentPlaybackTime();
        if (currentPlaybackTime != this.c) {
            this.b.LJFF(this.a, currentPlaybackTime);
            if (Math.abs(currentPlaybackTime - this.d) >= 500) {
                this.b.LJIIJJI(this.a, currentPlaybackTime);
                this.d = currentPlaybackTime;
            }
            this.c = currentPlaybackTime;
        }
        this.e.postAtTime(new ARunnableS387S0100000_51(this, 9), this, SystemClock.uptimeMillis() + 50);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onCompletion(TTVideoEngine tTVideoEngine) {
        C2349701Grd.LIZ("TTAudioEngineImpl");
        this.b.LJII(this.a);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepare(TTVideoEngine tTVideoEngine) {
        C2349701Grd.LIZ("TTAudioEngineImpl");
        this.b.LJIIL(this.a);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onPrepared(TTVideoEngine tTVideoEngine) {
        C2349701Grd.LIZ("TTAudioEngineImpl");
        this.b.LJIILJJIL(this.a);
        C2350071GsE c2350071GsE = this.a;
        c2350071GsE.LJFF = true;
        if (c2350071GsE.LJI) {
            c2350071GsE.LIZ(-1L);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onRenderStart(TTVideoEngine tTVideoEngine) {
        C2349701Grd.LIZ("TTAudioEngineImpl");
        this.b.LJIIIIZZ(this.a);
        this.b.LJIIJ(this.a, PlaybackState.PLAYBACK_STATE_START);
        C2350071GsE c2350071GsE = this.a;
        long j = c2350071GsE.LJII;
        c2350071GsE.LJII = 0L;
        if (j > 0) {
            c2350071GsE.LJ(j, null);
        }
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onError(Error error) {
        ErrorCode errorCode;
        if (error == null) {
            errorCode = ErrorCode.UNKNOWN;
        } else if (error.getType() != 1001 && error.getType() != 1003 && error.getType() != 1000) {
            errorCode = ErrorCode.UNKNOWN;
        } else {
            errorCode = ErrorCode.NETWORK_ERROR;
        }
        C2349701Grd c2349701Grd = C2349701Grd.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> onError()  internal  --- errorCode is ");
        sb.append(errorCode.name());
        c2349701Grd.LIZIZ("TTAudioEngineImpl", StringBuilderCache.release(sb));
        this.b.LJ(errorCode);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onBufferingUpdate(TTVideoEngine tTVideoEngine, int i) {
        this.b.LJIILIIL(this.a);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public final void onStreamChanged(TTVideoEngine tTVideoEngine, int i) {
        this.b.LJI(this.a);
    }

    public C2350081GsF(C2350071GsE engine, InterfaceC2350101GsH impl) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Intrinsics.checkNotNullParameter(impl, "impl");
        this.a = engine;
        this.b = impl;
        this.c = Long.MIN_VALUE;
        this.d = Long.MIN_VALUE;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TTAudioEngineImpl$VideoEngineListenerAdapter_<init>_mainThreadHandler");
        this.e = transmitHandler;
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onLoadStateChanged(TTVideoEngine tTVideoEngine, int i) {
        LoadingState loadingState;
        if (i != 1) {
            if (i != 2) {
                loadingState = LoadingState.LOAD_STATE_ERROR;
            } else {
                loadingState = LoadingState.LOAD_STATE_STALLED;
            }
        } else {
            loadingState = LoadingState.LOAD_STATE_PLAYABLE;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> onLoadStateChanged()  internal --- state is ");
        sb.append(loadingState.name());
        StringBuilderCache.release(sb);
        C2349701Grd.LIZ("TTAudioEngineImpl");
        this.b.LJIIIZ(this.a, loadingState);
    }

    @Override // com.ss.ttvideoengine.VideoEngineListener
    public void onPlaybackStateChanged(TTVideoEngine tTVideoEngine, int i) {
        if (i == 1 || i == 2) {
            this.a.LJI = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" ---> onPlaybackStateChanged()  internal  ---  current state is ");
        sb.append(C2349781Grl.LIZ(i).name());
        StringBuilderCache.release(sb);
        C2349701Grd.LIZ("TTAudioEngineImpl");
        if (i == 1) {
            this.e.postAtTime(new ARunnableS387S0100000_51(this, 8), this, SystemClock.uptimeMillis() + 50);
        } else {
            this.b.LJIIJJI(this.a, this.a.getCurrentPlaybackTime());
            QmiHandler.removeCallbacksAndMessages2(this.e, this);
        }
        this.b.LJIIJ(this.a, C2349781Grl.LIZ(i));
    }
}
