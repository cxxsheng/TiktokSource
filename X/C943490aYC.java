package X;

import android.content.Context;
import android.graphics.Rect;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.ReadableMap;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.widget.LinearGradientDraweeView;
import com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.lvideo.theater.LVTServiceImpl;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.search.components.dynamic.SearchMediaCenter;
import com.ss.android.ugc.aweme.search.components.model.SearchBtmInfo;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.search.utils.SearchTools;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.ContentChargeStruct;
import defpackage.v2;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS853S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0aYC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C943490aYC extends FrameLayout implements InterfaceC873680Y9b, C0YAW, InterfaceC1689750txq, InterfaceC889180Ynh, InterfaceC20185713ro {
    public InterfaceC943460aY9 a;
    public InterfaceC942030aVq b;
    public int c;
    public Object d;
    public boolean e;
    public boolean f;
    public final Map<String, Object> g;
    public final ViewGroup h;
    public final LinearGradientDraweeView i;
    public final View j;
    public final LinearLayout k;
    public final DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f2746m;
    public a0 n;
    public final C943500aYD o;

    @Override // X.InterfaceC889180Ynh
    public final InterfaceC873680Y9b LJIIJ() {
        return this;
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this;
    }

    @Override // X.InterfaceC1689750txq
    public final void LJJZZIII(boolean z) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLJ(float f) {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLLLLL(float f, int i) {
    }

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    @Override // X.InterfaceC1689750txq
    public final void O0(BarrageMaskData barrageMaskData) {
    }

    @Override // X.InterfaceC1689750txq
    public final void X0() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
    }

    @Override // X.InterfaceC1689750txq
    public final void j1() {
    }

    @Override // X.InterfaceC1689750txq
    public final void jr(int i, long j) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedPercent(String str, long j, int i) {
        OnUIPlayListener.CC.$default$onBufferedPercent(this, str, j, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBufferedTimeMs(String str, long j) {
        OnUIPlayListener.CC.$default$onBufferedTimeMs(this, str, j);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onBuffering(this, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onCompleteLoaded(String str, boolean z) {
        OnUIPlayListener.CC.$default$onCompleteLoaded(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, str, z, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onDecoderBuffering(boolean z) {
        OnUIPlayListener.CC.$default$onDecoderBuffering(this, z);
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

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPause(String str) {
        OnUIPlayListener.CC.$default$onPlayPause(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepare(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayPrepared(String str) {
        OnUIPlayListener.CC.$default$onPlayPrepared(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(float f) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayProgressChange(String str, long j, long j2, boolean z) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayRelease(String str) {
        OnUIPlayListener.CC.$default$onPlayRelease(this, str);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayStop() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, boolean z) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str) {
        OnUIPlayListener.CC.$default$onPlaying(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlaying(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPreRenderReady(String str) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreRenderSessionMissed(String str) {
        OnUIPlayListener.CC.$default$onPreRenderSessionMissed(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPreparePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPreparePlay(this, str, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPrepared() {
    }

    @Override // X.InterfaceC1689750txq
    public final void onPreparing() {
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderFirstFrameFromResume(String str) {
        OnUIPlayListener.CC.$default$onRenderFirstFrameFromResume(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRenderReady(PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRenderReady(this, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onReplay() {
    }

    @Override // X.InterfaceC1689750txq
    public final void onResume() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onResumePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onRetryOnError(this, str, mediaError, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekEnd(String str, boolean z) {
        OnUIPlayListener.CC.$default$onSeekEnd(this, str, z);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSeekStart(String str, int i, float f) {
        OnUIPlayListener.CC.$default$onSeekStart(this, str, i, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onSpeedChanged(String str, float f) {
        OnUIPlayListener.CC.$default$onSpeedChanged(this, str, f);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    public void setAweme(String aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void setAwemeIndex(C0Y4G awemeIndex) {
        Intrinsics.checkNotNullParameter(awemeIndex, "awemeIndex");
    }

    public void setBtmInfo(SearchBtmInfo btmInfo) {
        Intrinsics.checkNotNullParameter(btmInfo, "btmInfo");
    }

    public void setEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
    }

    public void setGuide(boolean z) {
    }

    public void setProgressBar(boolean z) {
    }

    @Override // X.InterfaceC889180Ynh
    public final ScrollStateObserver n2() {
        return this.o;
    }

    @Override // X.C0Y8T
    public final int sessionId() {
        return this.c;
    }

    @Override // X.InterfaceC20185713ro
    public final void LIZ() {
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.LIZ();
        }
    }

    private final FrameLayout getCore() {
        Object value = this.f2746m.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        this.e = false;
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.pause();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        this.e = false;
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.pause();
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        this.e = false;
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.resume();
        }
    }

    @Override // X.InterfaceC20185713ro
    public ISimPlayer getPlayer() {
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            return interfaceC943460aY9.getPlayer();
        }
        return null;
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.release();
        }
        this.d = null;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        LJIIIZ();
        EventBusWrapper.unregister(this);
        SearchMediaCenter.LIZ.LJIJ(this);
        a0 a0Var = this.n;
        if (a0Var != null) {
            a0Var.LJIJJ(this.o);
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        LinearGradientDraweeView linearGradientDraweeView;
        if (!this.e) {
            InterfaceC943460aY9 interfaceC943460aY9 = this.a;
            if (interfaceC943460aY9 != null) {
                interfaceC943460aY9.LIZJ(this.d, getCore(), this.g);
            }
            LinearGradientDraweeView linearGradientDraweeView2 = this.i;
            if ((linearGradientDraweeView2 == null || linearGradientDraweeView2.getVisibility() != 8) && (linearGradientDraweeView = this.i) != null) {
                linearGradientDraweeView.setVisibility(8);
            }
            this.e = true;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        a0 a0Var;
        super.onAttachedToWindow();
        EventBusWrapper.register(this);
        if (this.f) {
            C0YSS c0yssLIZ = C1220080hkJ.LIZ(this);
            if (c0yssLIZ != null) {
                a0Var = c0yssLIZ.LIZ;
            } else {
                a0Var = null;
            }
            this.n = a0Var;
            SearchMediaCenter.LIZ.LJIILJJIL(this);
            a0 a0Var2 = this.n;
            if (a0Var2 != null) {
                a0Var2.LJIJI(this.o);
            }
        }
    }

    public void setAutoPlay(boolean z) {
        this.f = z;
    }

    @Override // X.C0Y8T
    public final void LJII(int i) {
        if (this.c == i) {
            this.c = -1;
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    public void setLongAweme(String longAweme) {
        Intrinsics.checkNotNullParameter(longAweme, "longAweme");
    }

    public final void setEventChangeListener(InterfaceC942030aVq interfaceC942030aVq) {
        this.b = interfaceC942030aVq;
        if (interfaceC942030aVq != null) {
            LVTServiceImpl.LJJI().LJIIIIZZ(this.a, interfaceC942030aVq);
        }
    }

    public void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        Map<String, Object> map = this.g;
        if (map != null) {
            map.put("log-extra", logExtra);
        }
    }

    public void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        Map<String, Object> map = this.g;
        if (map != null) {
            map.put("object-fit", objectFit);
        }
    }

    public void setRepeat(boolean z) {
        Map<String, Object> map = this.g;
        if (map != null) {
            map.put("repeat", Boolean.valueOf(z));
        }
    }

    public void setMuted(boolean z) {
        Map<String, Object> map = this.g;
        if (map != null) {
            map.put("mute", Boolean.valueOf(z));
        }
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.mute(z);
        }
    }

    public void setPlaybackRate(float f) {
        Map<String, Object> map = this.g;
        if (map != null) {
            map.put("speed", Float.valueOf(f));
        }
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.LJ(f);
        }
    }

    public void setSessionId(int i) {
        this.c = i;
        C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(i);
        if (c0yd0LIZIZ != null) {
            c0yd0LIZIZ.LJ = new WeakReference<>(this);
            c0yd0LIZIZ.LJIIIZ(new WeakReference<>(this));
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideo", "com_ss_android_ugc_aweme_xsearch_longvideo_LynxSearchEntMixVideo_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setLoopRange(ReadableMap readableMap) {
        if (readableMap != null) {
            try {
                long j = readableMap.getLong("loopStart");
                try {
                    long j2 = readableMap.getLong("loopEnd");
                    Map<String, Object> map = this.g;
                    if (map != null) {
                        map.put("loop-start", Long.valueOf(j));
                    }
                    Map<String, Object> map2 = this.g;
                    if (map2 != null) {
                        map2.put("loop-end", Long.valueOf(j2));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideo", "setLoopRange", "java/lang/Exception", ProfileManager.VERSION);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.xs.lon10.LynxSearchEntMixVideo", "setLoopRange", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v6, types: [X.0aYD] */
    public C943490aYC(Context context) throws Throwable {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.c = -1;
        this.f = true;
        this.g = new LinkedHashMap();
        this.f2746m = LazyKt__LazyJVMKt.lazy(new ALambdaS853S0100000_22(this, 796));
        this.o = new ScrollStateObserver() { // from class: X.0aYD
            public final int[] j = new int[2];
            public final Rect k = new Rect();

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.u
            public final void LJ() {
                this.l.LJJLI();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJ() {
                this.l.LJIIIZ();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final String LJIIL() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("LynxSearchEntMixVideohashcode:");
                sb.append(this.l.hashCode());
                return StringBuilderCache.release(sb);
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final Rect getLocation() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.l, this.j);
                Rect rect = this.k;
                int[] iArr = this.j;
                int i = iArr[0];
                rect.set(i, iArr[1], this.l.getWidth() + i, this.j[1] + this.l.getHeight());
                return this.k;
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJJI(int i) {
                this.l.LJJLIIIJLJLI();
            }

            @Override // com.ss.android.ugc.aweme.flowfeed.utils.ScrollStateObserver
            public final void LJIJJLI(int i) {
                this.c = true;
                this.l.LJJLIIIJLJLI();
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2f94, this, true);
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.lk0);
        this.h = viewGroup;
        if (viewGroup != null) {
            Lazy lazy = SearchTools.LIZ;
            viewGroup.setBackground(SearchTools.LJFF(R.color.__res_0x7f0603d9));
        }
        this.i = (LinearGradientDraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.cover);
        this.j = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._4e__res_0x7f0ac57e);
        this.k = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.uh5);
        this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id._2ri_res_0x7f0abace);
    }

    public final void LIZIZ(Object playerData) {
        String string;
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
        LinearLayout linearLayout = this.k;
        if (linearLayout != null) {
            linearLayout.setVisibility(8);
        }
        this.d = playerData;
        if (playerData instanceof Aweme) {
            Aweme aweme = (Aweme) playerData;
            Intrinsics.checkNotNullParameter(aweme, "aweme");
            DuxTextView duxTextView = this.l;
            if (duxTextView != null) {
                ContentChargeStruct contentChargeStruct = aweme.chargeInfo;
                if (contentChargeStruct == null || (string = contentChargeStruct.maskText) == null || string.length() <= 0) {
                    if (C1693090u3E.LJIILL(aweme)) {
                        string = "解锁后可看";
                    } else if (C1693080u3D.LJIJ(aweme)) {
                        string = getContext().getString(R.string.__res_0x7f111b86);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    } else {
                        string = getContext().getString(R.string.__res_0x7f111b85);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    }
                }
                duxTextView.setText(string);
            }
            Video video = aweme.getVideo();
            if (video != null) {
                Lazy lazy = SearchTool.LIZ;
                UrlModel resetCover = video.getResetCover();
                if (resetCover != null || (resetCover = video.getOriginCover()) != null) {
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(resetCover);
                    lightenImageRequestBuilderLoad.callerId("LynxSearchEntMixVideo");
                    lightenImageRequestBuilderLoad.into(this.i);
                }
            }
        }
        this.a = LVTServiceImpl.LJJI().LJIIJJI(playerData, getCore());
        if (this.b != null) {
            LVTServiceImpl.LJJI().LJIIIIZZ(this.a, this.b);
        }
        if (this.e) {
            LJJLIIIJLJLI();
        }
    }

    @Override // android.view.View
    public final void onVisibilityChanged(View changedView, int i) {
        Intrinsics.checkNotNullParameter(changedView, "changedView");
        super.onVisibilityChanged(changedView, i);
        if (i != 0) {
            LJIIIZ();
        }
    }

    @Override // X.C0YAW
    public final void LJIILIIL(int i, Map map, boolean z) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("position", Integer.valueOf(i));
        linkedHashMap.put("play", Boolean.valueOf(z));
        InterfaceC943460aY9 interfaceC943460aY9 = this.a;
        if (interfaceC943460aY9 != null) {
            interfaceC943460aY9.LIZIZ(linkedHashMap);
        }
    }
}
