package X;

import Y.AObjectS149S0100000_9;
import Y.AObjectS165S0100000_28;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.byted.mgl.merge.local.BuildConfig;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.teen.TeenLaunchMobOpt;
import com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment;
import com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSession;
import com.ss.android.ugc.aweme.teen.launch.TeenLaunchSessionManager;
import com.ss.android.ugc.aweme.teen.launch.util.TeenLaunchTaskUtils;
import com.ss.android.ugc.aweme.teen.profile.api.ITeenProfileService;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS326S0000000_28;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONObject;

/* renamed from: X.0jyu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1306010jyu extends TeenAmeBaseFragment implements ITeenFeedFragment, InterfaceC1306040jyx, InterfaceC1314900kDF, InterfaceC1304910jx8 {
    public String h;
    public boolean j;
    public String k;

    /* renamed from: m, reason: collision with root package name */
    public int f3143m;
    public boolean g = true;
    public final C1306030jyw l = new InterfaceC1305120jxT() { // from class: X.0jyw
        @Override // X.InterfaceC1305120jxT
        public final void S2(boolean z) {
            if (z) {
                AbstractC1306010jyu abstractC1306010jyu = this.a;
                if (abstractC1306010jyu.g) {
                    abstractC1306010jyu.g = false;
                    abstractC1306010jyu.JV();
                }
                this.a.handlePageResume(false);
                return;
            }
            this.a.handlePagePause(false);
        }
    };
    public final C943550aYI n = new OnUIPlayListener() { // from class: X.0aYI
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

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onPlayFailed(String str, MediaError mediaError) {
            OnUIPlayListener.CC.$default$onPlayFailed(this, str, mediaError);
            String strEV = this.a.EV();
            if (strEV == null) {
                return;
            }
            String strEV2 = this.a.EV();
            if (strEV2 != null) {
                C1311260k7N.LIZLLL(strEV2, "video_play_duration");
            }
            this.a.zV(2, strEV, "play fail");
            this.a.CV("play_video_failed", false);
            C1239470iFa.LIZIZ();
        }

        @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
        public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
            OnUIPlayListener.CC.$default$onRenderFirstFrame(this, str, playerFirstFrameEvent);
            String strEV = this.a.EV();
            if (strEV != null) {
                C1311260k7N.LIZLLL(strEV, "video_play_duration");
            }
            AbstractC1306010jyu abstractC1306010jyu = this.a;
            String strEV2 = abstractC1306010jyu.EV();
            if (strEV2 != null) {
                C1311260k7N.LIZJ(strEV2);
                abstractC1306010jyu.BV(strEV2);
            }
            this.a.CV("", true);
            C1239470iFa.LIZIZ();
        }
    };

    public abstract String FV();

    public abstract TeenBaseFeedPanel HV();

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/teen/commonfeed/quick/fragment/TeenBaseFeedFragment";
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "TeenBaseFeedFragment";
    }

    @Override // X.InterfaceC1314900kDF
    public final void onTimeLockStop(int i) {
    }

    public void JV() {
        IV();
    }

    public final void KV() {
        String strEV = EV();
        if (strEV == null) {
            return;
        }
        C1311260k7N.LJ(strEV, "feed_api_duration");
    }

    @Override // X.InterfaceC1306040jyx
    public final void onStartPlay() {
        String strEV = EV();
        if (strEV != null) {
            C1311260k7N.LJ(strEV, "video_play_duration");
        }
    }

    @Override // X.InterfaceC1304910jx8
    public final void rF() {
        String strEV = EV();
        if (strEV == null) {
            return;
        }
        AV(10003, strEV, "profile pop up");
    }

    public final void IV() {
        if (C20058113Tk.LJIIIZ()) {
            C13J7.LIZ().LJJJJLI(GV());
        }
    }

    public final String EV() {
        if (!this.j && StringUtilsKt.isNonNullOrEmpty(this.h)) {
            String str = this.h;
            Intrinsics.checkNotNull(str);
            return str;
        }
        if (StringUtilsKt.isNonNullOrEmpty(this.k)) {
            String str2 = this.k;
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        return null;
    }

    public final String GV() {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("scene_teen_");
        sb2.append(FV());
        sb2.append('_');
        sb2.append(getClass().getSimpleName());
        sb.append(StringBuilderCache.release(sb2));
        sb.append('_');
        sb.append(hashCode());
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        InterfaceC1308480k2t interfaceC1308480k2t;
        super.onDestroy();
        C1305840jyd c1305840jydDp = Dp();
        if (c1305840jydDp != null && (interfaceC1308480k2t = c1305840jydDp.a) != null) {
            interfaceC1308480k2t.LJIIL(this.n);
        }
        C1314760kD1.LIZIZ.LIZ(this);
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.LJII(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        List<InterfaceC1305120jxT> list;
        super.onDestroyView();
        if (C20058113Tk.LJIIIZ()) {
            C13J7.LIZ().LJJJJJL(GV());
        }
        C1306030jyw c1306030jyw = this.l;
        if (c1306030jyw != null && (list = this.f) != null) {
            ((ArrayList) list).remove(c1306030jyw);
        }
        HV().onDestroyView();
    }

    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment
    public void handlePageResume(boolean z) {
        HV().handlePageResume(z);
    }

    public final void BV(String str) {
        if (Intrinsics.areEqual(str, this.h)) {
            this.j = true;
            this.h = null;
        }
        if (Intrinsics.areEqual(str, this.k)) {
            this.k = null;
        }
    }

    @Override // X.InterfaceC1314900kDF
    public final void onTimeLockStart(int i) {
        String strEV = EV();
        if (strEV == null) {
            return;
        }
        if (i != 0) {
            if (i == 1) {
                AV(BuildConfig.VERSION_CODE, strEV, "curfew");
                return;
            }
            return;
        }
        AV(10001, strEV, "time_limit");
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, X.InterfaceC1305120jxT
    public final void S2(boolean z) {
        super.S2(z);
        if (z) {
            if (getUserVisibleHint()) {
                IV();
            }
        } else {
            String strEV = EV();
            if (strEV == null) {
                return;
            }
            AV(10000, strEV, "page invisible");
            this.h = null;
            this.k = null;
        }
    }

    @Override // com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.ss.android.ugc.common.component.fragment.ComponentFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        String string;
        super.onCreate(bundle);
        C1314760kD1.LIZIZ.LJFF(this);
        ITeenProfileService iTeenProfileService = (ITeenProfileService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(ITeenProfileService.class));
        if (iTeenProfileService != null) {
            iTeenProfileService.LJI(this);
        }
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("enter_quality_session_id")) == null) {
            string = "";
        }
        this.h = string;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0080 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00a9  */
    @Override // com.ss.android.ugc.aweme.teen.commonfeed.api.interfaces.ITeenFeedFragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void handlePagePause(boolean r8) {
        /*
            r7 = this;
            com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedPanel r3 = r7.HV()
            kotlin.Lazy r0 = r3.e
            java.lang.Object r0 = r0.getValue()
            X.0Ugk r0 = (X.C782950Ugk) r0
            r4 = 0
            if (r0 == 0) goto L83
            androidx.lifecycle.MutableLiveData<java.lang.Boolean> r0 = r0.a
            if (r0 == 0) goto L83
            java.lang.Object r0 = r0.getValue()
            r1 = 1
            r6 = 0
            if (r0 == 0) goto L83
            com.ss.android.ugc.aweme.teen.commonfeed.quick.viewmodel.TeenSharedVideoStateVM r0 = r3.LLIIJLIL()
            if (r0 == 0) goto L83
            boolean r0 = r0.c
            if (r0 != r1) goto L83
            X.0jyt r0 = r3.LLIIIL()
            if (r0 == 0) goto L7a
            com.ss.android.ugc.aweme.feed.model.Aweme r5 = r0.getAweme()
            if (r5 == 0) goto L7a
            X.0jyd r0 = r3.LLIILZL()
            if (r0 == 0) goto L81
            X.0k2t r0 = r0.a
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer r0 = r0.LLIIJLIL()
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.video.simplayer.ISimPlayer$IPlayState r0 = r0.getPlayState()
            if (r0 == 0) goto L81
            boolean r0 = r0.isPaused()
            if (r0 != r1) goto L81
            X.0jyt r2 = r3.LLIIIL()
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder
            if (r0 == 0) goto L81
            com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder r2 = (com.ss.android.ugc.aweme.teen.commonfeed.core.TeenBaseFeedViewHolder) r2
            if (r2 == 0) goto L81
            android.graphics.Bitmap r1 = r2.o
            if (r1 != 0) goto L63
            android.widget.FrameLayout r0 = r2.j
            android.graphics.Bitmap r1 = X.C1310410k60.LIZIZ(r0)
        L63:
            X.0jyd r0 = r3.LLIILZL()
            if (r0 == 0) goto L6b
            X.0k2t r4 = r0.a
        L6b:
            X.0k59 r0 = X.C1310410k60.LIZ(r4, r5, r6, r1)
            X.C1305870jyg.LIZIZ = r0
        L71:
            X.0jyt r0 = r3.LLIIIL()
            if (r0 == 0) goto L7a
            r0.LIZLLL()
        L7a:
            java.lang.String r2 = r7.EV()
            if (r2 != 0) goto La9
            return
        L81:
            r1 = r4
            goto L63
        L83:
            X.0k59 r0 = X.C1305870jyg.LIZIZ
            if (r0 == 0) goto La7
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r0.LIZIZ
        L89:
            X.0jyt r0 = r3.LLIIIL()
            if (r0 == 0) goto L93
            com.ss.android.ugc.aweme.feed.model.Aweme r4 = r0.getAweme()
        L93:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
            if (r0 != 0) goto L71
            X.0jyd r0 = r3.LLIILZL()
            if (r0 == 0) goto L71
            X.0k2t r0 = r0.a
            if (r0 == 0) goto L71
            r0.pause()
            goto L71
        La7:
            r1 = r4
            goto L89
        La9:
            r1 = 10000(0x2710, float:1.4013E-41)
            java.lang.String r0 = "page pause"
            r7.AV(r1, r2, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1306010jyu.handlePagePause(boolean):void");
    }

    public final void CV(String str, boolean z) {
        FragmentActivity activity = getActivity();
        if (activity != null) {
            long j = C1300120jpP.LIZ(activity).f;
            TeenLaunchSessionManager.LIZ.getClass();
            TeenLaunchSession teenLaunchSessionLIZLLL = TeenLaunchSessionManager.LIZLLL(j);
            if (teenLaunchSessionLIZLLL == null) {
                return;
            }
            Object objLIZIZ = teenLaunchSessionLIZLLL.LIZIZ();
            if (!(objLIZIZ instanceof String)) {
                objLIZIZ = null;
            }
            if (!TeenLaunchMobOpt.INSTANCE.isDisable() && objLIZIZ != null && !Intrinsics.areEqual(objLIZIZ, "recommend_feed")) {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", objLIZIZ);
                teenLaunchSessionLIZLLL.LIZ("result", Boolean.FALSE);
                teenLaunchSessionLIZLLL.LIZ(PushMessageHelper.ERROR_TYPE, "启动过程首页 Tab 发生了切换");
            } else {
                teenLaunchSessionLIZLLL.LIZ("recommend_type", "recommend_feed");
                teenLaunchSessionLIZLLL.LIZ("result", Boolean.valueOf(z));
                if (!z) {
                    teenLaunchSessionLIZLLL.LIZ(PushMessageHelper.ERROR_TYPE, str);
                }
                teenLaunchSessionLIZLLL.LJI.put("key_video_first_frame_point", Long.valueOf(System.currentTimeMillis()));
            }
            TeenLaunchSessionManager.LIZJ(j);
        }
    }

    @Override // com.ss.android.ugc.aweme.teen.common.base.TeenAmeBaseFragment, com.ss.android.ugc.aweme.base.fragment.AmeBaseFragment, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        MutableLiveData<List<Aweme>> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Integer> mutableLiveData3;
        InterfaceC1308480k2t interfaceC1308480k2t;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.g = true;
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS859S0100000_28(this, 744), AFLambdaS326S0000000_28.get$arr$(560));
        uV(this.l);
        C1305840jyd c1305840jydDp = Dp();
        if (c1305840jydDp != null && (interfaceC1308480k2t = c1305840jydDp.a) != null) {
            interfaceC1308480k2t.LIZ(this.n);
        }
        C1304650jwi feedVM = getFeedVM();
        if (feedVM != null && (mutableLiveData3 = feedVM.d) != null) {
            mutableLiveData3.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 143));
        }
        C1304650jwi feedVM2 = getFeedVM();
        if (feedVM2 != null && (mutableLiveData2 = feedVM2.e) != null) {
            mutableLiveData2.observe(getViewLifecycleOwner(), new AObjectS165S0100000_28(this, 144));
        }
        C1304650jwi feedVM3 = getFeedVM();
        if (feedVM3 != null && (mutableLiveData = feedVM3.a) != null) {
            mutableLiveData.observe(getViewLifecycleOwner(), new AObjectS149S0100000_9(this, 23));
        }
        TeenLaunchTaskUtils.LIZIZ(new ALambdaS835S0100000_4(this, 673), AFLambdaS326S0000000_28.get$arr$(561));
    }

    public final void AV(int i, String str, String str2) {
        C1311260k7N.LIZIZ(Integer.valueOf(i), str, str2);
        BV(str);
    }

    public final void zV(Integer num, String sessionId, String str) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        C1311260k7N.LIZ(num, sessionId, str);
        BV(sessionId);
    }
}
