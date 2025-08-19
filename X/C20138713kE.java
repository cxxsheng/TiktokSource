package X;

import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.awemeservice.AwemeService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOpt;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayConditionOptConfigExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayDiskCacheExp;
import com.ss.android.ugc.aweme.continueplay.ContinuePlayTimeMobExp;
import com.ss.android.ugc.aweme.continueplay.OptAllSceneStrategy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeExperienceFixAB;
import com.ss.android.ugc.aweme.listen.experiment.ListenAwemeUseDiskCacheUnfinishItemExperiment;
import com.ss.android.ugc.aweme.listen.player.AudioPlayMode;
import com.ss.android.ugc.aweme.listen.utils.ListenAwemeKVUtils;
import com.ss.android.ugc.aweme.listen.v2.experiment.LARadioModeExperiment;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.player.PlayingItemInfo;
import com.ss.android.ugc.aweme.listen.v2.presenter.control.list.localadd.LocalAddPlayingListCacheManager;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemeAlarm;
import com.ss.android.ugc.aweme.listen.v2.util.ListenAwemePlayerMonitor;
import com.ss.android.ugc.aweme.listen.v2.util.PlayMethod;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.ObjectExtKt;
import com.ss.android.ugc.aweme.video.preload.PreloadType;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.PlayProgressStruct;
import com.ss.ugc.aweme.WatchLaterInfoStruct;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13kE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20138713kE implements InterfaceC1324110kS6 {
    public String a;
    public final /* synthetic */ ListenAwemeNewPlayer b;

    @Override // X.InterfaceC1689750txq
    public final void LJIILL() {
    }

    @Override // X.InterfaceC1689750txq
    public final void LJIJ() {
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
    public final void LLILZ(long j, long j2) {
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

    @Override // X.InterfaceC1324110kS6
    public final void jo(String str, PlayerFirstFrameEvent playerFirstFrameEvent, boolean z) {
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
    public final /* synthetic */ void onPausePlay(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPausePlay(this, str, playerEvent);
    }

    @Override // X.InterfaceC1689750txq
    public final void onPlayCompleted() {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompleted(String str, int i) {
        OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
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

    public C20138713kE(ListenAwemeNewPlayer listenAwemeNewPlayer) {
        this.b = listenAwemeNewPlayer;
    }

    @Override // X.InterfaceC1689750txq
    public final void Ya(DPlayerState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
        this.b.LJJIII = ListenAwemeNewPlayer.State.FAILED;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        ListenAwemeNewPlayer listenAwemeNewPlayer = this.b;
        ListenAwemeFragmentVM vm = listenAwemeNewPlayer.LJII;
        Intrinsics.checkNotNullParameter(vm, "vm");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play_finish", C20139813kP.LIZJ(C20139813kP.LJIIIZ(vm, null), listenAwemeNewPlayer).builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "videoPlayFinishEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/v2/player/ListenAwemeNewPlayer;)V", ProfileManager.VERSION);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        String aid;
        Aweme aweme = this.b.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str)) {
            this.b.LJJIII = ListenAwemeNewPlayer.State.PLAYING;
        }
        this.b.LJIJI(SystemClock.elapsedRealtime());
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        String aid;
        Aweme aweme = this.b.LJIILL;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str)) {
            this.b.LJJIII = ListenAwemeNewPlayer.State.PLAYING;
        }
        this.b.LJIJI(SystemClock.elapsedRealtime());
        ListenAwemeNewPlayer listenAwemeNewPlayer = this.b;
        listenAwemeNewPlayer.LJJIIJZLJL.LIZJ(listenAwemeNewPlayer.LJIILL, "listen_video");
    }

    @Override // X.InterfaceC1324110kS6, com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str) {
        String aid;
        Aweme aweme;
        C20140813kZ c20140813kZ = this.b.LJIILJJIL;
        if (c20140813kZ == null || (aweme = c20140813kZ.getAweme()) == null || (aid = aweme.getAid()) == null) {
            aid = null;
        }
        if (Intrinsics.areEqual(str, aid)) {
            ListenAwemeNewPlayer listenAwemeNewPlayer = this.b;
            if (listenAwemeNewPlayer.LJIJJLI) {
                listenAwemeNewPlayer.LJIILIIL(100.0f);
                this.b.LJIIIZ("default");
                this.b.LJIJJLI = false;
                if (((Boolean) ListenAwemeExperienceFixAB.LIZ.getValue()).booleanValue()) {
                    ((C1400400mR9) this.b.LJIIIIZZ.getValue()).d = false;
                    return;
                }
                return;
            }
            if (CollectionsKt__CollectionsKt.listOf((Object[]) new AudioPlayMode[]{AudioPlayMode.PLAY_IN_ORDER, AudioPlayMode.PLAY_IN_REVERSE}).contains(this.b.LJIIJ)) {
                this.b.LJIJJLI(PlayMethod.AUTO);
            }
        }
        this.b.LJJIFFI = 0L;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        String aid;
        PlayMethod playMethod;
        String str2;
        WatchLaterInfoStruct watchLaterInfoStruct;
        PlayProgressStruct playProgressStruct;
        int i;
        PlayProgressStruct playProgressStruct2;
        Aweme aweme = this.b.LJIILL;
        String str3 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (Intrinsics.areEqual(aid, str)) {
            this.b.LJJIII = ListenAwemeNewPlayer.State.PAUSED;
        }
        ListenAwemeNewPlayer.LJIIIIZZ(this.b, str, null, 4);
        ListenAwemeNewPlayer listenAwemeNewPlayer = this.b;
        listenAwemeNewPlayer.getClass();
        if (str != null) {
            C2199921Awd c2199921Awd = C2199921Awd.LIZIZ;
            if (c2199921Awd.enable()) {
                Aweme awemeById = AwemeService.LJIJI().getAwemeById(str);
                long j = 0;
                if (awemeById != null && (watchLaterInfoStruct = awemeById.watchLaterInfo) != null && watchLaterInfoStruct.addTimestamp > 0) {
                    long jLIZJ = listenAwemeNewPlayer.LIZJ();
                    if (jLIZJ <= 0) {
                        String str4 = C1693360u3f.LIZ;
                        jLIZJ = ((Number) C1693360u3f.LJ(awemeById, listenAwemeNewPlayer.LJII.e).getFirst()).longValue();
                    }
                    if (jLIZJ <= 0) {
                        if (awemeById != null && (playProgressStruct2 = awemeById.playProgress) != null) {
                            j = playProgressStruct2.playProgress;
                        }
                        jLIZJ = j;
                    }
                    if (awemeById != null) {
                        playProgressStruct = awemeById.playProgress;
                    } else {
                        playProgressStruct = null;
                    }
                    int i2 = 0;
                    if (playProgressStruct != null) {
                        i = playProgressStruct.watchTimes;
                    } else {
                        i = 0;
                    }
                    int iLIZIZ = C1693360u3f.LIZIZ(str) + i;
                    if ((iLIZIZ < 0 || (i2 = iLIZIZ) == 0) && c2199921Awd.LJ(jLIZJ, awemeById)) {
                        i2 = 1;
                    }
                    if (playProgressStruct != null) {
                        playProgressStruct.watchTimes = i2;
                        playProgressStruct.playProgress = jLIZJ;
                    }
                    HashMap map = new HashMap();
                    map.put("aid", str);
                    map.put("play_duration", Long.valueOf(jLIZJ));
                    map.put("loop_status", Integer.valueOf(i2));
                    map.put("action_type", 2);
                    c2199921Awd.LIZLLL().LIZ(map);
                }
                EventBusWrapper.post(new C565170LzM(str, false, false, true, false, false, 0, 118));
            }
        }
        ListenAwemeNewPlayer listenAwemeNewPlayer2 = this.b;
        int i3 = ObjectExtKt.toInt(AppMonitor.INSTANCE.isAppBackground());
        ListenAwemeNewPlayer listenAwemeNewPlayer3 = this.b;
        PlayingItemInfo value = listenAwemeNewPlayer3.LJII.f.getValue();
        if (value != null) {
            playMethod = value.LIZIZ;
        } else {
            playMethod = null;
        }
        C783850UiC c783850UiC = ListenAwemePlayerMonitor.LIZ;
        if (c783850UiC != null) {
            str2 = c783850UiC.LIZ;
        } else {
            str2 = null;
        }
        if (Intrinsics.areEqual(str2, "ListenAwemeAlarmPresenter")) {
            str3 = "kill";
        } else if (listenAwemeNewPlayer3.LJJIII == ListenAwemeNewPlayer.State.PAUSED) {
            str3 = "pause";
        } else if (playMethod != PlayMethod.AUTO && playMethod != PlayMethod.COMPILATION_AUTO) {
            if (playMethod != PlayMethod.SLIDE_UP && playMethod != PlayMethod.COMPILATION_SLIDE_LEFT) {
                if (playMethod != PlayMethod.SLIDE_DOWN && playMethod != PlayMethod.COMPILATION_SLIDE_RIGHT) {
                    if (playMethod == PlayMethod.CLICK) {
                        str3 = "change_video";
                    }
                } else {
                    str3 = "next";
                }
            } else {
                str3 = "previous";
            }
        } else {
            str3 = "finished";
        }
        listenAwemeNewPlayer2.LIZLLL(i3, str3);
        ListenAwemeNewPlayer listenAwemeNewPlayer4 = this.b;
        listenAwemeNewPlayer4.LJJIIJZLJL.LIZ(listenAwemeNewPlayer4.LJIILL);
    }

    @Override // X.InterfaceC1324110kS6
    public final void Ii(C20140813kZ c20140813kZ, C20140813kZ c20140813kZ2) {
        boolean z;
        if (c20140813kZ != null) {
            String aid = c20140813kZ.getAweme().getAid();
            if (aid != null) {
                Iterator it = ((ArrayList) LocalAddPlayingListCacheManager.LIZIZ).iterator();
                while (it.hasNext()) {
                    C20138913kG c20138913kG = (C20138913kG) it.next();
                    if (Intrinsics.areEqual(c20138913kG.LIZ, aid)) {
                        c20138913kG.LIZIZ = true;
                    }
                }
                LocalAddPlayingListCacheManager.LIZJ();
            }
            this.b.LJIJJLI = false;
            ListenAwemeAlarm.LJIIIIZZ.postValue(Boolean.FALSE);
        }
        if (c20140813kZ2 != null) {
            String aid2 = c20140813kZ2.getAweme().getAid();
            long jCurrentTimeMillis = System.currentTimeMillis();
            Lazy lazy = ListenAwemeKVUtils.LIZ;
            if (jCurrentTimeMillis - ((Number) ListenAwemeKVUtils.LIZIZ("cache_toast_shwo_time", 0L)).longValue() > 86400000) {
                z = true;
            } else {
                z = false;
            }
            if (((Boolean) ListenAwemeUseDiskCacheUnfinishItemExperiment.LIZ.getValue()).booleanValue() && !LocalAddPlayingListCacheManager.LJFF && z && aid2 != null) {
                List<C20138913kG> list = LocalAddPlayingListCacheManager.LIZIZ;
                if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                    return;
                }
                Iterator it2 = ((ArrayList) list).iterator();
                while (it2.hasNext()) {
                    C20138913kG c20138913kG2 = (C20138913kG) it2.next();
                    if (Intrinsics.areEqual(c20138913kG2.LIZ, aid2) && c20138913kG2.LIZJ) {
                        DuxToastV2 duxToastV2 = DuxToastV2.INSTANCE;
                        AppContextManager appContextManager = AppContextManager.INSTANCE;
                        DuxToastV2.makeShowSystemToast$default(duxToastV2, appContextManager.getApplicationContext(), appContextManager.getApplicationContext().getString(R.string.__res_0x7f1150fb, String.valueOf(LocalAddPlayingListCacheManager.LJI)), null, null, 0, false, null, false, 252, null);
                        Lazy lazy2 = ListenAwemeKVUtils.LIZ;
                        ListenAwemeKVUtils.LIZJ(Long.valueOf(System.currentTimeMillis()), "cache_toast_shwo_time");
                        return;
                    }
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        PlayMethod playMethod;
        int iIntValue;
        int i;
        String str2;
        C20140813kZ c20140813kZ;
        C20140813kZ c20140813kZFl1;
        Aweme aweme;
        Integer num;
        Object objCreateFailure;
        Object next;
        String str3 = this.a;
        Aweme aweme2 = null;
        if (str3 != null) {
            try {
                Iterator it = ((ArrayList) this.b.LJII.c.nl1()).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C20140813kZ) next).getAweme().getAid(), str3)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C20140813kZ c20140813kZ2 = (C20140813kZ) next;
                if (c20140813kZ2 != null) {
                    C2266291DgO.LIZIZ(c20140813kZ2.getAweme().getAid(), 42200, c20140813kZ2.getAweme().getAwemeType(), c20140813kZ2.getAweme());
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.lis1.v2.pl.ListenAwemeNewPlayer$playerListener$1", "orenfirfra", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1865boximpl(objCreateFailure);
        }
        C20133413jN.LIZ(System.currentTimeMillis());
        ListenAwemeNewPlayer listenAwemeNewPlayer = this.b;
        if (listenAwemeNewPlayer.LIZJ) {
            InterfaceC1684230tow interfaceC1684230tow = listenAwemeNewPlayer.LJI;
            if (interfaceC1684230tow == null) {
                Intrinsics.throwUninitializedPropertyAccessException("dPlayer");
                interfaceC1684230tow = null;
            }
            interfaceC1684230tow.getPlayer().LIZIZ(CameraPositionSearchWaitTime.DEFAULT);
        } else {
            ISimPlayer.IVideoInfoProvider videoInfoProvider = listenAwemeNewPlayer.LJFF.getVideoInfoProvider();
            if (videoInfoProvider != null) {
                videoInfoProvider.LIZIZ(CameraPositionSearchWaitTime.DEFAULT);
            }
        }
        this.b.LJIJJ = TuplesKt.to(str, Boolean.TRUE);
        this.b.LJIJI(SystemClock.elapsedRealtime());
        C20139313kK c20139313kK = this.b.LJIJI;
        if (c20139313kK != null) {
            playMethod = c20139313kK.LIZIZ;
        } else {
            playMethod = null;
        }
        if (playMethod != PlayMethod.RESTORE && (!LARadioModeExperiment.LIZ() || (LARadioModeExperiment.LIZ() && !Intrinsics.areEqual(this.a, str)))) {
            ListenAwemeNewPlayer listenAwemeNewPlayer2 = this.b;
            ListenAwemeFragmentVM vm = listenAwemeNewPlayer2.LJII;
            Intrinsics.checkNotNullParameter(vm, "vm");
            EventMapBuilder eventMapBuilderLIZJ = C20139813kP.LIZJ(C20139813kP.LJIIIZ(vm, null), listenAwemeNewPlayer2);
            Intrinsics.checkNotNullParameter(eventMapBuilderLIZJ, "<this>");
            if (ContinuePlayTimeMobExp.LIZ()) {
                eventMapBuilderLIZJ.appendParam("start_moment", listenAwemeNewPlayer2.LIZJ());
                C20140813kZ c20140813kZYk1 = vm.Yk1();
                if (c20140813kZYk1 != null) {
                    aweme2 = c20140813kZYk1.getAweme();
                }
                if (ContinuePlayConditionOpt.LIZ()) {
                    OptAllSceneStrategy.LIZ.getClass();
                    if (OptAllSceneStrategy.LIZ(aweme2)) {
                        eventMapBuilderLIZJ.appendParam("relay_strategy", ContinuePlayConditionOptConfigExp.LIZ().LIZJ);
                        eventMapBuilderLIZJ.appendParam("relay_local_record", ContinuePlayDiskCacheExp.LIZIZ().LIZ());
                    }
                }
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("video_play", eventMapBuilderLIZJ.builder(), "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "com.ss.android.ugc.aweme.listen.v2.mob.MobKt", "videoPlayEvent", "(Lcom/ss/android/ugc/aweme/listen/v2/viewmodel/ListenAwemeFragmentVM;Lcom/ss/android/ugc/aweme/listen/v2/player/ListenAwemeNewPlayer;)V", ProfileManager.VERSION);
        }
        ListenAwemeNewPlayer listenAwemeNewPlayer3 = this.b;
        listenAwemeNewPlayer3.LJIILLIIL(listenAwemeNewPlayer3.LJIIJ);
        this.a = str;
        ListenAwemeNewPlayer listenAwemeNewPlayer4 = this.b;
        C20140813kZ c20140813kZ3 = listenAwemeNewPlayer4.LJIILJJIL;
        if (c20140813kZ3 != null && (aweme = c20140813kZ3.getAweme()) != null && (num = aweme.duration) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        listenAwemeNewPlayer4.LJJ = iIntValue;
        ListenAwemeNewPlayer listenAwemeNewPlayer5 = this.b;
        listenAwemeNewPlayer5.LJJIFFI = 0L;
        if (listenAwemeNewPlayer5.LIZJ && listenAwemeNewPlayer5.LIZLLL && (c20140813kZ = listenAwemeNewPlayer5.LJIILJJIL) != null && (c20140813kZFl1 = listenAwemeNewPlayer5.LJII.c.Fl1(c20140813kZ)) != null) {
            Aweme aweme3 = c20140813kZFl1.getAweme();
            PreloadType.Normal normal = PreloadType.Normal.INSTANCE;
            C20065013Wb c20065013Wb = new C20065013Wb();
            c20065013Wb.LIZ = c20140813kZFl1.b;
            C13S7.LJIILIIL(aweme3, 0L, normal, null, c20065013Wb);
        }
        ListenAwemeNewPlayer listenAwemeNewPlayer6 = this.b;
        listenAwemeNewPlayer6.LJJIIJZLJL.LIZIZ(listenAwemeNewPlayer6.LJIILL, "listen_video");
        ListenAwemeNewPlayer listenAwemeNewPlayer7 = this.b;
        C1670610tSy c1670610tSy = listenAwemeNewPlayer7.LJJIIJZLJL;
        Pair[] pairArr = new Pair[2];
        AudioPlayMode value = listenAwemeNewPlayer7.LJII.r.getValue();
        if (value == null) {
            i = -1;
        } else {
            i = C1351200l9n.LIZ[value.ordinal()];
        }
        String str4 = "";
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "reverse_play";
                }
            } else {
                str2 = "loop_play";
            }
        } else {
            str2 = "auto_play";
        }
        pairArr[0] = TuplesKt.to("play_status", str2);
        String str5 = this.b.LJII.a.g;
        if (str5 != null) {
            str4 = str5;
        }
        pairArr[1] = TuplesKt.to("from_group_id", str4);
        c1670610tSy.LIZLLL = MapsKt__MapsKt.hashMapOf(pairArr);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayProgressChange(String str, long j, long j2) {
        OnUIPlayListener.CC.$default$onPlayProgressChange(this, str, j, j2);
        this.b.LJJI = j;
    }
}
