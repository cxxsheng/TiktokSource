package X;

import Y.ACListenerS18S0200000_4;
import Y.AComparatorS58S0000000_4;
import android.os.Handler;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.applog.TeaAgent;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.experiment.ResolutionSelectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.o.oplayer.client.player.DPlayerState;
import com.ss.android.ugc.aweme.o.oplayer.util.OVideoResolutionUtils;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.08vA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2313308vA extends LandscapeFragmentBasePresenter implements InterfaceC2219608g3, InterfaceC1067450dm8 {
    public C2300208t3 u;
    public int v;
    public boolean w;
    public boolean x;
    public ManualResolution y;
    public ManualResolution z;

    @Override // X.InterfaceC1067450dm8
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC2302308tO
    public final void onHide() {
    }

    @Override // X.InterfaceC2302308tO
    public final void onShow() {
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 parentTrackNode() {
        return null;
    }

    @Override // X.InterfaceC1067450dm8
    public final InterfaceC1067450dm8 referrerTrackNode() {
        return null;
    }

    @Override // X.InterfaceC2219608g3
    public final ManualResolution getCurResolution() {
        C09DR player;
        C1689490txQ playInfo;
        ManualResolution manualResolutionLJI;
        ManualResolution manualResolution = this.z;
        if (manualResolution == null) {
            InterfaceC1684230tow interfaceC1684230tow = this.h;
            if (interfaceC1684230tow == null || (player = interfaceC1684230tow.getPlayer()) == null || (playInfo = player.getPlayInfo()) == null || (manualResolutionLJI = playInfo.LJI()) == null) {
                return ManualResolution.Manual_Auto;
            }
            return manualResolutionLJI;
        }
        return manualResolution;
    }

    @Override // X.InterfaceC2219608g3
    public final List<ManualResolution> LJIJJLI() {
        C09DR player;
        C1689470txO videoInfo;
        ManualResolution[] manualResolutionArrLJII;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null && (videoInfo = player.getVideoInfo()) != null && (manualResolutionArrLJII = videoInfo.LJII()) != null) {
            if (manualResolutionArrLJII.length > 1) {
                ArraysKt___ArraysJvmKt.sortWith(manualResolutionArrLJII, new AComparatorS58S0000000_4(10));
            }
            List<ManualResolution> mutableList = ArraysKt___ArraysKt.toMutableList(manualResolutionArrLJII);
            if (mutableList != null) {
                mutableList.add(ManualResolution.Manual_Auto);
                ArrayList arrayList = new ArrayList();
                for (Object resolution : mutableList) {
                    Lazy lazy = OVideoResolutionUtils.LIZ;
                    Intrinsics.checkNotNullParameter(resolution, "resolution");
                    if (((Map) OVideoResolutionUtils.LIZ.getValue()).get(resolution) != null) {
                        arrayList.add(resolution);
                    }
                }
                return mutableList;
            }
        }
        return CollectionsKt__CollectionsJVMKt.listOf(ManualResolution.Manual_Auto);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2313308vA(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.y = ManualResolution.Manual_Auto;
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLIIII(boolean z) {
        if (!z) {
            this.y = ManualResolution.Manual_Auto;
            this.z = null;
            this.v = 0;
            this.w = false;
            this.x = false;
        }
    }

    public final void LLLIILIL(ManualResolution manualResolution) {
        if (manualResolution != null) {
            getQuery().visible();
            getQuery().text(OVideoResolutionUtils.LIZJ(manualResolution));
        }
    }

    @Override // X.InterfaceC1067450dm8, X.InterfaceC2205808dp
    public final void w9(C03B7 params) {
        Aweme aweme;
        Intrinsics.checkNotNullParameter(params, "params");
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            params.LIZJ(TeaAgent.getServerDeviceId(), "device_id", false, "default");
            params.LIZJ(aweme.getAid(), "group_id", false, "default");
            params.LIZJ(C16EO.LJ(aweme), "vduration", false, "default");
            params.LIZJ(LLJZ().g1, "enter_from", false, "default");
            params.LIZJ(1, "is_landscape_status", false, "default");
        }
    }

    @Override // X.InterfaceC2219608g3
    public final void LJJJ(ManualResolution resolution) {
        Aweme aweme;
        C09DR player;
        Intrinsics.checkNotNullParameter(resolution, "resolution");
        ManualResolution curResolution = getCurResolution();
        this.y = curResolution;
        this.z = resolution;
        String strLIZIZ = C2330708xy.LIZIZ(LJIJJLI());
        LandscapeFeedItem landscapeFeedItem = this.l;
        if (landscapeFeedItem != null) {
            aweme = landscapeFeedItem.getAweme();
        } else {
            aweme = null;
        }
        C20118413gx.LIZJ(this, curResolution, resolution, strLIZIZ, C2330708xy.LIZ(aweme));
        LLJZIJLIL().V2.setValue(new C2300408t5());
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player = interfaceC1684230tow.getPlayer()) != null) {
            player.LJIIZILJ(resolution);
        }
        LLLIILIL(resolution);
        if (resolution != ManualResolution.Manual_Auto) {
            this.v = 2;
            this.x = true;
            NextLiveData<Pair<String, Boolean>> nextLiveData = LLJZIJLIL().G2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(OVideoResolutionUtils.LIZJ(resolution));
            sb.append(" 切换中...");
            nextLiveData.setValue(new Pair<>(StringBuilderCache.release(sb), Boolean.TRUE));
            ManualResolution clarityNow = this.y;
            Intrinsics.checkNotNullParameter(clarityNow, "clarityNow");
            C20118413gx.LJI(this, clarityNow, resolution, 1);
        } else {
            this.v = 1;
            LLJZIJLIL().C2.setValue(new Pair<>("已切换至智能清晰度模式", Boolean.TRUE));
            C20118413gx.LIZIZ(this, this.y, resolution);
        }
        OVideoResolutionUtils.LJ(resolution);
    }

    @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
    public final void LLLFZ(View view, QModel qModel) {
        C09DR player;
        C1689490txQ playInfo;
        C09DR player2;
        Intrinsics.checkNotNullParameter(view, "view");
        getQuery().gone();
        View view2 = getQuery().view();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS18S0200000_4(view2, this, 221));
        this.y = ManualResolution.Manual_Auto;
        String sourceId = null;
        this.z = null;
        this.v = 0;
        this.w = false;
        this.x = false;
        InterfaceC1684230tow interfaceC1684230tow = this.h;
        if (interfaceC1684230tow != null && (player2 = interfaceC1684230tow.getPlayer()) != null) {
            player2.LJLZ(new InterfaceC1689750txq() { // from class: X.0Y5N
                public long a;
                public int b;
                public long c;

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
                public final void onPrepared() {
                    C2313308vA c2313308vA = this.d;
                    c2313308vA.LLLIILIL(c2313308vA.getCurResolution());
                }

                @Override // X.InterfaceC1689750txq
                public final void onPreparing() {
                    C2313308vA c2313308vA = this.d;
                    c2313308vA.LLLIILIL(c2313308vA.getCurResolution());
                }

                @Override // X.InterfaceC1689750txq
                public final void onRenderFirstFrame() {
                    C2313308vA c2313308vA = this.d;
                    c2313308vA.LLLIILIL(c2313308vA.getCurResolution());
                }

                @Override // X.InterfaceC1689750txq
                public final void Ya(DPlayerState newState) {
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onBuffering(boolean z) {
                    C2313308vA c2313308vA = this.d;
                    if (c2313308vA.v == 2 && !c2313308vA.w) {
                        if (z) {
                            this.a = System.currentTimeMillis();
                            return;
                        }
                        long jCurrentTimeMillis = System.currentTimeMillis() - this.a;
                        if (jCurrentTimeMillis > 0) {
                            this.c += jCurrentTimeMillis;
                            this.b++;
                        }
                        if (this.b <= ResolutionSelectExperiment.LIZ().LIZ() || this.c <= ResolutionSelectExperiment.LIZ().LIZIZ()) {
                            return;
                        }
                        this.c = 0L;
                        this.b = 0;
                        C2313308vA c2313308vA2 = this.d;
                        c2313308vA2.w = true;
                        NextLiveData<Pair<Runnable, Boolean>> nextLiveData = c2313308vA2.LLJZIJLIL().H2;
                        final C2313308vA c2313308vA3 = this.d;
                        nextLiveData.setValue(new Pair<>(new Runnable() { // from class: X.08vC
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                if (Intrinsics.areEqual(c2313308vA3.LLJLLL().B.getValue(), Boolean.TRUE)) {
                                    return;
                                }
                                Handler handlerLLLFF = c2313308vA3.LLLFF();
                                final C2313308vA c2313308vA4 = c2313308vA3;
                                handlerLLLFF.postDelayed(new Runnable() { // from class: X.08vB
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        C2313308vA c2313308vA5 = c2313308vA4;
                                        ManualResolution curResolution = c2313308vA5.getCurResolution();
                                        ManualResolution manualResolution = ManualResolution.Manual_Auto;
                                        C20118413gx.LIZLLL(c2313308vA5, curResolution, manualResolution);
                                        c2313308vA4.LJJJ(manualResolution);
                                    }
                                }, 500L);
                            }
                        }, Boolean.TRUE));
                        C2313308vA c2313308vA4 = this.d;
                        C20118413gx.LJ(c2313308vA4, c2313308vA4.getCurResolution());
                    }
                }

                @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
                public final void onManualResolutionChanged(String str, ManualResolution manualResolution, int i) {
                    if (manualResolution != null) {
                        C2313308vA c2313308vA = this.d;
                        this.c = 0L;
                        this.b = 0;
                        if (c2313308vA.x) {
                            c2313308vA.x = false;
                            NextLiveData<Pair<String, Boolean>> nextLiveData = c2313308vA.LLJZIJLIL().C2;
                            StringBuilder sb = StringBuilderCache.get();
                            Lazy lazy = OVideoResolutionUtils.LIZ;
                            ManualResolution manualResolution2 = c2313308vA.z;
                            if (manualResolution2 == null) {
                                manualResolution2 = manualResolution;
                            }
                            sb.append(OVideoResolutionUtils.LIZJ(manualResolution2));
                            sb.append(" 切换完成");
                            nextLiveData.setValue(new Pair<>(StringBuilderCache.release(sb), Boolean.TRUE));
                            ManualResolution manualResolution3 = c2313308vA.y;
                            ManualResolution manualResolution4 = c2313308vA.z;
                            if (manualResolution4 != null) {
                                manualResolution = manualResolution4;
                            }
                            C20118413gx.LIZIZ(c2313308vA, manualResolution3, manualResolution);
                        }
                    }
                }
            });
        }
        InterfaceC1684230tow interfaceC1684230tow2 = this.h;
        if (interfaceC1684230tow2 != null && (player = interfaceC1684230tow2.getPlayer()) != null && (playInfo = player.getPlayInfo()) != null) {
            LandscapeFeedItem landscapeFeedItem = this.l;
            if (landscapeFeedItem != null) {
                sourceId = landscapeFeedItem.getSourceId();
            }
            if (playInfo.LLIZLLLIL(sourceId)) {
                LLLIILIL(getCurResolution());
            }
        }
        Query query = getQuery();
        int i = C2297808sf.LJIIIIZZ;
        int i2 = C2297808sf.LJIIIZ;
        query.expandTouchSize(i, i2, i, i2);
    }
}
