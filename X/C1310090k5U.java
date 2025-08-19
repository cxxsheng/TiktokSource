package X;

import Y.AObjectS165S0100000_28;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MediatorLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVM;
import com.ss.android.ugc.aweme.teen.commonfeed.api.action.TeenFeedStatusVMKt;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParams;
import com.ss.android.ugc.aweme.teen.commonfeed.api.mob.MobParamsKt;
import com.ss.android.ugc.aweme.teen.search.general.TeenSearchGeneralViewModel;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0k5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1310090k5U implements ByteXGenericLifecycleObserver {
    public final Fragment a;
    public final Lazy b;
    public final Lazy c;
    public final Lazy d;
    public final Lazy e;
    public final List<String> f;
    public MobParams g;
    public MobParams h;
    public long i;
    public long j;
    public final HashMap<String, Boolean> k;
    public final HashMap<String, Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public final AObjectS165S0100000_28 f3148m;
    public final C1311560k7r n;
    public Aweme o;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    public final TeenSearchGeneralViewModel LIZJ() {
        return (TeenSearchGeneralViewModel) this.c.getValue();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        MediatorLiveData mediatorLiveData;
        TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = LIZJ();
        if (teenSearchGeneralViewModelLIZJ != null && (mediatorLiveData = teenSearchGeneralViewModelLIZJ.h) != null) {
            mediatorLiveData.observeForever(this.f3148m);
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        MediatorLiveData mediatorLiveData;
        TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = LIZJ();
        if (teenSearchGeneralViewModelLIZJ != null && (mediatorLiveData = teenSearchGeneralViewModelLIZJ.h) != null) {
            mediatorLiveData.removeObserver(this.f3148m);
        }
    }

    public final void LIZ(Aweme aweme) {
        if (this.i == 0) {
            return;
        }
        this.j = SystemClock.elapsedRealtime() - this.i;
        this.i = 0L;
        MobParams mobParams = this.h;
        if (mobParams != null) {
            LIZLLL(aweme, mobParams);
        }
        MobParams empty_mob_params = this.h;
        if (empty_mob_params == null) {
            empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
        }
        C1309090k3s.LJII(aweme, empty_mob_params, this.j, null, null, "0", 24);
    }

    /* JADX WARN: Type inference failed for: r0v15, types: [X.0k7r] */
    public C1310090k5U(TeenAmeBaseFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = fragment;
        this.b = UiExtKt.LJJI(new ALambdaS858S0100000_27(this, 232));
        this.c = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 231));
        this.d = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 953));
        this.e = UiExtKt.LJJI(new ALambdaS859S0100000_28(this, 954));
        this.f = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"enter_from", "previous_page"});
        this.k = new HashMap<>();
        this.l = new HashMap<>();
        this.f3148m = new AObjectS165S0100000_28(this, 234);
        this.n = new OnUIPlayListener() { // from class: X.0k7r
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
            public final void onPlayCompleted(String str) {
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
            public final void onPreparePlay(String str) {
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

            {
                this.a.a.getLifecycle().addObserver(this.a);
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayPrepare(String str) {
                if (str != null) {
                    this.a.k.put(str, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayCompletedFirstTime(String str) {
                Aweme awemeLIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayCompletedFirstTime ");
                sb.append(str);
                C1310040k5P.LIZ("GeneralSearchPlayerMobHelper", StringBuilderCache.release(sb));
                TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = this.a.LIZJ();
                if (teenSearchGeneralViewModelLIZJ != null && (awemeLIZIZ = this.a.LIZIZ(teenSearchGeneralViewModelLIZJ, str)) != null) {
                    C1310090k5U c1310090k5U = this.a;
                    MobParams mobParams = c1310090k5U.h;
                    if (mobParams != null) {
                        c1310090k5U.LIZLLL(awemeLIZIZ, mobParams);
                    }
                    MobParams empty_mob_params = c1310090k5U.h;
                    if (empty_mob_params == null) {
                        empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
                    }
                    C1309090k3s.LIZLLL(awemeLIZIZ, empty_mob_params, null, null, "0", 12);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlaying(String str) {
                C1310040k5P.LIZ("GeneralSearchPlayerMobHelper", "onPlaying invoke");
                C1310090k5U c1310090k5U = this.a;
                if (c1310090k5U.i == 0) {
                    c1310090k5U.i = SystemClock.elapsedRealtime();
                }
                if (str != null) {
                    this.a.l.put(str, Boolean.TRUE);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onResumePlay(String str) {
                Aweme awemeLIZIZ;
                TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = this.a.LIZJ();
                if (teenSearchGeneralViewModelLIZJ != null && (awemeLIZIZ = this.a.LIZIZ(teenSearchGeneralViewModelLIZJ, str)) != null) {
                    C1310090k5U c1310090k5U = this.a;
                    MobParams empty_mob_params = c1310090k5U.h;
                    if (empty_mob_params == null) {
                        empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
                    }
                    C1309090k3s.LJFF(awemeLIZIZ, empty_mob_params, TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) c1310090k5U.d.getValue()));
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPausePlay(String str) {
                TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ;
                Aweme awemeLIZIZ;
                if (str != null) {
                    C1310090k5U c1310090k5U = this.a;
                    Boolean bool = c1310090k5U.l.get(str);
                    c1310090k5U.l.put(str, Boolean.FALSE);
                    if (bool != null && bool.booleanValue() && (teenSearchGeneralViewModelLIZJ = this.a.LIZJ()) != null && (awemeLIZIZ = this.a.LIZIZ(teenSearchGeneralViewModelLIZJ, str)) != null) {
                        C1310090k5U c1310090k5U2 = this.a;
                        c1310090k5U2.LIZ(awemeLIZIZ);
                        MobParams mobParams = c1310090k5U2.h;
                        if (mobParams != null) {
                            c1310090k5U2.LIZLLL(awemeLIZIZ, mobParams);
                        }
                        MobParams empty_mob_params = c1310090k5U2.h;
                        if (empty_mob_params == null) {
                            empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
                        }
                        C1309090k3s.LJ(awemeLIZIZ, empty_mob_params, TeenFeedStatusVMKt.isInCleanMode((TeenFeedStatusVM) c1310090k5U2.d.getValue()), null, null, "0", 24);
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayStop(String str) {
                Aweme awemeLIZIZ;
                if (str != null) {
                    C1310090k5U c1310090k5U = this.a;
                    Boolean bool = c1310090k5U.k.get(str);
                    c1310090k5U.k.put(str, Boolean.FALSE);
                    c1310090k5U.k.remove(str);
                    c1310090k5U.l.remove(str);
                    if (bool != null && bool.booleanValue()) {
                        TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = this.a.LIZJ();
                        if (teenSearchGeneralViewModelLIZJ != null && (awemeLIZIZ = this.a.LIZIZ(teenSearchGeneralViewModelLIZJ, str)) != null) {
                            C1310090k5U c1310090k5U2 = this.a;
                            MobParams mobParams = c1310090k5U2.h;
                            if (mobParams != null) {
                                c1310090k5U2.LIZLLL(awemeLIZIZ, mobParams);
                            }
                            MobParams empty_mob_params = c1310090k5U2.h;
                            if (empty_mob_params == null) {
                                empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
                            }
                            C1309090k3s.LJI(awemeLIZIZ, empty_mob_params, "0", "0", "0");
                        }
                        this.a.o = null;
                    }
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onPlayFailed(String str, MediaError mediaError) {
                Aweme awemeLIZIZ;
                TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = this.a.LIZJ();
                if (teenSearchGeneralViewModelLIZJ != null && (awemeLIZIZ = this.a.LIZIZ(teenSearchGeneralViewModelLIZJ, str)) != null) {
                    this.a.LIZ(awemeLIZIZ);
                }
            }

            @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
            public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
                Aweme awemeLIZIZ;
                TeenSearchGeneralViewModel teenSearchGeneralViewModelLIZJ = this.a.LIZJ();
                if (teenSearchGeneralViewModelLIZJ != null && (awemeLIZIZ = this.a.LIZIZ(teenSearchGeneralViewModelLIZJ, str)) != null) {
                    C1310090k5U c1310090k5U = this.a;
                    MobParams mobParams = c1310090k5U.g;
                    if (mobParams != null) {
                        c1310090k5U.LIZLLL(awemeLIZIZ, mobParams);
                    }
                    MobParams empty_mob_params = c1310090k5U.g;
                    if (empty_mob_params == null) {
                        empty_mob_params = MobParamsKt.getEMPTY_MOB_PARAMS();
                    }
                    C1309090k3s.LIZJ(awemeLIZIZ, empty_mob_params, null, null, "0", 12);
                }
            }
        };
    }

    public final Aweme LIZIZ(TeenSearchGeneralViewModel teenSearchGeneralViewModel, String str) {
        Aweme aweme = this.o;
        if (aweme != null && C1309370k4K.LIZJ(aweme, str)) {
            return this.o;
        }
        int i = 0;
        for (Object obj : teenSearchGeneralViewModel.Zk1()) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            List<Aweme> listLIZ = C1307310k10.LIZ((InterfaceC1310030k5O) obj);
            if (listLIZ != null) {
                int i3 = 0;
                for (Object obj2 : listLIZ) {
                    int i4 = i3 + 1;
                    if (i3 < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    Aweme aweme2 = (Aweme) obj2;
                    if (C1309370k4K.LIZJ(aweme2, str)) {
                        this.o = aweme2;
                        return aweme2;
                    }
                    i3 = i4;
                }
            }
            i = i2;
        }
        return null;
    }

    public final void LIZLLL(Aweme aweme, MobParams mobParams) {
        HashMap<String, String> extraMob = mobParams.getExtraMob();
        if (extraMob != null) {
            String strLIZ = C1309370k4K.LIZ(aweme, "search_keyword");
            if (strLIZ != null) {
                extraMob.put("search_keyword", strLIZ);
            }
            String strLIZ2 = C1309370k4K.LIZ(aweme, "search_method");
            if (strLIZ2 != null) {
                extraMob.put("search_method", strLIZ2);
            }
            String strLIZ3 = C1309370k4K.LIZ(aweme, "search_attach_info");
            if (strLIZ3 != null) {
                extraMob.put("search_attach_info", strLIZ3);
            }
            extraMob.put("search_id", aweme.getRequestId());
            extraMob.put("request_id", aweme.getRequestId());
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            extraMob.put("search_result_id", aid);
            extraMob.put("speed_mode", String.valueOf(C2272108oW.LIZ((InterfaceC1308480k2t) this.e.getValue())));
        }
    }
}
