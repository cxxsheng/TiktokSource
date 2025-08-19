package X;

import android.os.Handler;
import androidx.fragment.app.Fragment;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.ml.video.db.AlbumExtDao;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.ugc.aweme.EpisodeInfoStructNew;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS86S1200000_4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.08uk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2310708uk extends LandscapeFragmentBasePresenter {
    public boolean u;
    public boolean v;
    public final CompositeDisposable w;
    public EpisodeInfoStructNew x;
    public final C09CK y;
    public final C0Y0S z;

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter, com.ss.android.ugc.aweme.kiwi.viewpager.QLifecycleFragmentPresenter, com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        C09DR player;
        super.onUnBind();
        this.w.clear();
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LLJIJIL(this.z);
        }
        QmiHandler.removeCallbacksAndMessages2(LLLFF(), null);
    }

    public final void LLLIL() {
        Aweme aweme;
        Video video;
        Integer numValueOf;
        int iIntValue;
        InterfaceC1684230tow interfaceC1684230tow;
        C09DR player;
        LandscapeFeedItem landscapeFeedItem = this.l;
        Aweme aweme2 = null;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null && (video = aweme.getVideo()) != null && (numValueOf = Integer.valueOf(video.getDuration())) != null && numValueOf.intValue() > 0) {
            LandscapeFeedItem landscapeFeedItem2 = this.l;
            if (landscapeFeedItem2 != null) {
                aweme2 = landscapeFeedItem2.getAweme();
            }
            if (C1693090u3E.LJII(aweme2)) {
                return;
            }
            Integer value = LLJZIJLIL().b.getValue();
            if (value != null) {
                iIntValue = value.intValue();
            } else {
                iIntValue = 0;
            }
            if (iIntValue < LLJZ().U4 && (interfaceC1684230tow = this.h) != null && (player = interfaceC1684230tow.getPlayer()) != null) {
                player.seek((LLJZ().U4 / numValueOf.intValue()) * 100);
            }
            if (LLJZ().U4 > 0.0f || LLJZ().V4 > 0.0f) {
                LLJZIJLIL().f1299O.postValue(new C2311008un(8, "本片已开启自动跳过片头/片尾"));
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v5, types: [X.0Y0S] */
    public C2310708uk(Fragment fragment) {
        Object next;
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.w = new CompositeDisposable();
        List<C09CK> list = C2310908um.LIZ;
        Iterator<T> it = C2310908um.LIZ.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C09CK) next).LIZ, "long_video_play_skip")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        this.y = (C09CK) next;
        this.z = new InterfaceC1689750txq() { // from class: X.0Y0S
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

            @Override // X.InterfaceC1689750txq
            public final void onRenderFirstFrame() {
                Aweme aweme;
                LandscapeFeedItem landscapeFeedItem = this.a.l;
                Aweme aweme2 = null;
                if (landscapeFeedItem != null) {
                    aweme = landscapeFeedItem.getAweme();
                } else {
                    aweme = null;
                }
                String strLJIIZILJ = C1695730u7U.LJIIZILJ(aweme);
                if (StringsKt__StringsKt.isBlank(strLJIIZILJ) || Intrinsics.areEqual(this.a.LLJZ().q4.getValue(), Boolean.TRUE)) {
                    return;
                }
                if (AlbumExtDao.LIZIZ(strLJIIZILJ)) {
                    final C2310708uk c2310708uk = this.a;
                    LandscapeFeedItem landscapeFeedItem2 = c2310708uk.l;
                    if (landscapeFeedItem2 != null) {
                        aweme2 = landscapeFeedItem2.getAweme();
                    }
                    if (!C1693090u3E.LJII(aweme2) && c2310708uk.LLJZ().W4 && c2310708uk.LLJZ().U4 > 0.0f) {
                        c2310708uk.LLLFF().postDelayed(new Runnable() { // from class: X.08ti
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c2310708uk.LLJZIJLIL().f1299O.postValue(new C2311008un(8, "已为您跳过片头"));
                            }
                        }, 200L);
                        c2310708uk.LLJZ().W4 = false;
                        return;
                    }
                    return;
                }
                Handler handlerLLLFF = this.a.LLLFF();
                final C2310708uk c2310708uk2 = this.a;
                handlerLLLFF.postDelayed(new Runnable() { // from class: X.08uj
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LandscapeFeedItem landscapeFeedItem3;
                        Video video;
                        Integer numValueOf;
                        Integer numValueOf2;
                        C1785820wSn c1785820wSn;
                        C1785820wSn c1785820wSn2;
                        final C2310708uk c2310708uk3 = c2310708uk2;
                        if (!c2310708uk3.u) {
                            if ((c2310708uk3.LLJZ().V4 < 0.0f && c2310708uk3.LLJZ().U4 < 0.0f) || (landscapeFeedItem3 = c2310708uk3.l) == null) {
                                return;
                            }
                            String strLJIIZILJ2 = C1695730u7U.LJIIZILJ(landscapeFeedItem3.getAweme());
                            if (StringsKt__StringsKt.isBlank(strLJIIZILJ2)) {
                                return;
                            }
                            C09CK c09ck = c2310708uk3.y;
                            if (c09ck != null && c09ck.LIZIZ == 2) {
                                return;
                            }
                            Aweme aweme3 = landscapeFeedItem3.getAweme();
                            String aid = null;
                            if (aweme3 == null || (video = aweme3.getVideo()) == null || (numValueOf = Integer.valueOf(video.getDuration())) == null || numValueOf.intValue() <= 0) {
                                return;
                            }
                            if ((strLJIIZILJ2.length() != 0 && (c1785820wSn2 = AlbumExtDao.LIZ.get(AlbumExtDao.LIZJ(strLJIIZILJ2))) != null && c1785820wSn2.LIZLLL >= 3) || C1693090u3E.LJII(landscapeFeedItem3.getAweme())) {
                                return;
                            }
                            c2310708uk3.LLJZIJLIL().f1299O.postValue(new C2311008un(7, "本片是否跳过片头/片尾?", new C2311108uo("跳过", new ALambdaS86S1200000_4(strLJIIZILJ2, c2310708uk3, landscapeFeedItem3, 4)), false));
                            c2310708uk3.LLLFF().postDelayed(new Runnable() { // from class: X.08uD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    c2310708uk3.LLJZIJLIL().f1298J.setValue(2);
                                }
                            }, 5000L);
                            if (strLJIIZILJ2.length() != 0 && (c1785820wSn = AlbumExtDao.LIZ.get(AlbumExtDao.LIZJ(strLJIIZILJ2))) != null) {
                                c1785820wSn.LIZLLL++;
                                AlbumExtDao.LJ(c1785820wSn);
                            }
                            Aweme aweme4 = landscapeFeedItem3.getAweme();
                            String str = c2310708uk3.LLJZ().g1;
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            eventMapBuilderNewBuilder.appendParam("enter_from", str);
                            if (aweme4 != null) {
                                numValueOf2 = Integer.valueOf(aweme4.getAwemeType());
                            } else {
                                numValueOf2 = null;
                            }
                            eventMapBuilderNewBuilder.appendParam("aweme_type", numValueOf2);
                            if (aweme4 != null) {
                                aid = aweme4.getAid();
                            }
                            eventMapBuilderNewBuilder.appendParam("group_id", aid);
                            eventMapBuilderNewBuilder.appendParam("is_landscape_status", 1);
                            eventMapBuilderNewBuilder.appendParam("group_source", C1695730u7U.LJJIFFI(aweme4));
                            eventMapBuilderNewBuilder.appendParam("episode_type", C1695730u7U.LJJ(aweme4));
                            eventMapBuilderNewBuilder.appendParam("album_id", C1695730u7U.LJIIZILJ(aweme4));
                            eventMapBuilderNewBuilder.appendParam("episode_id", C1695730u7U.LJIJJLI(aweme4));
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("lv_skip_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "com.ss.android.ugc.aweme.longervideo.landscape.mob.MobHelper", "logSkipAskTipShow", "(Lcom/ss/android/ugc/aweme/feed/model/Aweme;Ljava/lang/String;)V", "0");
                            c2310708uk3.u = true;
                        }
                    }
                }, 500L);
            }

            @Override // X.InterfaceC1689750txq
            public final void Ya(DPlayerState newState) {
                Intrinsics.checkNotNullParameter(newState, "newState");
            }
        };
    }

    public final void LLLIILIL(String str, List list) {
        Object next;
        if (list == null) {
            return;
        }
        Iterator it = list.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(str, ((EpisodeInfoStructNew) next).episodeId)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        int iIndexOf = CollectionsKt___CollectionsKt.indexOf((List<? extends Object>) list, next) + 1;
        if (iIndexOf > 0 && iIndexOf < list.size()) {
            this.x = (EpisodeInfoStructNew) list.get(iIndexOf);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x006c A[PHI: r5
      0x006c: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:31:0x006a, B:29:0x0066] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLFZ(android.view.View r8, com.ss.android.ugc.aweme.kiwi.model.QModel r9) {
        /*
            r7 = this;
            java.lang.String r0 = "view"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            boolean r0 = com.ss.android.ugc.aweme.ml.video.ab.LVideoSkipOpt.LIZ()
            if (r0 != 0) goto Lc
            return
        Lc:
            android.os.Handler r0 = r7.LLLFF()
            r6 = 0
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacksAndMessages2(r0, r6)
            r0 = 0
            r7.u = r0
            r7.v = r0
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r4 = r7.l
            if (r4 != 0) goto L1e
            return
        L1e:
            X.0tow r0 = r7.h
            if (r0 == 0) goto L2d
            X.09DR r1 = r0.getPlayer()
            if (r1 == 0) goto L2d
            X.0Y0S r0 = r7.z
            r1.LJLZ(r0)
        L2d:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            if (r0 == 0) goto Lca
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r4.getAweme()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isCopyRightLongVideo()
            if (r0 == 0) goto Lca
            r7.x = r6
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r0 = r7.l
            if (r0 == 0) goto L90
            com.ss.android.ugc.aweme.feed.model.Aweme r2 = r0.getAweme()
            if (r2 == 0) goto L90
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            androidx.lifecycle.MutableLiveData<X.0944> r0 = r0.D
            java.lang.Object r0 = r0.getValue()
            X.0944 r0 = (X.AnonymousClass0944) r0
            if (r0 == 0) goto Lf3
            java.util.List<com.ss.ugc.aweme.EpisodeInfoStructNew> r1 = r0.b
        L5c:
            com.ss.ugc.aweme.LVideoBriefStruct r2 = r2.lvideoBrief
            if (r2 == 0) goto L68
            com.ss.ugc.aweme.AlbumInfoStruct r0 = r2.albumInfo
            if (r0 == 0) goto L68
            java.lang.String r5 = r0.albumId
            if (r5 != 0) goto L6c
        L68:
            java.lang.String r5 = ""
            if (r2 == 0) goto L72
        L6c:
            com.ss.ugc.aweme.EpisodeInfoStructNew r0 = r2.episodeInfo
            if (r0 == 0) goto L72
            java.lang.String r6 = r0.episodeId
        L72:
            r2 = 1
            if (r1 == 0) goto L7b
            boolean r0 = r1.isEmpty()
            if (r0 == 0) goto L85
        L7b:
            X.0944 r0 = X.C092P.LIZJ(r5)
            if (r0 == 0) goto Lcb
            java.util.List<com.ss.ugc.aweme.EpisodeInfoStructNew> r1 = r0.b
            if (r1 == 0) goto Lcb
        L85:
            boolean r0 = r1.isEmpty()
            r0 = r0 ^ 1
            if (r0 != r2) goto Lcb
            r7.LLLIILIL(r6, r1)
        L90:
            X.08uy r0 = r7.LLJZIJLIL()
            androidx.lifecycle.MutableLiveData<java.lang.Integer> r3 = r0.b
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r7.getQContext()
            androidx.lifecycle.LifecycleOwner r2 = r0.lifecycleOwner()
            kotlin.jvm.internal.ALambdaS477S0200000_4 r1 = new kotlin.jvm.internal.ALambdaS477S0200000_4
            r0 = 54
            r1.<init>(r7, r4, r0)
            X.08tf r0 = new X.08tf
            r0.<init>(r1)
            r3.observe(r2, r0)
            X.08uy r0 = r7.LLJZIJLIL()
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r3 = r0.L1
            com.ss.android.ugc.aweme.kiwi.presenter.QContext r0 = r7.getQContext()
            androidx.lifecycle.LifecycleOwner r2 = r0.lifecycleOwner()
            kotlin.jvm.internal.ALambdaS477S0200000_4 r1 = new kotlin.jvm.internal.ALambdaS477S0200000_4
            r0 = 55
            r1.<init>(r7, r4, r0)
            X.08tf r0 = new X.08tf
            r0.<init>(r1)
            r3.observe(r2, r0)
        Lca:
            return
        Lcb:
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem r3 = r0.A
            if (r3 == 0) goto L90
            com.ss.android.ugc.aweme.longervideo.landscape.viewmodel.LandscapeActivityVM r0 = r7.LLJZ()
            int r2 = r0.v1
            kotlin.jvm.internal.ALambdaS30S2100000_4 r1 = new kotlin.jvm.internal.ALambdaS30S2100000_4
            r0 = 4
            r1.<init>(r5, r7, r6, r0)
            r0 = 408(0x198, float:5.72E-43)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = kotlin.jvm.internal.AFLambdaS356S0000000_4.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS356S0000000_4 r0 = (kotlin.jvm.internal.AFLambdaS356S0000000_4) r0
            io.reactivex.disposables.Disposable r1 = com.ss.android.ugc.aweme.longervideo.landscape.utils.LongVideoMetaContainer.LIZ(r3, r2, r1, r0)
            if (r1 == 0) goto L90
            io.reactivex.disposables.CompositeDisposable r0 = r7.w
            r0.add(r1)
            goto L90
        Lf3:
            r1 = r6
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2310708uk.LLLFZ(android.view.View, com.ss.android.ugc.aweme.kiwi.model.QModel):void");
    }
}
