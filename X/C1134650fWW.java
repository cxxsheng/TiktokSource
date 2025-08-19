package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.ug.sdk.luckybird.atomicservice.ILuckyAtomicService;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayBehaviorEvent;
import com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.luckybird.api.ILuckybirdService;
import com.ss.android.ugc.luckybird.pendant.LuckyBirdServiceImpl;
import com.ss.android.ugc.luckybird.pendant.core.IncentivePendantPresenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0fWW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1134650fWW implements InterfaceC1136370fZI {
    public static final C1134650fWW LIZ = new C1134650fWW();
    public static LuckyVideoPlayState LIZIZ;
    public static LuckyVideoPlayState LIZJ;
    public static final CopyOnWriteArrayList<Function2<LuckyVideoPlayState, LuckyVideoPlayState, Unit>> LIZLLL;
    public static final CopyOnWriteArrayList<Function1<LuckyVideoPlayBehaviorEvent, Unit>> LJ;
    public static final Set<String> LJFF;
    public static final Map<String, Long> LJI;
    public static final Map<String, Long> LJII;
    public static final TransmitHandler LJIIIIZZ;
    public static String LJIIIZ;
    public static long LJIIJ;
    public static final long LJIIJJI;
    public static long LJIIL;
    public static final RunnableC1134640fWV LJIILIIL;

    @Override // com.bytedance.ug.sdk.luckybird.atomicservice.ILuckyAtomicService
    public final ILuckyAtomicService.ServiceName getName() {
        return ILuckyAtomicService.ServiceName.VIDEO_PLAY;
    }

    @Override // X.InterfaceC1136370fZI
    public final LuckyVideoPlayState getPlayState() {
        return LIZIZ;
    }

    static {
        LuckyVideoPlayState luckyVideoPlayState;
        LuckyVideoPlayState luckyVideoPlayState2 = LuckyVideoPlayState.IDLE;
        LIZIZ = luckyVideoPlayState2;
        LIZJ = luckyVideoPlayState2;
        LIZLLL = new CopyOnWriteArrayList<>();
        LJ = new CopyOnWriteArrayList<>();
        LJFF = new LinkedHashSet();
        LJI = new LinkedHashMap();
        LJII = new LinkedHashMap();
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LuckyPlayStateServiceImpl_<clinit>_handler");
        LJIIIIZZ = transmitHandler;
        LJIIJ = Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL;
        LJIIJJI = 60000L;
        C20092213cj.b.LJFF(new OnUIPlayListener() { // from class: X.0k7w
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

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPause(String str) {
                OnUIPlayListener.CC.$default$onPlayPause(this, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayPause ");
                sb.append(str);
                C1137170faa.LIZ(3, "LuckyPlayStateServiceImpl", StringBuilderCache.release(sb));
                C1134650fWW c1134650fWW = C1134650fWW.LIZ;
                LuckyVideoPlayState luckyVideoPlayState3 = LuckyVideoPlayState.PAUSED;
                c1134650fWW.getClass();
                C1134650fWW.LJII(str, luckyVideoPlayState3, UGCMonitor.TYPE_VIDEO);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                OnUIPlayListener.CC.$default$onResumePlay(this, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onResumePlay ");
                sb.append(str);
                C1137170faa.LIZ(3, "LuckyPlayStateServiceImpl", StringBuilderCache.release(sb));
                C1134650fWW c1134650fWW = C1134650fWW.LIZ;
                LuckyVideoPlayState luckyVideoPlayState3 = LuckyVideoPlayState.PLAYING;
                c1134650fWW.getClass();
                C1134650fWW.LJII(str, luckyVideoPlayState3, UGCMonitor.TYPE_VIDEO);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str, PlayerEvent playerEvent) {
                OnUIPlayListener.CC.$default$onPlaying(this, str, playerEvent);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlaying ");
                sb.append(str);
                C1137170faa.LIZ(3, "LuckyPlayStateServiceImpl", StringBuilderCache.release(sb));
                C1134650fWW c1134650fWW = C1134650fWW.LIZ;
                LuckyVideoPlayState luckyVideoPlayState3 = LuckyVideoPlayState.PLAYING;
                c1134650fWW.getClass();
                C1134650fWW.LJII(str, luckyVideoPlayState3, UGCMonitor.TYPE_VIDEO);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompleted(String str, int i) {
                OnUIPlayListener.CC.$default$onPlayCompleted(this, str, i);
                if (i > 0) {
                    Set<String> set = C1134650fWW.LJFF;
                    if (!CollectionsKt___CollectionsKt.contains(set, str) && str != null) {
                        set.add(str);
                        IncentivePendantPresenter.LIZ.getClass();
                        IncentivePendantPresenter.LJIILLIIL("play_completed", false);
                        C1135730fYG.LIZIZ(IncentivePendantPresenter.LIZIZ, "repeat_play");
                        if (C1143870flO.LIZ().LIZIZ("first_complete_play_video", Boolean.TRUE) && IncentivePendantPresenter.LJFF && !IncentivePendantPresenter.LJI) {
                            C1137170faa.LIZ(4, "LuckyPlayStateServiceImpl", "onPlayCompleted: 首次完播弹不计时toast");
                            C1143870flO.LIZ().LIZLLL("first_complete_play_video", false);
                            C1134650fWW.LIZ.getClass();
                            C1134650fWW.LJI("重复当前视频不计时", "red_packet");
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("1onPlayCompleted ");
                sb.append(str);
                C1137170faa.LIZ(3, "LuckyPlayStateServiceImpl", StringBuilderCache.release(sb));
            }
        });
        if (((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).isPlaying()) {
            luckyVideoPlayState = LuckyVideoPlayState.PLAYING;
        } else {
            luckyVideoPlayState = LuckyVideoPlayState.PAUSED;
        }
        LJII(null, luckyVideoPlayState, UGCMonitor.TYPE_VIDEO);
        LJIILIIL = RunnableC1134640fWV.a;
    }

    @Override // X.InterfaceC1136370fZI
    public final void LIZ(Function1<? super LuckyVideoPlayBehaviorEvent, Unit> eventReceiver) {
        Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
        LJ.remove(eventReceiver);
    }

    @Override // X.InterfaceC1136370fZI
    public final void LIZLLL(Function2<? super LuckyVideoPlayState, ? super LuckyVideoPlayState, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        LIZLLL.remove(observer);
    }

    @Override // X.InterfaceC1136370fZI
    public final void LIZIZ(Function2<? super LuckyVideoPlayState, ? super LuckyVideoPlayState, Unit> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        CopyOnWriteArrayList<Function2<LuckyVideoPlayState, LuckyVideoPlayState, Unit>> copyOnWriteArrayList = LIZLLL;
        if (!copyOnWriteArrayList.contains(observer)) {
            copyOnWriteArrayList.add(observer);
        }
    }

    @Override // X.InterfaceC1136370fZI
    public final void LJFF(Function1 eventReceiver) {
        Intrinsics.checkNotNullParameter(eventReceiver, "eventReceiver");
        CopyOnWriteArrayList<Function1<LuckyVideoPlayBehaviorEvent, Unit>> copyOnWriteArrayList = LJ;
        if (!copyOnWriteArrayList.contains(eventReceiver)) {
            copyOnWriteArrayList.add(eventReceiver);
        }
    }

    public static void LJI(String subTitle, String scene) {
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(scene, "scene");
        ILuckybirdService iLuckybirdServiceLIZ = LuckyBirdServiceImpl.LIZ();
        if (iLuckybirdServiceLIZ != null) {
            iLuckybirdServiceLIZ.LJIIZILJ(scene, new C1134720fWd(new C1133690fUy(null, null, null, new C1134310fVy("bubble", new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8("计时暂停", "#FFFFFF", true, null, 15.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), new C1134380fW5(null, CollectionsKt__CollectionsJVMKt.listOf(new C1134410fW8(subTitle, "#FFFFFF", false, null, 12.0f, null)), null, null, null, Boolean.FALSE, null, null, null, null, null, null, null, true, null), null, new C1126140fIn(5000, null), null, null, null, 0, null, null, null), null, null, null, 0, null), (List) null, 6), null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0144  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(java.lang.String r13, com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState r14, java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 427
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1134650fWW.LJII(java.lang.String, com.bytedance.ug.sdk.luckybird.atomicservice.LuckyVideoPlayState, java.lang.String):void");
    }
}
