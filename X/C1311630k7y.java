package X;

import Y.ACallableS123S0200000_28;
import android.os.SystemClock;
import bolts.Task;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.teen.commonfeed.quick.mob.TeenVideoMobPresenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0k7y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1311630k7y implements OnUIPlayListener {
    public final /* synthetic */ TeenVideoMobPresenter a;

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ OnUIPlayListener getWrapperedListener() {
        return OnUIPlayListener.CC.$default$getWrapperedListener(this);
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
    public final /* synthetic */ void onPlayCompletedFirstTime(String str, PlayerEvent playerEvent) {
        OnUIPlayListener.CC.$default$onPlayCompletedFirstTime(this, str, playerEvent);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayFailed(MediaError mediaError) {
        OnUIPlayListener.CC.$default$onPlayFailed(this, mediaError);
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

    public C1311630k7y(TeenVideoMobPresenter teenVideoMobPresenter) {
        this.a = teenVideoMobPresenter;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        Aweme awemeLJLLI;
        InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJI;
        if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
            Task.call(new ACallableS123S0200000_28(awemeLJLLI, this.a, 18), MobClickHelper.getExecutorService());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        InterfaceC1304110jvq interfaceC1304110jvq;
        Aweme awemeLJLLI;
        if (str != null) {
            TeenVideoMobPresenter teenVideoMobPresenter = this.a;
            Boolean bool = teenVideoMobPresenter.LJIIJ.get(str);
            teenVideoMobPresenter.LJIIJ.put(str, Boolean.FALSE);
            if (bool != null && bool.booleanValue() && (interfaceC1304110jvq = this.a.LJI) != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                TeenVideoMobPresenter teenVideoMobPresenter2 = this.a;
                teenVideoMobPresenter2.LIZLLL(awemeLJLLI);
                Task.call(new ACallableS123S0200000_28(awemeLJLLI, teenVideoMobPresenter2, 14), MobClickHelper.getExecutorService());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        Aweme awemeLJLLI;
        InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJI;
        if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
            TeenVideoMobPresenter teenVideoMobPresenter = this.a;
            if (awemeLJLLI.getAwemeType() == 68) {
                return;
            }
            Task.call(new ACallableS123S0200000_28(awemeLJLLI, teenVideoMobPresenter, 15), MobClickHelper.getExecutorService());
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayPrepare(String str) {
        Aweme awemeLJLLI;
        OnUIPlayListener.CC.$default$onPlayPrepare(this, str);
        if (str != null) {
            this.a.LJIIIZ.put(str, Boolean.TRUE);
        }
        InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJI;
        if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
            TeenVideoMobPresenter teenVideoMobPresenter = this.a;
            teenVideoMobPresenter.LJIIIIZZ = str;
            teenVideoMobPresenter.LJII = awemeLJLLI;
            awemeLJLLI.getAwemeType();
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayStop(String str) {
        InterfaceC1304110jvq interfaceC1304110jvq;
        Aweme awemeLJLLI;
        if (str != null) {
            TeenVideoMobPresenter teenVideoMobPresenter = this.a;
            Boolean bool = teenVideoMobPresenter.LJIIIZ.get(str);
            teenVideoMobPresenter.LJIIIZ.put(str, Boolean.FALSE);
            teenVideoMobPresenter.LJIIIZ.remove(str);
            teenVideoMobPresenter.LJIIJ.remove(str);
            if (bool != null && bool.booleanValue() && (interfaceC1304110jvq = this.a.LJI) != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
                Task.call(new ACallableS123S0200000_28(awemeLJLLI, this.a, 16), MobClickHelper.getExecutorService());
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        if (str != null) {
            TeenVideoMobPresenter teenVideoMobPresenter = this.a;
            Boolean bool = teenVideoMobPresenter.LJIIIZ.get(str);
            Boolean bool2 = Boolean.TRUE;
            if (!Intrinsics.areEqual(bool, bool2)) {
                onPlayPrepare(str);
            }
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            Long l = (Long) ((ConcurrentHashMap) teenVideoMobPresenter.LJIIJJI.getValue()).get(str);
            if (l == null || l.longValue() == 0) {
                ((ConcurrentHashMap) teenVideoMobPresenter.LJIIJJI.getValue()).put(str, Long.valueOf(jElapsedRealtime));
            }
            teenVideoMobPresenter.LJIIJ.put(str, bool2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        Aweme awemeLJLLI;
        InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJI;
        if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
            this.a.LIZLLL(awemeLJLLI);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        Aweme awemeLJLLI;
        String str2;
        int followerStatus;
        InterfaceC1304110jvq interfaceC1304110jvq = this.a.LJI;
        if (interfaceC1304110jvq != null && (awemeLJLLI = interfaceC1304110jvq.LJLLI(str)) != null) {
            TeenVideoMobPresenter teenVideoMobPresenter = this.a;
            String aid = awemeLJLLI.getAid();
            int awemeType = awemeLJLLI.getAwemeType();
            if (C1311640k7z.LIZ == null) {
                C1311640k7z.LIZ = new C1087750eIs();
            }
            C2266301DgP c2266301DgP = new C2266301DgP();
            c2266301DgP.LIZIZ = aid;
            c2266301DgP.LIZIZ(awemeLJLLI.isFamiliar());
            c2266301DgP.LJJJIL = 1;
            c2266301DgP.LIZJ = awemeType;
            c2266301DgP.LJIILLIIL = 2;
            Intrinsics.checkNotNull(awemeLJLLI);
            c2266301DgP.LJI = Boolean.valueOf(awemeLJLLI.getHideMixEntry());
            if (awemeLJLLI.isForwardAweme() && awemeLJLLI.getForwardItem() != null) {
                Aweme forwardItem = awemeLJLLI.getForwardItem();
                Intrinsics.checkNotNull(forwardItem);
                c2266301DgP.LJJIJL = forwardItem.getAid();
                Aweme forwardItem2 = awemeLJLLI.getForwardItem();
                Intrinsics.checkNotNull(forwardItem2);
                c2266301DgP.LJJIJLIJ = forwardItem2.getAuthorUid();
                Aweme forwardItem3 = awemeLJLLI.getForwardItem();
                Intrinsics.checkNotNull(forwardItem3);
                c2266301DgP.LJJIL = forwardItem3.getFollowStatus();
                Aweme forwardItem4 = awemeLJLLI.getForwardItem();
                Intrinsics.checkNotNull(forwardItem4);
                User author = forwardItem4.getAuthor();
                if (author != null) {
                    followerStatus = author.getFollowerStatus();
                } else {
                    followerStatus = 0;
                }
                c2266301DgP.LJJIZ = followerStatus;
            }
            String str3 = C1311640k7z.LIZIZ;
            if (str3 != null && str3.length() > 0 && 1 != 0 && (str2 = C1311640k7z.LIZJ) != null && str2.length() > 0) {
                c2266301DgP.LJJJJI = str3;
                c2266301DgP.LJJJJIZL = str2;
            }
            User author2 = awemeLJLLI.getAuthor();
            if (author2 != null) {
                c2266301DgP.LJ = author2.getFollowStatus();
                c2266301DgP.LJFF = author2.getFollowerStatus();
            }
            Boolean bool = awemeLJLLI.isInScope;
            if (bool != null) {
                Intrinsics.checkNotNull(bool);
                c2266301DgP.LJIIIIZZ = Boolean.valueOf(bool.booleanValue());
            }
            c2266301DgP.LJII = awemeLJLLI.getNearbyLevel();
            c2266301DgP.LJIIL = awemeLJLLI.geohash;
            C1311640k7z.LIZIZ = aid;
            c2266301DgP.LJIIIZ = C16EO.LJJIIZ(0, awemeLJLLI);
            c2266301DgP.LIZ = 0;
            C1087750eIs c1087750eIs = C1311640k7z.LIZ;
            if (c1087750eIs != null) {
                c1087750eIs.sendRequest(c2266301DgP.LIZ());
            }
            Task.call(new ACallableS123S0200000_28(awemeLJLLI, teenVideoMobPresenter, 17), MobClickHelper.getExecutorService());
        }
    }
}
