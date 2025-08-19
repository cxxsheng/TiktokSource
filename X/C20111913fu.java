package X;

import Y.ACallableS0S1401000_40;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap;
import com.ss.android.ugc.aweme.video.config.EventPlayType;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.aweme.video.simplayer.VideoInfoProvider;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoExtra;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.13fu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20111913fu implements OnUIPlayListener {
    public final C20112813g3 a;
    public final ISimPlayer.IVideoInfoProvider b;
    public HashMap<String, Object> c;
    public final LimitSizeLinkedHashMap<String, Long> d = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, Boolean> e = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, Boolean> f = new LimitSizeLinkedHashMap<>(20);
    public final LimitSizeLinkedHashMap<String, Boolean> g = new LimitSizeLinkedHashMap<>(20);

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

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onPlayStop(String str, JSONObject jSONObject) {
        OnUIPlayListener.CC.$default$onPlayStop(this, str, jSONObject);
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
    public final /* synthetic */ void onResumePlay(String str) {
        OnUIPlayListener.CC.$default$onResumePlay(this, str);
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

    public final C13Z9 LIZIZ() {
        C20112813g3 c20112813g3 = this.a;
        if (c20112813g3 != null) {
            return c20112813g3.LIZJ;
        }
        return null;
    }

    public final InterfaceC1689710txm LIZJ() {
        InterfaceC1689710txm interfaceC1689710txm;
        C20112813g3 c20112813g3 = this.a;
        if (c20112813g3 != null && (interfaceC1689710txm = c20112813g3.LIZIZ) != null) {
            return interfaceC1689710txm;
        }
        return new InterfaceC1689710txm() { // from class: X.0kWr
            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LIZJ() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJ() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJFF() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJIJJ() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJJIII() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJJIIJZLJL() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJJIIZ() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ HashMap LJJIJIIJIL(String str, JSONObject jSONObject) {
                return null;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJJIJLIJ() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ boolean LJJIZ() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ HashMap LJJJI(String str, boolean z) {
                return null;
            }

            @Override // X.InterfaceC1689710txm
            public final boolean canUseSimReport() {
                return false;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ HashMap onReportPlayFailed(int i, String str) {
                return null;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ HashMap onReportPlayResponse(String str) {
                return null;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ HashMap onReportPreparePlay(String str) {
                return null;
            }

            @Override // X.InterfaceC1689710txm
            public final /* synthetic */ HashMap onReportVideoBuffering(String str, boolean z) {
                return null;
            }

            @Override // X.InterfaceC1689710txm
            public final EventPlayType LJJIJIIJI() {
                return EventPlayType.VIDEO;
            }

            @Override // X.InterfaceC1689710txm
            public final BusinessType businessType() {
                return BusinessType.DEFAULT;
            }
        };
    }

    public final boolean LIZ() {
        InterfaceC1689710txm interfaceC1689710txm;
        C20112813g3 c20112813g3 = this.a;
        if (c20112813g3 != null && (interfaceC1689710txm = c20112813g3.LIZIZ) != null && interfaceC1689710txm.canUseSimReport()) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompleted(String str, int i) {
        if (str != null && i > 0) {
            C13W2.LIZJ.put(str, Integer.valueOf(i));
        }
    }

    public final void LJ(String str, boolean z) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        this.e.put(str, Boolean.valueOf(z));
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str, PlayerEvent playerEvent) {
        if (LIZ()) {
            if (LIZJ().LJJIZ() || playerEvent.LJI) {
                C13UG.LIZ().reportVideoPlaying(str);
            }
        }
    }

    public C20111913fu(VideoInfoProvider videoInfoProvider, C20112813g3 c20112813g3) {
        this.b = videoInfoProvider;
        this.a = c20112813g3;
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str, PlayerEvent playerEvent) {
        if (LIZ()) {
            if (LIZJ().LJJIIZ() || playerEvent.LJI) {
                LJ(str, true);
                C13UG.LIZ().reportVideoOnResume(str, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekEnd(String str, boolean z) {
        int iIntValue;
        Integer num;
        if (str != null) {
            LimitSizeLinkedHashMap<String, Integer> limitSizeLinkedHashMap = C13W2.LIZIZ;
            if (limitSizeLinkedHashMap.containsKey(str) && (num = limitSizeLinkedHashMap.get(str)) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 0;
            }
            int i = iIntValue + 1;
            if (str != null && i > 0) {
                C13W2.LIZIZ.put(str, Integer.valueOf(i));
            }
        }
        C13UG.LIZ().reportSeekEnd(str);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(final String str, final PlayerEvent playerEvent) {
        Boolean bool;
        if (LIZ()) {
            if ((LIZJ().LJJIJLIJ() || playerEvent.LJI) && !TextUtils.isEmpty(str) && this.e.containsKey(str) && (bool = this.e.get(str)) != null && bool.booleanValue()) {
                LJ(str, false);
                final InterfaceC1689710txm interfaceC1689710txmLIZJ = LIZJ();
                final C13Z9 c13z9LIZIZ = LIZIZ();
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.b;
                final HashMap<String, Object> map = this.c;
                final Long l = C13W2.LIZ.get(str);
                final BusinessType businessTypeLIZ = C13W2.LIZ(interfaceC1689710txmLIZJ);
                final SimVideoUrlModel simVideoUrlModelLJII = C13W2.LJII(iVideoInfoProvider, str);
                C13UG.LIZ().reportVideoPause(str, new Callable() { // from class: X.13Zs
                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX WARN: Type inference failed for: r1v0 */
                    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
                    /* JADX WARN: Type inference failed for: r1v13 */
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        ?? IsCache;
                        int iLJIL;
                        int iLIZLLL;
                        String strRelease;
                        C13Z9 c13z9 = c13z9LIZIZ;
                        SimVideoUrlModel simVideoUrlModel = simVideoUrlModelLJII;
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = iVideoInfoProvider;
                        BusinessType type = businessTypeLIZ;
                        String str2 = str;
                        Long l2 = l;
                        PlayerEvent playerEvent2 = playerEvent;
                        InterfaceC1689710txm interfaceC1689710txm = interfaceC1689710txmLIZJ;
                        HashMap map2 = map;
                        int iLJJIIJ = 0;
                        if (c13z9 != null) {
                            IsCache = c13z9.isCache(simVideoUrlModel);
                        } else {
                            IsCache = 0;
                        }
                        C20089713cK c20089713cK = new C20089713cK();
                        c20089713cK.LIZ.LIZ = IsCache;
                        int i = -1;
                        if (iVideoInfoProvider2 != null) {
                            iLJIL = iVideoInfoProvider2.LJIL();
                        } else {
                            iLJIL = -1;
                        }
                        c20089713cK.LIZ.LJI = iLJIL;
                        Intrinsics.checkNotNullParameter(type, "type");
                        c20089713cK.LIZ.getClass();
                        c20089713cK.LIZ.LJIIIZ = C13W2.LJ(iVideoInfoProvider2);
                        if (c13z9 != null) {
                            iLIZLLL = c13z9.LIZLLL();
                        } else {
                            iLIZLLL = 0;
                        }
                        c20089713cK.LIZ.LJ = iLIZLLL;
                        if (iVideoInfoProvider2 != null) {
                            iLJJIIJ = iVideoInfoProvider2.LJJIIJ(str2);
                        }
                        c20089713cK.LIZ.LIZIZ = iLJJIIJ;
                        if (C13W2.LJIIL()) {
                            strRelease = C13W2.LJI(str2);
                        } else {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(l2);
                            sb.append("");
                            strRelease = StringBuilderCache.release(sb);
                        }
                        C20074313Zq c20074313Zq = c20089713cK.LIZ;
                        c20074313Zq.LJIIIIZZ = strRelease;
                        if (BusinessType.T_FEED == type) {
                            if (playerEvent2 != null) {
                                i = playerEvent2.LJIIIZ;
                            }
                            c20074313Zq.LIZ(Integer.valueOf(i), "url_type");
                        }
                        if (interfaceC1689710txm != null) {
                            c20074313Zq.LIZ(interfaceC1689710txm.LJJIJIIJI(), "play_type");
                            c20074313Zq.LIZIZ(interfaceC1689710txm.onReportVideoBuffering(str2, true));
                        }
                        c20074313Zq.LIZIZ(map2);
                        return c20074313Zq;
                    }
                }, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPreparePlay(final String str, final PlayerEvent playerEvent) {
        long j;
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider;
        int iLIZIZ;
        if (LIZ()) {
            if (LIZJ().LJFF() || playerEvent.LJI) {
                LJ(str, true);
                if (!TextUtils.isEmpty(str)) {
                    this.f.put(str, Boolean.TRUE);
                }
                if (!TextUtils.isEmpty(str)) {
                    this.g.put(str, Boolean.TRUE);
                }
                if (!TextUtils.isEmpty(str) && (iVideoInfoProvider = this.b) != null) {
                    SimVideoUrlModel simVideoUrlModelLJJIFFI = iVideoInfoProvider.LJJIFFI(str);
                    C13Z9 c13z9LIZIZ = LIZIZ();
                    if (simVideoUrlModelLJJIFFI != null && c13z9LIZIZ != null) {
                        iLIZIZ = c13z9LIZIZ.LIZIZ(simVideoUrlModelLJJIFFI);
                    } else {
                        iLIZIZ = -1;
                    }
                    j = iLIZIZ;
                    this.d.put(str, Long.valueOf(j));
                } else {
                    j = -1;
                }
                final InterfaceC1689710txm interfaceC1689710txmLIZJ = LIZJ();
                final C13Z9 c13z9LIZIZ2 = LIZIZ();
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider2 = this.b;
                final int i = (int) j;
                final HashMap<String, Object> map = this.c;
                final Long lValueOf = Long.valueOf(System.currentTimeMillis());
                if (!PlayerSettingCenter.getRemoveRedundantParameters()) {
                    C20059413Tx.LIZLLL.execute(new RunnableC20122313ha(false));
                }
                C13W2.LIZ.put(str, lValueOf);
                C13W2.LIZLLL.put(str, Boolean.FALSE);
                C13W2.LJ.put(str, 1);
                final BusinessType businessTypeLIZ = C13W2.LIZ(interfaceC1689710txmLIZJ);
                final SimVideoUrlModel simVideoUrlModelLJII = C13W2.LJII(iVideoInfoProvider2, str);
                C13UG.LIZ().reportVideoPlayStart(str, new Callable() { // from class: X.13Zu
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        int iLIZLLL;
                        int i2;
                        int iLJJIJL;
                        int duration;
                        String strRelease;
                        long jLJJIJIL;
                        int iLJJ;
                        int i3;
                        int i4;
                        String str2 = str;
                        BusinessType type = businessTypeLIZ;
                        SimVideoUrlModel simVideoUrlModel = simVideoUrlModelLJII;
                        ISimPlayer.IVideoInfoProvider iVideoInfoProvider3 = iVideoInfoProvider2;
                        C13Z9 c13z9 = c13z9LIZIZ2;
                        Long l = lValueOf;
                        PlayerEvent playerEvent2 = playerEvent;
                        int i5 = i;
                        InterfaceC1689710txm interfaceC1689710txm = interfaceC1689710txmLIZJ;
                        HashMap map2 = map;
                        C13NO c13noLJIILLIIL = SessionManager.LJJIIZ.LJIILLIIL(str2);
                        C20089913cM c20089913cM = new C20089913cM();
                        c20089913cM.LIZ.LIZIZ = str2;
                        Intrinsics.checkNotNullParameter(type, "type");
                        C20075513a2 c20075513a2 = c20089913cM.LIZ;
                        c20075513a2.getClass();
                        c20075513a2.LJIJJ = type;
                        c20089913cM.LIZ.LJIILIIL = C13W2.LJIIIIZZ(simVideoUrlModel);
                        c20089913cM.LIZ.LJIILL = C13W2.LIZIZ(simVideoUrlModel);
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(C20059413Tx.LIZIZ().getAppID());
                        sb.append("");
                        c20089913cM.LIZ.LIZ = StringBuilderCache.release(sb);
                        c20089913cM.LIZ.LIZJ = C20059413Tx.LIZIZ().getAppVersion();
                        c20089913cM.LIZ.LJ = Config.getInstance().getPreloadType();
                        c20089913cM.LIZ.LJIILJJIL = C13W2.LJIIIZ(iVideoInfoProvider3, str2);
                        c20089913cM.LIZ.LJIILLIIL = C13W2.LIZJ(iVideoInfoProvider3, str2);
                        if (c13z9 != null) {
                            iLIZLLL = c13z9.LIZLLL();
                        } else {
                            iLIZLLL = 0;
                        }
                        c20089913cM.LIZ.LJIIZILJ = iLIZLLL;
                        if (c13noLJIILLIIL != null && (c13noLJIILLIIL.getHdrType() == 1 || c13noLJIILLIIL.getHdrType() == 2)) {
                            i2 = 1;
                        } else if (simVideoUrlModel != null && simVideoUrlModel.isHaveHdr() && c13noLJIILLIIL != null && c13noLJIILLIIL.getHdrType() == 0) {
                            i2 = -1;
                        } else {
                            i2 = 0;
                        }
                        c20089913cM.LIZ.LJIJ = i2;
                        if (iVideoInfoProvider3 != null) {
                            iLJJIJL = iVideoInfoProvider3.LJJIJL(str2);
                        } else {
                            iLJJIJL = -1;
                        }
                        c20089913cM.LIZ.LJIIJ = iLJJIJL;
                        if (simVideoUrlModel != null) {
                            duration = (int) simVideoUrlModel.getDuration();
                        } else {
                            duration = -1;
                        }
                        c20089913cM.LIZ.LIZLLL = duration;
                        if (C13W2.LJIIL()) {
                            strRelease = C13W2.LJI(str2);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(l);
                            sb2.append("");
                            strRelease = StringBuilderCache.release(sb2);
                        }
                        c20089913cM.LIZ.LJFF = strRelease;
                        if (iVideoInfoProvider3 != null) {
                            jLJJIJIL = (int) iVideoInfoProvider3.LJJIJIL(str2);
                        } else {
                            jLJJIJIL = -1;
                        }
                        c20089913cM.LIZ.LJIIL = jLJJIJIL;
                        if (iVideoInfoProvider3 != null) {
                            iLJJ = iVideoInfoProvider3.LJJ(str2);
                        } else {
                            iLJJ = -1;
                        }
                        c20089913cM.LIZ.LJIIJJI = String.valueOf(iLJJ);
                        String networkTypeDetail = C20059413Tx.LIZIZ().getNetworkTypeDetail(C20059413Tx.LIZ.getApplicationContext());
                        C20075513a2 c20075513a22 = c20089913cM.LIZ;
                        c20075513a22.LJI = networkTypeDetail;
                        c20075513a22.LIZ(Integer.valueOf(playerEvent2.LJIILJJIL), "model_type");
                        if (BusinessType.DEFAULT == type || BusinessType.D_FEED == type) {
                            C20075513a2 c20075513a23 = c20089913cM.LIZ;
                            c20075513a23.LJIIIZ = i5;
                            if (i5 > 0) {
                                i3 = 1;
                            } else {
                                i3 = 0;
                            }
                            c20075513a23.LJII = i3;
                        }
                        if (interfaceC1689710txm != null) {
                            c20075513a22.LIZ(interfaceC1689710txm.LJJIJIIJI(), "play_type");
                            c20075513a22.LIZIZ(interfaceC1689710txm.onReportPreparePlay(str2));
                        }
                        c20075513a22.LIZIZ(map2);
                        c20075513a22.LIZIZ(playerEvent2.LJIIL);
                        if (playerEvent2.LJIIJ == 2 && playerEvent2.LJIIJJI != 1) {
                            i4 = 1;
                        } else {
                            i4 = 0;
                        }
                        c20075513a22.LIZ(l, "request_t");
                        c20075513a22.LIZ(Integer.valueOf(i4), "is_prerender");
                        c20075513a22.LIZ(Integer.valueOf(i5), "pre_cache_size");
                        String strLJIJJ = "unknown";
                        if (simVideoUrlModel != null && iVideoInfoProvider3 != null) {
                            strLJIJJ = iVideoInfoProvider3.LJIJJ(str2);
                        }
                        c20075513a22.LIZ(strLJIJJ, "format");
                        return c20075513a22;
                    }
                });
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, final PlayerFirstFrameEvent playerFirstFrameEvent) {
        Boolean bool;
        long jLongValue;
        SimVideoExtra simVideoExtra;
        boolean z;
        Long l;
        if (LIZ() && !TextUtils.isEmpty(str) && this.g.containsKey(str) && (bool = this.g.get(str)) != null && bool.booleanValue()) {
            if (LIZJ().LIZJ() || playerFirstFrameEvent.isPlayerSdkEventTrackingEnabled()) {
                if (!TextUtils.isEmpty(str) && this.d.containsKey(str) && (l = this.d.get(str)) != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = -1;
                }
                final InterfaceC1689710txm interfaceC1689710txmLIZJ = LIZJ();
                final C13Z9 c13z9LIZIZ = LIZIZ();
                final ISimPlayer.IVideoInfoProvider iVideoInfoProvider = this.b;
                final int i = (int) jLongValue;
                final HashMap<String, Object> map = this.c;
                final String id = playerFirstFrameEvent.getId();
                LimitSizeLinkedHashMap<String, Long> limitSizeLinkedHashMap = C13W2.LIZ;
                Long lValueOf = limitSizeLinkedHashMap.get(id);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(System.currentTimeMillis());
                    limitSizeLinkedHashMap.put(id, lValueOf);
                }
                C13W2.LIZLLL.put(id, Boolean.TRUE);
                C13W2.LJ.put(id, 2);
                final int iLJIIIZ = C13W2.LJIIIZ(iVideoInfoProvider, id);
                final int iLIZJ = C13W2.LIZJ(iVideoInfoProvider, id);
                if (!PlayerSettingCenter.getRemoveRedundantParameters()) {
                    C20059413Tx.LIZLLL.execute(new RunnableC20122313ha(true));
                }
                final BusinessType businessTypeLIZ = C13W2.LIZ(interfaceC1689710txmLIZJ);
                final SimVideoUrlModel simVideoUrlModelLJII = C13W2.LJII(iVideoInfoProvider, id);
                SessionManager sessionManager = SessionManager.LJJIIZ;
                synchronized (sessionManager) {
                    if (!TextUtils.isEmpty(id)) {
                        simVideoExtra = sessionManager.LJIIIIZZ.get(id);
                    } else {
                        simVideoExtra = null;
                    }
                }
                final long jCurrentTimeMillis = System.currentTimeMillis();
                final SimVideoExtra simVideoExtra2 = simVideoExtra;
                final Long l2 = lValueOf;
                Callable<C13Z5> callable = new Callable() { // from class: X.13Z3
                    /* JADX WARN: Removed duplicated region for block: B:127:0x0300  */
                    /* JADX WARN: Removed duplicated region for block: B:146:0x043b  */
                    /* JADX WARN: Removed duplicated region for block: B:149:0x0443  */
                    /* JADX WARN: Removed duplicated region for block: B:152:0x0452  */
                    /* JADX WARN: Removed duplicated region for block: B:155:0x0479  */
                    /* JADX WARN: Removed duplicated region for block: B:175:0x04d1  */
                    /* JADX WARN: Removed duplicated region for block: B:177:0x04ef  */
                    /* JADX WARN: Removed duplicated region for block: B:180:0x0503  */
                    /* JADX WARN: Removed duplicated region for block: B:195:0x055f  */
                    /* JADX WARN: Removed duplicated region for block: B:223:0x05f0  */
                    /* JADX WARN: Removed duplicated region for block: B:234:0x063c A[LOOP:1: B:232:0x0636->B:234:0x063c, LOOP_END] */
                    /* JADX WARN: Removed duplicated region for block: B:237:0x0650  */
                    /* JADX WARN: Removed duplicated region for block: B:238:0x0654  */
                    /* JADX WARN: Removed duplicated region for block: B:239:0x0658  */
                    /* JADX WARN: Removed duplicated region for block: B:240:0x065c  */
                    /* JADX WARN: Removed duplicated region for block: B:241:0x065f  */
                    /* JADX WARN: Removed duplicated region for block: B:242:0x0663  */
                    /* JADX WARN: Removed duplicated region for block: B:243:0x0666  */
                    /* JADX WARN: Removed duplicated region for block: B:244:0x0669  */
                    /* JADX WARN: Removed duplicated region for block: B:245:0x066c  */
                    /* JADX WARN: Removed duplicated region for block: B:246:0x066f  */
                    /* JADX WARN: Removed duplicated region for block: B:247:0x0672  */
                    /* JADX WARN: Removed duplicated region for block: B:248:0x0675  */
                    /* JADX WARN: Removed duplicated region for block: B:249:0x0678  */
                    /* JADX WARN: Removed duplicated region for block: B:250:0x067c  */
                    /* JADX WARN: Removed duplicated region for block: B:251:0x067f  */
                    /* JADX WARN: Removed duplicated region for block: B:252:0x0693  */
                    /* JADX WARN: Removed duplicated region for block: B:253:0x0696  */
                    /* JADX WARN: Removed duplicated region for block: B:254:0x0699  */
                    /* JADX WARN: Removed duplicated region for block: B:255:0x069d  */
                    /* JADX WARN: Removed duplicated region for block: B:256:0x06a1  */
                    /* JADX WARN: Removed duplicated region for block: B:269:0x06e4  */
                    /* JADX WARN: Removed duplicated region for block: B:282:0x0727  */
                    /* JADX WARN: Removed duplicated region for block: B:301:0x0778 A[PHI: r14 r22
                      0x0778: PHI (r14v1 java.lang.String) = 
                      (r14v5 java.lang.String)
                      (r14v5 java.lang.String)
                      (r14v5 java.lang.String)
                      (r14v5 java.lang.String)
                      (r14v6 java.lang.String)
                     binds: [B:36:0x00e2, B:300:0x0777, B:298:0x076f, B:40:0x00f4, B:34:0x00d8] A[DONT_GENERATE, DONT_INLINE]
                      0x0778: PHI (r22v1 com.ss.android.ugc.playerkit.model.MetaInfo) = 
                      (r22v5 com.ss.android.ugc.playerkit.model.MetaInfo)
                      (r22v5 com.ss.android.ugc.playerkit.model.MetaInfo)
                      (r22v5 com.ss.android.ugc.playerkit.model.MetaInfo)
                      (r22v5 com.ss.android.ugc.playerkit.model.MetaInfo)
                      (r22v6 com.ss.android.ugc.playerkit.model.MetaInfo)
                     binds: [B:36:0x00e2, B:300:0x0777, B:298:0x076f, B:40:0x00f4, B:34:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:304:0x077d A[PHI: r11 r14 r22
                      0x077d: PHI (r11v1 int) = (r11v0 int), (r11v5 int) binds: [B:302:0x0779, B:42:0x00fa] A[DONT_GENERATE, DONT_INLINE]
                      0x077d: PHI (r14v2 java.lang.String) = (r14v1 java.lang.String), (r14v4 java.lang.String) binds: [B:302:0x0779, B:42:0x00fa] A[DONT_GENERATE, DONT_INLINE]
                      0x077d: PHI (r22v2 com.ss.android.ugc.playerkit.model.MetaInfo) = (r22v1 com.ss.android.ugc.playerkit.model.MetaInfo), (r22v4 com.ss.android.ugc.playerkit.model.MetaInfo) binds: [B:302:0x0779, B:42:0x00fa] A[DONT_GENERATE, DONT_INLINE]] */
                    /* JADX WARN: Removed duplicated region for block: B:37:0x00e4  */
                    /* JADX WARN: Removed duplicated region for block: B:43:0x00fc  */
                    /* JADX WARN: Removed duplicated region for block: B:46:0x010c  */
                    /* JADX WARN: Removed duplicated region for block: B:57:0x017f  */
                    /* JADX WARN: Removed duplicated region for block: B:60:0x0187  */
                    /* JADX WARN: Removed duplicated region for block: B:63:0x018f  */
                    /* JADX WARN: Removed duplicated region for block: B:71:0x01c6  */
                    /* JADX WARN: Removed duplicated region for block: B:74:0x01d3  */
                    /* JADX WARN: Removed duplicated region for block: B:77:0x01ec  */
                    /* JADX WARN: Removed duplicated region for block: B:80:0x01fc  */
                    /* JADX WARN: Removed duplicated region for block: B:83:0x0206  */
                    /* JADX WARN: Removed duplicated region for block: B:86:0x0225  */
                    /* JADX WARN: Removed duplicated region for block: B:93:0x023b  */
                    /* JADX WARN: Removed duplicated region for block: B:96:0x0253  */
                    /* JADX WARN: Removed duplicated region for block: B:99:0x025f  */
                    @Override // java.util.concurrent.Callable
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final java.lang.Object call() {
                        /*
                            Method dump skipped, instructions count: 2079
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C13Z3.call():java.lang.Object");
                    }
                };
                ACallableS0S1401000_40 aCallableS0S1401000_40 = new ACallableS0S1401000_40(iVideoInfoProvider, id, businessTypeLIZ, i, playerFirstFrameEvent, interfaceC1689710txmLIZJ, 0);
                if (interfaceC1689710txmLIZJ.LJIJJ()) {
                    z = true;
                } else {
                    z = false;
                }
                C13UG.LIZ().reportRenderFirstFrame(id, callable, map, aCallableS0S1401000_40, z);
            }
            if (!TextUtils.isEmpty(str)) {
                this.g.put(str, Boolean.FALSE);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onSeekStart(String str, int i, float f) {
        C13UG.LIZ().reportSeekStart(str, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onBuffering(String str, boolean z, PlayerEvent playerEvent) {
        if (LIZ()) {
            if (LIZJ().LJ() || playerEvent.LJI) {
                C13W2.LJIIJ(LIZJ(), LIZIZ(), this.b, str, z, playerEvent, true, this.c);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onDecoderBuffering(String str, boolean z, PlayerEvent playerEvent) {
        if (LIZ()) {
            if (LIZJ().LJ() || playerEvent.LJI) {
                C13W2.LJIIJ(LIZJ(), LIZIZ(), this.b, str, z, playerEvent, false, this.c);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError, PlayerEvent playerEvent) {
        if (LIZ()) {
            if (LIZJ().LJJIII() || playerEvent.LJI) {
                C13W2.LJIIJJI(LIZJ(), LIZIZ(), this.b, mediaError, str, playerEvent, this.c);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRetryOnError(String str, MediaError mediaError, PlayerEvent playerEvent) {
        if (LIZ()) {
            if ((LIZJ().LJJIII() || playerEvent.LJI) && PlayerSettingCenter.isReportRetryError().booleanValue()) {
                playerEvent.LIZ(PushMessageHelper.ERROR_TYPE, "before_retry");
                C13W2.LJIIJJI(LIZJ(), LIZIZ(), this.b, mediaError, str, playerEvent, this.c);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d8  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de A[PHI: r15
      0x00de: PHI (r15v1 int) = (r15v0 int), (r15v3 int), (r15v3 int) binds: [B:47:0x00db, B:33:0x0086, B:35:0x008e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1  */
    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPlayStop(java.lang.String r23, final org.json.JSONObject r24, final com.ss.android.ugc.playerkit.model.PlayerEvent r25) {
        /*
            r22 = this;
            r0 = r22
            boolean r1 = r0.LIZ()
            if (r1 == 0) goto Ld7
            r9 = r23
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            r5 = 0
            if (r1 != 0) goto Ld7
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Boolean> r1 = r0.f
            boolean r1 = r1.containsKey(r9)
            if (r1 == 0) goto Ld7
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Boolean> r1 = r0.f
            java.lang.Object r1 = r1.get(r9)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto Ld7
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto Ld7
            X.0txm r1 = r0.LIZJ()
            boolean r1 = r1.LJJIIJZLJL()
            r2 = r25
            if (r1 != 0) goto L39
            boolean r1 = r2.LJI
            if (r1 == 0) goto Lc8
        L39:
            X.0txm r18 = r0.LIZJ()
            X.13Z9 r12 = r0.LIZIZ()
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IVideoInfoProvider r8 = r0.b
            java.util.HashMap<java.lang.String, java.lang.Object> r1 = r0.c
            boolean r3 = android.text.TextUtils.isEmpty(r9)
            if (r3 != 0) goto Le1
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Boolean> r4 = X.C13W2.LIZLLL
            boolean r3 = r4.containsKey(r9)
            if (r3 == 0) goto Le1
            java.lang.Object r3 = r4.get(r9)
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            if (r3 == 0) goto Le1
            boolean r3 = r3.booleanValue()
            if (r3 == 0) goto Le1
            r11 = 1
        L62:
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Long> r3 = X.C13W2.LIZ
            java.lang.Object r14 = r3.get(r9)
            java.lang.Long r14 = (java.lang.Long) r14
            if (r9 == 0) goto Lda
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Integer> r4 = X.C13W2.LIZIZ
            boolean r3 = r4.containsKey(r9)
            if (r3 == 0) goto Lda
            java.lang.Object r3 = r4.get(r9)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto Lda
            int r15 = r3.intValue()
        L80:
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Integer> r4 = X.C13W2.LIZJ
            boolean r3 = r4.containsKey(r9)
            if (r3 == 0) goto Lde
            java.lang.Object r3 = r4.get(r9)
            java.lang.Integer r3 = (java.lang.Integer) r3
            if (r3 == 0) goto Lde
            int r16 = r3.intValue()
        L94:
            com.ss.android.ugc.playerkit.config.BusinessType r10 = X.C13W2.LIZ(r18)
            com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel r13 = X.C13W2.LJII(r8, r9)
            long r20 = java.lang.System.currentTimeMillis()
            X.13ZM r6 = new X.13ZM
            r10 = r10
            r7 = r24
            r19 = r1
            r17 = r2
            r6.<init>()
            Y.ACallableS33S1200000_40 r7 = new Y.ACallableS33S1200000_40
            r12 = 4
            r8 = r8
            r9 = r9
            r11 = r18
            r7.<init>(r8, r9, r10, r11, r12)
            boolean r2 = r18.LJIJJ()
            if (r2 == 0) goto Ld8
            r13 = 1
        Lbd:
            com.ss.android.ugc.aweme.simreporter.service.IPlayerEventReportService r8 = X.C13UG.LIZ()
            r9 = r9
            r10 = r6
            r11 = r1
            r12 = r7
            r8.reportVideoStop(r9, r10, r11, r12, r13)
        Lc8:
            boolean r1 = android.text.TextUtils.isEmpty(r9)
            if (r1 != 0) goto Ld7
            com.ss.android.ugc.aweme.player.sdk.util.LimitSizeLinkedHashMap<java.lang.String, java.lang.Boolean> r1 = r0.f
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r5)
            r1.put(r9, r0)
        Ld7:
            return
        Ld8:
            r13 = 0
            goto Lbd
        Lda:
            r15 = 0
            if (r9 == 0) goto Lde
            goto L80
        Lde:
            r16 = 0
            goto L94
        Le1:
            r11 = 0
            goto L62
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20111913fu.onPlayStop(java.lang.String, org.json.JSONObject, com.ss.android.ugc.playerkit.model.PlayerEvent):void");
    }
}
