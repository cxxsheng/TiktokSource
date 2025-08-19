package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.ies.ugc.aweme.hunter.component.HunterDataManager;
import com.bytedance.ies.ugc.aweme.hunter.component.LynxVideoState;
import com.bytedance.ies.ugc.aweme.hunter.component.video.quick.HunterOnFeedRootModule;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.tasm.behavior.StylesDiffMap;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.service.VideoSpeedService;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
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
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS391S0000000_33;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0tmu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1682970tmu extends FrameLayout implements InterfaceC1689750txq {
    public String A;
    public final String B;
    public final String C;
    public final String D;
    public final String E;
    public final QUIManager a;
    public C09DR b;
    public final RemoteImageView c;
    public Aweme d;
    public String e;
    public String f;
    public String g;
    public int h;
    public boolean i;
    public int j;
    public float k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3638m;
    public boolean n;
    public String o;
    public String p;
    public boolean q;
    public boolean r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public Function2<? super String, ? super Map<String, ? extends Object>, Unit> f3639t;
    public String u;
    public final Set<String> v;
    public HashMap<String, Object> w;
    public ISimPlayer x;
    public final C09DV y;
    public boolean z;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJJZZIII(boolean z) {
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

    public void setAwemeIndex(int i) {
    }

    public void setCacheKey(String cacheKey) {
        Intrinsics.checkNotNullParameter(cacheKey, "cacheKey");
    }

    public final void setRate(double d) {
    }

    public final Aweme getMAweme() {
        return this.d;
    }

    public final int getMAwemeIndex() {
        return this.h;
    }

    public final Function2<String, Map<String, ? extends Object>, Unit> getMEventChangeListener() {
        return this.f3639t;
    }

    public final String getSessionId() {
        return this.e;
    }

    private final InterfaceC1685070tqI getOAnalyticsProvider() {
        return new InterfaceC1685070tqI() { // from class: X.07hg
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
                C1682970tmu c1682970tmu = this.LIZ;
                HashMap<String, Object> map = c1682970tmu.w;
                Aweme mAweme = c1682970tmu.getMAweme();
                Object objValueOf = "";
                if (mAweme == null || (aid = mAweme.getAid()) == null) {
                    aid = "";
                }
                map.put("group_id", aid);
                Aweme mAweme2 = c1682970tmu.getMAweme();
                if (mAweme2 == null || (author = mAweme2.getAuthor()) == null || (uid = author.getUid()) == null) {
                    uid = "";
                }
                map.put("author_id", uid);
                Aweme mAweme3 = c1682970tmu.getMAweme();
                if (mAweme3 != null) {
                    objValueOf = Integer.valueOf(mAweme3.getAwemeType());
                }
                map.put("aweme_type", objValueOf);
                C882420Ycn c882420Ycn = C1972707hK.LIZ;
                Aweme mAweme4 = c1682970tmu.getMAweme();
                if (mAweme4 != null) {
                    requestId = mAweme4.getRequestId();
                } else {
                    requestId = null;
                }
                map.put("log_pb", c882420Ycn.LIZIZ(requestId));
                return map;
            }
        };
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
        LIZJ("error", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onPause() {
        LIZJ("pause", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
        LIZJ("ended", new HashMap());
    }

    @Override // X.InterfaceC1689750txq
    public final void onRenderFirstFrame() {
        if (this.c.getVisibility() != 8) {
            this.c.setVisibility(8);
        }
        LIZJ("firstframe", new HashMap());
    }

    public final LynxVideoState LIZIZ() {
        DPlayerState playerState;
        C09DR c09dr = this.b;
        if (c09dr != null && (playerState = c09dr.getPlayerState()) != null) {
            if (playerState != DPlayerState.STATE_PAUSED && playerState != DPlayerState.STATE_RELEASED && playerState != DPlayerState.STATE_COMPLETED) {
                if (playerState == DPlayerState.STATE_PLAYING) {
                    return LynxVideoState.PLAYING;
                }
                return LynxVideoState.READY;
            }
            return LynxVideoState.STOP;
        }
        return LynxVideoState.READY;
    }

    public final String getPlayerStateForLynx() {
        DPlayerState playerState;
        C09DR c09dr = this.b;
        if (c09dr != null && (playerState = c09dr.getPlayerState()) != null) {
            switch (C1683030tn0.LIZ[playerState.ordinal()]) {
                case 1:
                case 5:
                case 7:
                    return this.C;
                case 2:
                    return this.D;
                case 3:
                case 4:
                case 6:
                case 8:
                case 9:
                    return this.E;
            }
        }
        return this.B;
    }

    public final JavaOnlyArray getSpeedOptions() {
        List<Float> listLIZ = VideoSpeedService.LJIIL().LIZ();
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        Iterator<T> it = listLIZ.iterator();
        while (it.hasNext()) {
            javaOnlyArray.pushDouble(((Number) it.next()).floatValue());
        }
        return javaOnlyArray;
    }

    public final JavaOnlyMap getPlayerInfo() {
        C1689490txQ playInfo;
        long duration;
        C09DR c09dr = this.b;
        C1689470txO videoInfo = null;
        if (c09dr != null) {
            playInfo = c09dr.getPlayInfo();
        } else {
            playInfo = null;
        }
        C09DR c09dr2 = this.b;
        if (c09dr2 != null) {
            videoInfo = c09dr2.getVideoInfo();
        }
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        javaOnlyMap.putString("ui_method", "get_player_info");
        javaOnlyMap.putString("message", "success");
        javaOnlyMap.putString("status", getPlayerStateForLynx());
        javaOnlyMap.putBoolean("mute", this.l);
        javaOnlyMap.putBoolean("loop", this.i);
        javaOnlyMap.putDouble("speed", this.k);
        javaOnlyMap.putArray("speed_options", getSpeedOptions());
        long currentPosition = -1;
        if (videoInfo != null) {
            duration = videoInfo.getDuration();
        } else {
            duration = -1;
        }
        javaOnlyMap.putLong("total_time", duration);
        if (playInfo != null) {
            currentPosition = playInfo.getCurrentPosition();
        }
        javaOnlyMap.putLong("current_position", currentPosition);
        return javaOnlyMap;
    }

    public final void LJJLIIIJLJLI() {
        DPlayerState playerState;
        DPlayerState playerState2;
        String strName;
        DPlayerState playerState3;
        C09DR c09dr;
        DPlayerState playerState4;
        Aweme aweme = this.d;
        if (aweme != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("aweme");
            sb.append(this.h);
            sb.append(" play, state is ");
            C09DR c09dr2 = this.b;
            String strName2 = null;
            if (c09dr2 != null) {
                playerState = c09dr2.getPlayerState();
            } else {
                playerState = null;
            }
            sb.append(playerState);
            StringBuilderCache.release(sb);
            C09DR c09dr3 = this.b;
            if (c09dr3 == null || (playerState2 = c09dr3.getPlayerState()) == null) {
                return;
            }
            switch (C1683030tn0.LIZ[playerState2.ordinal()]) {
                case 1:
                case 2:
                    if (Intrinsics.areEqual(aweme.getAid(), this.A)) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("play media call resume, before which state is ");
                        C09DR c09dr4 = this.b;
                        if (c09dr4 != null && (playerState4 = c09dr4.getPlayerState()) != null) {
                            strName = playerState4.name();
                        } else {
                            strName = null;
                        }
                        sb2.append(strName);
                        StringBuilderCache.release(sb2);
                        C09DR c09dr5 = this.b;
                        if (c09dr5 != null) {
                            c09dr5.resume();
                        }
                        if (this.l && (c09dr = this.b) != null) {
                            c09dr.mute();
                        }
                        C09DR c09dr6 = this.b;
                        if (c09dr6 != null) {
                            c09dr6.setSpeed(this.k);
                        }
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("play media call resume, after which state is ");
                        C09DR c09dr7 = this.b;
                        if (c09dr7 != null && (playerState3 = c09dr7.getPlayerState()) != null) {
                            strName2 = playerState3.name();
                        }
                        sb3.append(strName2);
                        StringBuilderCache.release(sb3);
                        break;
                    } else {
                        C09DR c09dr8 = this.b;
                        if (c09dr8 != null) {
                            c09dr8.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(this, 60)));
                            break;
                        }
                    }
                    break;
                case 3:
                case 4:
                case 5:
                case 6:
                    C09DR c09dr9 = this.b;
                    if (c09dr9 != null) {
                        c09dr9.LJJLJ(InterfaceC1685040tqF.LIZIZ.LIZIZ(aweme, new ALambdaS917S0100000_33(this, 60)));
                        break;
                    }
                    break;
            }
        }
    }

    public final void setInitTime(int i) {
        this.j = i;
    }

    public final void setLoop(boolean z) {
        this.i = z;
    }

    public final void setMAweme(Aweme aweme) {
        this.d = aweme;
    }

    public final void setMAwemeIndex(int i) {
        this.h = i;
    }

    public final void setMEventChangeListener(Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2) {
        this.f3639t = function2;
    }

    public final void setLogExtra(HashMap<String, Object> logExtra) {
        Intrinsics.checkNotNullParameter(logExtra, "logExtra");
        this.w = logExtra;
    }

    public final void setSessionId(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        this.e = sessionId;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(boolean z) {
        if (z) {
            LIZJ("bufferingchange", new HashMap());
        }
    }

    public final void setSpeed(float f) {
        this.k = f;
        C09DR c09dr = this.b;
        if (c09dr != null) {
            c09dr.setSpeed(f);
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LJLLJ(float f) {
        LIZJ("speedchange", MapsKt__MapsKt.hashMapOf(TuplesKt.to("speed", Float.valueOf(f))));
    }

    public final void setMuted(boolean z) {
        this.l = z;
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

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        if (C1683030tn0.LIZ[newState.ordinal()] == 1) {
            if (this.c.getVisibility() != 8) {
                this.c.setVisibility(8);
            }
            LIZJ("play", new HashMap());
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.hu.com3.vi.HunterVideoView", "com_bytedance_ies_ugc_aweme_hunter_component_video_HunterVideoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setAutoResizeViewEnable(boolean z) {
        if (this.n) {
            if (!z) {
                this.n = z;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(this.a.rootView().getViewTreeObserver(), this.y);
                return;
            }
            return;
        }
        if (z) {
            this.n = z;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(this.a.rootView().getViewTreeObserver(), this.y);
        }
    }

    public final void setObjectFit(String objectFit) {
        QArchLiveData<RenderType> qArchLiveData;
        RenderType renderType;
        Intrinsics.checkNotNullParameter(objectFit, "objectFit");
        if (!Intrinsics.areEqual(this.g, objectFit)) {
            this.g = objectFit;
            C09DT c09dt = (C09DT) C09CR.LIZ(this.a, C09DT.class);
            if (c09dt != null && (qArchLiveData = c09dt.c) != null) {
                if (Intrinsics.areEqual(this.g, "fill")) {
                    renderType = RenderType.FIT_CROP;
                } else {
                    renderType = RenderType.FIT_INSIDE;
                }
                qArchLiveData.setValue(renderType);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.09DV] */
    public C1682970tmu(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new QUIManager();
        RemoteImageView remoteImageView = new RemoteImageView(context);
        this.c = remoteImageView;
        this.e = "";
        this.f = "";
        this.g = "contain";
        this.h = -1;
        this.k = 1.0f;
        this.o = "";
        this.p = "";
        this.q = true;
        this.r = true;
        this.s = -1;
        this.v = SetsKt__SetsJVMKt.setOf("timeupdate");
        this.w = new HashMap<>();
        this.y = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.09DV
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                QArchLiveData<Pair<Float, Float>> qArchLiveData;
                C09DT c09dt = (C09DT) C09CR.LIZ(this.a.a, C09DT.class);
                if (c09dt != null && (qArchLiveData = c09dt.b) != null) {
                    qArchLiveData.setValue(TuplesKt.to(Float.valueOf(this.a.a.rootView().getMeasuredWidth()), Float.valueOf(this.a.a.rootView().getMeasuredHeight())));
                }
            }
        };
        addView(remoteImageView, -1, -1);
        this.B = "unknown";
        this.C = "playing";
        this.D = "pause";
        this.E = "stop";
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setPoster(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "poster"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r4 = r5.g
            r1 = 0
            int r0 = r6.length()
            if (r0 != 0) goto L1e
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            int r0 = r0.getVisibility()
            r1 = 8
            if (r0 == r1) goto L1d
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            r0.setVisibility(r1)
        L1d:
            return
        L1e:
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r3 = r5.c
            int r2 = r4.hashCode()
            r0 = 3143043(0x2ff583, float:4.404341E-39)
            if (r2 == r0) goto L63
            r0 = 94852023(0x5a753b7, float:1.5735357E-35)
            if (r2 == r0) goto L58
            r0 = 951526612(0x38b724d4, float:8.73298E-5)
            if (r2 != r0) goto L6e
            java.lang.String r0 = "contain"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6e
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_CENTER
        L3d:
            r3.setScaleType(r0)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            r0.setImageURI(r6)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r0, r6)
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            int r0 = r0.getVisibility()
            if (r0 == 0) goto L1d
            com.ss.android.ugc.aweme.base.ui.RemoteImageView r0 = r5.c
            r0.setVisibility(r1)
            return
        L58:
            java.lang.String r0 = "cover"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6e
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.CENTER_CROP
            goto L3d
        L63:
            java.lang.String r0 = "fill"
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L6e
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_CENTER
            goto L3d
        L6e:
            android.widget.ImageView$ScaleType r0 = android.widget.ImageView.ScaleType.FIT_XY
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1682970tmu.setPoster(java.lang.String):void");
    }

    public final void LIZ(StylesDiffMap stylesDiffMap) {
        boolean z;
        int i;
        RenderType renderType;
        C09DR player;
        HunterDynamicData hunterDynamicData;
        Map<String, Object> map;
        String string;
        if (stylesDiffMap != null && (string = stylesDiffMap.getString("cachekey")) != null) {
            this.f = string;
        }
        if (stylesDiffMap != null) {
            int i2 = stylesDiffMap.getInt("awemeindex", this.h);
            if (this.h != i2) {
                z = true;
            } else {
                z = false;
            }
            this.h = i2;
        } else {
            z = false;
        }
        C09DR c09dr = null;
        if (stylesDiffMap != null) {
            int i3 = stylesDiffMap.getInt("hunterdatasessionid", this.s);
            if (i3 >= 0) {
                this.s = i3;
                C1AVL c1avlLIZ = C1683010tmy.LIZ.LIZ(i3);
                if (c1avlLIZ != null && (hunterDynamicData = c1avlLIZ.LIZ) != null && (map = hunterDynamicData.LJ) != null) {
                    FormatExtensionKtKt.getString(map, "panel_id");
                    String string2 = FormatExtensionKtKt.getString(map, "hash_of_video_view");
                    if (string2 != null) {
                        this.o = string2;
                    }
                    String string3 = FormatExtensionKtKt.getString(map, "aweme_id");
                    if (string3 != null) {
                        this.p = string3;
                    }
                    String string4 = FormatExtensionKtKt.getString(map, "cache_key");
                    if (string4 != null) {
                        if (!Intrinsics.areEqual(this.f, string4)) {
                            z = true;
                        }
                        this.f = string4;
                    }
                }
            }
            this.q = stylesDiffMap.getBoolean("multiplayer", this.q);
            this.r = stylesDiffMap.getBoolean("playerreport", this.r);
        }
        if (!TextUtils.isEmpty(this.o)) {
            if (!this.z) {
                QUIManager qUIManager = this.a;
                HunterOnFeedRootModule hunterOnFeedRootModule = new HunterOnFeedRootModule(null);
                Context context = getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                qUIManager.init(hunterOnFeedRootModule, context);
                addView(this.a.rootView(), -1, -1);
                LIZJ("ready", new HashMap());
            }
            this.z = true;
            HunterDataManager hunterDataManager = HunterDataManager.INSTANCE;
            String str = this.f;
            int i4 = this.h;
            hunterDataManager.getClass();
            Aweme awemeLIZJ = HunterDataManager.LIZJ(i4, str);
            QUIManager qUIManager2 = this.a;
            C1328230kYk c1328230kYk = new C1328230kYk();
            c1328230kYk.b = awemeLIZJ;
            c1328230kYk.a = this.p;
            c1328230kYk.c = this.o;
            qUIManager2.bind(HunterOnFeedRootModule.class, c1328230kYk);
            return;
        }
        if (this.f.length() != 0 && (i = this.h) >= 0 && z) {
            if (this.f3638m) {
                ISimPlayer iSimPlayer = this.x;
                if (iSimPlayer != null) {
                    HunterDataManager hunterDataManager2 = HunterDataManager.INSTANCE;
                    String str2 = this.f;
                    hunterDataManager2.getClass();
                    HunterDataManager.LJ(str2, i, iSimPlayer);
                }
            } else {
                this.f3638m = true;
                if (Intrinsics.areEqual(this.g, "fill")) {
                    renderType = RenderType.FIT_CROP;
                } else {
                    renderType = RenderType.FIT_INSIDE;
                }
                DClientConfig.BuilderDSL builderDSL = new DClientConfig.BuilderDSL(DPlayerScene.HUNTER_VIDEO);
                builderDSL.LJFF(new ALambdaS506S0200000_33(this, renderType, 2));
                builderDSL.LJ(AFLambdaS391S0000000_33.get$arr$(29));
                DClientConfig dClientConfigLIZJ = builderDSL.LIZJ();
                DVideoContainerModule dVideoContainerModule = new DVideoContainerModule(dClientConfigLIZJ, dClientConfigLIZJ.LJ, dClientConfigLIZJ.LJFF);
                QUIManager qUIManager3 = this.a;
                Context context2 = getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                qUIManager3.init(dVideoContainerModule, context2);
                View viewRootView = this.a.rootView();
                viewRootView.setTag("hunter_video_texture_view");
                addView(viewRootView, -1, -1);
                InterfaceC1684230tow interfaceC1684230towLIZIZ = C872460Y4j.LIZIZ(this.a);
                if (interfaceC1684230towLIZIZ != null && (player = interfaceC1684230towLIZIZ.getPlayer()) != null) {
                    player.LJLZ(this);
                    if (this.r) {
                        player.LJJLIIIJLLLLLLLZ(getOAnalyticsProvider());
                    }
                    c09dr = player;
                }
                this.b = c09dr;
            }
            HunterDataManager hunterDataManager3 = HunterDataManager.INSTANCE;
            String str3 = this.f;
            int i5 = this.h;
            hunterDataManager3.getClass();
            Aweme awemeLIZJ2 = HunterDataManager.LIZJ(i5, str3);
            this.d = awemeLIZJ2;
            if (awemeLIZJ2 != null) {
                if (awemeLIZJ2.getVideo() != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("aweme");
                    sb.append(this.h);
                    sb.append("'s video WH is ");
                    sb.append(r3.getWidth() / r3.getHeight());
                    StringBuilderCache.release(sb);
                }
                this.a.bind(DVideoContainerModule.class, new C945430abK(awemeLIZJ2));
                LIZJ("ready", new HashMap());
            }
        }
    }

    public final void LIZJ(String str, Map<String, ? extends Object> map) {
        if ((!TextUtils.equals(this.u, str)) || this.v.contains(str)) {
            this.u = str;
            Function2<? super String, ? super Map<String, ? extends Object>, Unit> function2 = this.f3639t;
            if (function2 != null) {
                function2.invoke(str, map);
            }
        }
    }

    @Override // X.InterfaceC1689750txq
    public final void LLILZ(long j, long j2) {
        LIZJ("timeupdate", MapsKt__MapsKt.hashMapOf(TuplesKt.to("current", Integer.valueOf((int) j)), TuplesKt.to("total", Integer.valueOf((int) j2))));
    }

    public final void LJFF(long j, boolean z) {
        C1689470txO videoInfo;
        C09DR c09dr;
        DPlayerState playerState;
        C09DR c09dr2 = this.b;
        if (c09dr2 != null && (videoInfo = c09dr2.getVideoInfo()) != null) {
            float duration = (j / videoInfo.getDuration()) * 100;
            C09DR c09dr3 = this.b;
            if (c09dr3 != null) {
                c09dr3.seek(duration);
            }
            if (z && (c09dr = this.b) != null && (playerState = c09dr.getPlayerState()) != null) {
                int i = C1683030tn0.LIZ[playerState.ordinal()];
                if (i != 2) {
                    if (i == 3) {
                        LJJLIIIJLJLI();
                    }
                } else {
                    C09DR c09dr4 = this.b;
                    if (c09dr4 == null) {
                        return;
                    }
                    c09dr4.resume();
                }
            }
        }
    }
}
