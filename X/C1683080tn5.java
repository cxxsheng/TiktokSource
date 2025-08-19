package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.o.oplayer.DPlayerScene;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.config.DClientConfig;
import com.ss.android.ugc.aweme.o.oplayer.config.RenderType;
import com.ss.android.ugc.aweme.o.oplayer.modules.container.DVideoContainerModule;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0tn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1683080tn5 extends FrameLayout implements InterfaceC1689750txq {
    public final QUIManager a;
    public C09DR b;
    public ISimPlayer c;
    public RemoteImageView d;
    public String e;
    public String f;
    public int g;
    public Aweme h;
    public String i;
    public String j;
    public HashMap<String, Object> k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3640m;
    public boolean n;
    public float o;
    public boolean p;
    public InterfaceC1685040tqF q;
    public final List<InterfaceC1683110tn8> r;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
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

    public final void setUsePreCachePlayer(boolean z) {
    }

    public final ISimPlayer getSimPlayer() {
        return this.c;
    }

    public final String getContainerCacheKey() {
        return C1219520hjP.LIZ(this.e, this.f);
    }

    public final DPlayerState getPlayerState() {
        DPlayerState playerState;
        C09DR c09dr = this.b;
        if (c09dr == null || (playerState = c09dr.getPlayerState()) == null) {
            return DPlayerState.STATE_IDLE;
        }
        return playerState;
    }

    public final void LIZ() {
        RemoteImageView remoteImageView;
        RemoteImageView remoteImageView2 = this.d;
        if ((remoteImageView2 != null && remoteImageView2.getVisibility() == 8) || (remoteImageView = this.d) == null) {
            return;
        }
        remoteImageView.setVisibility(8);
    }

    public final void LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player pause ");
        sb.append(this);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        C09DR c09dr = this.b;
        if (c09dr != null) {
            c09dr.pause();
        }
    }

    public final View getRenderView() {
        InterfaceC1684120tol interfaceC1684120tolLIZJ;
        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.a);
        if (interfaceC1684230towLIZIZ != null && (interfaceC1684120tolLIZJ = interfaceC1684230towLIZIZ.LIZJ()) != null) {
            return interfaceC1684120tolLIZJ.getRenderView();
        }
        return null;
    }

    private final InterfaceC1685040tqF getPlayData() {
        Aweme aweme = this.h;
        if (aweme == null) {
            return null;
        }
        if (this.q == null) {
            this.q = InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, null);
        }
        InterfaceC1685040tqF interfaceC1685040tqF = this.q;
        if (interfaceC1685040tqF != null) {
            interfaceC1685040tqF.setMute(this.n);
        }
        InterfaceC1685040tqF interfaceC1685040tqF2 = this.q;
        if (interfaceC1685040tqF2 != null) {
            interfaceC1685040tqF2.setLoop(this.f3640m);
        }
        InterfaceC1685040tqF interfaceC1685040tqF3 = this.q;
        if (interfaceC1685040tqF3 != null) {
            interfaceC1685040tqF3.setSpeed(this.o);
        }
        InterfaceC1685040tqF interfaceC1685040tqF4 = this.q;
        if (interfaceC1685040tqF4 != null) {
            interfaceC1685040tqF4.LJJJJL(this.l);
        }
        return this.q;
    }

    public final void LJFF() {
        C09DR c09dr;
        C09DR c09dr2 = this.b;
        if (c09dr2 == null || c09dr2.getPlayerState() == DPlayerState.STATE_IDLE) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video_player preRender ");
            sb.append(this);
            ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
            LIZIZ();
            InterfaceC1685040tqF playData = getPlayData();
            if (playData != null && (c09dr = this.b) != null) {
                c09dr.LJJJJZI(playData);
            }
        }
    }

    public final void LJI() {
        if (this.n) {
            C09DR c09dr = this.b;
            if (c09dr != null) {
                c09dr.mute();
            }
        } else {
            C09DR c09dr2 = this.b;
            if (c09dr2 != null) {
                c09dr2.unMute();
            }
        }
        C09DR c09dr3 = this.b;
        if (c09dr3 != null) {
            c09dr3.setLoop(this.f3640m);
        }
        C09DR c09dr4 = this.b;
        if (c09dr4 != null) {
            c09dr4.setSpeed(this.o);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player onBindError ");
        sb.append(this);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        Iterator<InterfaceC1683110tn8> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public final ImageView.ScaleType getPosterScaleType() {
        String str = this.j;
        int iHashCode = str.hashCode();
        if (iHashCode != 3143043) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && str.equals("contain")) {
                    return ImageView.ScaleType.CENTER_INSIDE;
                }
            } else if (str.equals("cover")) {
                return ImageView.ScaleType.CENTER_CROP;
            }
        } else if (str.equals("fill")) {
            return ImageView.ScaleType.FIT_XY;
        }
        return ImageView.ScaleType.CENTER_INSIDE;
    }

    public final RenderType getRenderType() {
        String str = this.j;
        int iHashCode = str.hashCode();
        if (iHashCode != 3143043) {
            if (iHashCode != 94852023) {
                if (iHashCode == 951526612 && str.equals("contain")) {
                    return RenderType.FIT_INSIDE;
                }
            } else if (str.equals("cover")) {
                return RenderType.FIT_CROP;
            }
        } else if (str.equals("fill")) {
            return RenderType.FIT_XY;
        }
        return RenderType.FIT_INSIDE;
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player onBindPause ");
        sb.append(this);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        Iterator<InterfaceC1683110tn8> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player onRenderFirstFrame ");
        sb.append(this);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        Iterator<InterfaceC1683110tn8> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().onRenderFirstFrame();
        }
    }

    @Override // android.view.View
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getContainerCacheKey());
        sb.append('_');
        sb.append(this.g);
        sb.append(' ');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    public final String getPlayerInfo() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("cacheKey", this.e);
        jSONObject.put("index", this.g);
        jSONObject.put("objectFit", this.j);
        jSONObject.put("initTime", this.l);
        jSONObject.put("isLoop", this.f3640m);
        jSONObject.put("isMuted", this.n);
        jSONObject.put("speed", Float.valueOf(this.o));
        jSONObject.put("aweme", GsonUtil.toJson(this.h));
        jSONObject.put("poster", this.i);
        jSONObject.put("state", getPlayerState());
        return FormatExtensionKtKt.toJSONString(jSONObject);
    }

    public final void LJ() {
        DPlayerState playerState;
        C09DR c09dr;
        C09DR c09dr2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("video_player play ");
        sb.append(this);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
        LIZIZ();
        if (this.h == null) {
            Iterator<InterfaceC1683110tn8> it = this.r.iterator();
            while (it.hasNext()) {
                it.next().LIZ();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("video_player aweme is invalid ");
            sb2.append(this);
            ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb2));
        }
        C09DR c09dr3 = this.b;
        DPlayerState playerState2 = null;
        if (c09dr3 == null || (playerState = c09dr3.getPlayerState()) == null) {
            return;
        }
        switch (C1683060tn3.LIZ[playerState.ordinal()]) {
            case 1:
            case 2:
                C09DR c09dr4 = this.b;
                if (c09dr4 != null) {
                    playerState2 = c09dr4.getPlayerState();
                }
                if (playerState2 == DPlayerState.STATE_PLAYING && (c09dr = this.b) != null) {
                    c09dr.pause();
                }
                C09DR c09dr5 = this.b;
                if (c09dr5 != null) {
                    c09dr5.resume();
                }
                LJI();
                break;
            case 3:
            case 4:
            case 5:
            case 6:
                InterfaceC1685040tqF playData = getPlayData();
                if (playData != null && (c09dr2 = this.b) != null) {
                    c09dr2.LJJLJ(playData);
                    break;
                }
                break;
        }
    }

    public final void LIZIZ() {
        boolean z;
        Aweme aweme;
        C09DR player;
        if (this.e.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (!z && this.f.length() != 0 && this.g >= 0) {
            if (!this.p) {
                String cacheKey = getContainerCacheKey();
                int i = this.g;
                Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("data_manager put player view for key=");
                sb.append(cacheKey);
                sb.append(" index=");
                sb.append(i);
                ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
                C1219530hjQ c1219530hjQ = C1219520hjP.LIZ;
                Map<String, C1683080tn5> map = c1219530hjQ.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(cacheKey);
                sb2.append('_');
                sb2.append(i);
                ((HashMap) map).put(StringBuilderCache.release(sb2), this);
                String cacheKey2 = getContainerCacheKey();
                int i2 = this.g;
                Intrinsics.checkNotNullParameter(cacheKey2, "cacheKey");
                List list = (List) ((HashMap) c1219530hjQ.LIZ).get(cacheKey2);
                C09DR c09dr = null;
                if (list != null) {
                    aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(list, i2);
                } else {
                    aweme = null;
                }
                this.h = aweme;
                if (aweme != null) {
                    ALog.d("MixRenderVideoPlugin", "video_player initAwemeAndBind");
                    if (this.b != null) {
                        ALog.d("MixRenderVideoPlugin", "video_player player has init.");
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("video_player initPlayerAbility ");
                        sb3.append(this);
                        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb3));
                        DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.MIX_RENDER_PLAYER);
                        builderDSL.LJFF(new ALambdaS917S0100000_33(this, 22));
                        builderDSL.LJIIIIZZ(AFLambdaS391S0000000_33.get$arr$(24));
                        builderDSL.LJ(AFLambdaS391S0000000_33.get$arr$(25));
                        builderDSL.LIZIZ(new ALambdaS917S0100000_33(this, 23));
                        DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
                        DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
                        QUIManager qUIManager = this.a;
                        Context context = getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        qUIManager.init(dVideoContainerModule, context);
                        View viewRootView = this.a.rootView();
                        viewRootView.setTag("mix_render_texture_view");
                        addView(viewRootView, -1, -1);
                        InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.a);
                        if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                            LJI();
                            player.LJLZ(this);
                            player.LJJLIIIJLLLLLLLZ(new InterfaceC1685070tqI() { // from class: X.07he
                                @Override // X.InterfaceC1685070tqI
                                public final boolean LIZ() {
                                    return true;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final boolean LIZIZ() {
                                    return true;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final boolean LIZJ() {
                                    return true;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final void LIZLLL() {
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final boolean LJ() {
                                    return false;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final Map<String, Object> onReportVideoPlayEvent() {
                                    return null;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final Map<String, Object> onReportVideoPlayFinishEvent() {
                                    return null;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final Map<String, Object> onReportVideoPlayTimeEvent() {
                                    return null;
                                }

                                @Override // X.InterfaceC1685070tqI
                                public final Map<String, Object> commonParams() {
                                    String aid;
                                    String uid;
                                    String requestId;
                                    User author;
                                    C1683080tn5 c1683080tn5 = this.LIZ;
                                    HashMap<String, Object> map2 = c1683080tn5.k;
                                    Aweme aweme2 = c1683080tn5.h;
                                    Object objValueOf = "";
                                    if (aweme2 == null || (aid = aweme2.getAid()) == null) {
                                        aid = "";
                                    }
                                    map2.put("group_id", aid);
                                    Aweme aweme3 = c1683080tn5.h;
                                    if (aweme3 == null || (author = aweme3.getAuthor()) == null || (uid = author.getUid()) == null) {
                                        uid = "";
                                    }
                                    map2.put("author_id", uid);
                                    Aweme aweme4 = c1683080tn5.h;
                                    if (aweme4 != null) {
                                        objValueOf = Integer.valueOf(aweme4.getAwemeType());
                                    }
                                    map2.put("aweme_type", objValueOf);
                                    C882420Ycn c882420Ycn = C1972707hK.LIZ;
                                    Aweme aweme5 = c1683080tn5.h;
                                    if (aweme5 != null) {
                                        requestId = aweme5.getRequestId();
                                    } else {
                                        requestId = null;
                                    }
                                    map2.put("log_pb", c882420Ycn.LIZIZ(requestId));
                                    return map2;
                                }
                            });
                            c09dr = player;
                        }
                        this.b = c09dr;
                    }
                    this.a.bind(DVideoContainerModule.class, new C945460abN(aweme));
                    this.p = true;
                    return;
                }
                return;
            }
            return;
        }
        ALog.d("MixRenderVideoPlugin", "video_player initAwemeAndBind property is invalid");
    }

    public final void setAwemeIndex(int i) {
        this.g = i;
    }

    public final void setInitTime(int i) {
        this.l = i;
    }

    public final void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
        this.e = cacheKey;
    }

    public final void setContainerId(String containerId) {
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        this.f = containerId;
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.k = logExtra;
    }

    public final void setObjectFit(String objectFit) {
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        this.j = objectFit;
    }

    public final void setLoop(boolean z) {
        this.f3640m = z;
        C09DR c09dr = this.b;
        if (c09dr != null) {
            c09dr.setLoop(z);
        }
    }

    public final void setSpeed(float f) {
        this.o = f;
        C09DR c09dr = this.b;
        if (c09dr != null) {
            c09dr.setSpeed(f);
        }
    }

    public final void setMute(boolean z) {
        this.n = z;
        if (z) {
            C09DR c09dr = this.b;
            if (c09dr != null) {
                c09dr.mute();
                return;
            }
            return;
        }
        C09DR c09dr2 = this.b;
        if (c09dr2 == null) {
            return;
        }
        c09dr2.unMute();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1683080tn5(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new QUIManager();
        this.e = "";
        this.f = "";
        this.g = -1;
        this.j = "contain";
        this.k = new HashMap<>();
        this.o = 1.0f;
        this.r = new ArrayList();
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
                CatcherTrace.reportThrowable(e, "c.b.a.lot3.mix27.MixRenderVideoPlayerView", "com_bytedance_android_lotus_mixrender_MixRenderVideoPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setPoster(String str) {
        RemoteImageView remoteImageView;
        if (this.d == null) {
            RemoteImageView remoteImageView2 = new RemoteImageView(getContext());
            this.d = remoteImageView2;
            addView(remoteImageView2, -1, -1);
        }
        this.i = str;
        if (str != null && str.length() != 0) {
            RemoteImageView remoteImageView3 = this.d;
            if (remoteImageView3 != null) {
                remoteImageView3.setScaleType(getPosterScaleType());
            }
            RemoteImageView remoteImageView4 = this.d;
            if (remoteImageView4 != null) {
                remoteImageView4.setImageURI(str);
            }
            FrescoHelper.bindImage(this.d, str);
            RemoteImageView remoteImageView5 = this.d;
            if ((remoteImageView5 != null && remoteImageView5.getVisibility() == 0) || (remoteImageView = this.d) == null) {
                return;
            }
            remoteImageView.setVisibility(0);
            return;
        }
        LIZ();
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        int i = C1683060tn3.LIZ[newState.ordinal()];
        if (i != 2) {
            if (i != 3) {
                if (i == 7) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("video_player onBindLoading ");
                    sb.append(this);
                    ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb));
                    LIZ();
                    Iterator it = ((ArrayList) this.r).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1683110tn8) it.next()).onLoading();
                    }
                    return;
                }
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("video_player onBindEnded ");
            sb2.append(this);
            ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb2));
            LIZ();
            Iterator it2 = ((ArrayList) this.r).iterator();
            while (it2.hasNext()) {
                ((InterfaceC1683110tn8) it2.next()).LIZIZ();
            }
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("video_player onBindPlay ");
        sb3.append(this);
        ALog.d("MixRenderVideoPlugin", StringBuilderCache.release(sb3));
        LIZ();
        Iterator it3 = ((ArrayList) this.r).iterator();
        while (it3.hasNext()) {
            ((InterfaceC1683110tn8) it3.next()).onPlay();
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        Iterator<InterfaceC1683110tn8> it = this.r.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(j, j2);
        }
    }
}
