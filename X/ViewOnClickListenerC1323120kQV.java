package X;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.SurfaceTexture;
import android.view.MotionEvent;
import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import com.ss.android.ugc.aweme.player.sdk.model.IResolution;
import com.ss.android.ugc.aweme.player.sdk.model.ManualResolution;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.playerkit.model.BarrageMaskData;
import com.ss.android.ugc.playerkit.model.MediaError;
import com.ss.android.ugc.playerkit.model.PlayerEvent;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0kQV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewOnClickListenerC1323120kQV extends FrameLayout implements IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView, InterfaceC20176913qO, OnUIPlayListener, View.OnClickListener {
    public static final /* synthetic */ int n = 0;
    public Aweme a;
    public int b;
    public int c;
    public long d;
    public IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback e;
    public final C1323190kQc f;
    public final ViewGroup g;
    public final ViewGroup h;
    public C20073713Zk i;
    public C1323180kQb j;
    public long k;
    public String l;

    /* renamed from: m, reason: collision with root package name */
    public String f3170m;

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public final View asView() {
        return this;
    }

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

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed() {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceDestroyed(InterfaceC20093313cu interfaceC20093313cu, Surface surface) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureSizeChanged(int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureSizeChanged(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceTextureUpdated(InterfaceC20093313cu interfaceC20093313cu, SurfaceTexture surfaceTexture) {
    }

    @Override // X.InterfaceC20176913qO
    public final /* synthetic */ void onSurfaceTextureUpdated(SurfaceTexture surfaceTexture) {
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoBitrateChanged(String str, IResolution iResolution, int i) {
        OnUIPlayListener.CC.$default$onVideoBitrateChanged(this, str, iResolution, i);
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final /* synthetic */ void onVideoSizeChanged(String str, int i, int i2) {
        OnUIPlayListener.CC.$default$onVideoSizeChanged(this, str, i, i2);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public final void stopVideoPlayer() {
        C20073713Zk c20073713Zk = this.i;
        if (c20073713Zk != null) {
            c20073713Zk.stopPlay();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public final void releaseVideoPlayer() {
        C20073713Zk c20073713Zk = this.i;
        if (c20073713Zk != null) {
            c20073713Zk.release();
        }
        this.i = null;
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public final void pauseVideoPlayer() {
        this.l = "pause_action";
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            C2193408bp.LIZIZ(viewGroup);
        }
        C20073713Zk c20073713Zk = this.i;
        if (c20073713Zk != null) {
            c20073713Zk.LJIJI(false);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public final void resumeVideoPlayer() {
        C20073713Zk c20073713Zk = this.i;
        if (c20073713Zk != null && c20073713Zk.isPlaying()) {
            return;
        }
        this.f3170m = "resume_action";
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            C2193408bp.LIZ(viewGroup);
        }
        C20073713Zk c20073713Zk2 = this.i;
        if (c20073713Zk2 != null) {
            c20073713Zk2.resumePlay();
        }
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public void setCallback(IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback) {
        this.e = awemeVideoPlayFragmentCallback;
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            LIZIZ(viewGroup);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlaying(String str) {
        this.k = System.currentTimeMillis();
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            C2193408bp.LIZ(viewGroup);
        }
    }

    public final void LIZIZ(View view) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            marginLayoutParams.width = this.b;
            marginLayoutParams.height = this.c;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
        }
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1323120kQV.class.getName());
            LIZ(this, view);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayCompletedFirstTime(String str) {
        String aid;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.e;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.a;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            awemeVideoPlayFragmentCallback.onPlayCompletedFirstTime(aid);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onResumePlay(String str) {
        String aid;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.e;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.a;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            awemeVideoPlayFragmentCallback.onResumePlay(aid, this.f3170m);
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            C2193408bp.LIZ(viewGroup);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPausePlay(String str) {
        String aid;
        if (this.k > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() - this.k;
            IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.e;
            if (awemeVideoPlayFragmentCallback != null) {
                Aweme aweme = this.a;
                if (aweme == null || (aid = aweme.getAid()) == null) {
                    aid = "";
                }
                awemeVideoPlayFragmentCallback.onPausePlay(aid, jCurrentTimeMillis, this.l);
            }
            this.k = 0L;
        }
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            C2193408bp.LIZIZ(viewGroup);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.LiveSimplePureVideoPlayerView", "com_ss_android_ugc_aweme_feedliveshare_ui_LiveSimplePureVideoPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1323120kQV(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.j = new C1323180kQb();
        this.l = "";
        this.f3170m = "";
        FrameLayout.inflate(context, R.layout.__res_0x7f0d21f5, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tkp);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pr2);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, this);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skm);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, this);
        }
        this.h = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.skm);
        if (this.i == null) {
            this.i = C1690690tzM.LIZ(true, false);
        }
        this.j.a = this.d;
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pr2);
        this.g = viewGroup;
        if (viewGroup != null) {
            viewGroup.setClickable(true);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup, this);
            LIZIZ(viewGroup);
            this.f = new C1323190kQc(viewGroup, this);
            C20073713Zk c20073713Zk = this.i;
            if (c20073713Zk != null) {
                c20073713Zk.LJ = this.j;
                c20073713Zk.setOnUIPlayListener(this);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onPlayFailed(String str, MediaError mediaError) {
        String aid;
        String string;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.e;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.a;
            String str2 = "null";
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "null";
            }
            if (mediaError != null && (string = mediaError.toString()) != null) {
                str2 = string;
            }
            awemeVideoPlayFragmentCallback.onPlayFailed(aid, str2);
        }
    }

    @Override // com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener
    public final void onRenderFirstFrame(String str, PlayerFirstFrameEvent playerFirstFrameEvent) {
        String aid;
        IMiddlewareHostBusiness.AwemeVideoPlayFragmentCallback awemeVideoPlayFragmentCallback = this.e;
        if (awemeVideoPlayFragmentCallback != null) {
            Aweme aweme = this.a;
            if (aweme == null || (aid = aweme.getAid()) == null) {
                aid = "";
            }
            awemeVideoPlayFragmentCallback.onRenderFirstFrame(aid);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(int i, int i2) {
        Surface surface;
        C20073713Zk c20073713Zk = this.i;
        if (c20073713Zk != null) {
            C1323190kQc c1323190kQc = this.f;
            if (c1323190kQc != null) {
                surface = c1323190kQc.getSurface();
            } else {
                surface = null;
            }
            c20073713Zk.setSurface(surface);
        }
    }

    public static void LIZ(ViewOnClickListenerC1323120kQV viewOnClickListenerC1323120kQV, View view) {
        Integer numValueOf;
        Boolean boolValueOf;
        viewOnClickListenerC1323120kQV.getClass();
        String simpleName = null;
        if (view != null) {
            numValueOf = Integer.valueOf(view.getId());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null) {
            if (numValueOf.intValue() != R.id.pr2 && numValueOf.intValue() != R.id.tkp) {
                if (numValueOf.intValue() == R.id.skm) {
                    viewOnClickListenerC1323120kQV.f3170m = "click";
                    ViewGroup viewGroup = viewOnClickListenerC1323120kQV.h;
                    if (viewGroup != null) {
                        C2193408bp.LIZ(viewGroup);
                    }
                    C20073713Zk c20073713Zk = viewOnClickListenerC1323120kQV.i;
                    if (c20073713Zk != null) {
                        c20073713Zk.resumePlay();
                    }
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("handlePlayContainerClick: isPlaying=");
                C20073713Zk c20073713Zk2 = viewOnClickListenerC1323120kQV.i;
                if (c20073713Zk2 != null) {
                    boolValueOf = Boolean.valueOf(c20073713Zk2.isPlaying());
                } else {
                    boolValueOf = null;
                }
                sb.append(boolValueOf);
                StringBuilderCache.release(sb);
                C20073713Zk c20073713Zk3 = viewOnClickListenerC1323120kQV.i;
                if (c20073713Zk3 != null && c20073713Zk3.isPlaying()) {
                    viewOnClickListenerC1323120kQV.l = "click";
                    ViewGroup viewGroup2 = viewOnClickListenerC1323120kQV.h;
                    if (viewGroup2 != null) {
                        C2193408bp.LIZIZ(viewGroup2);
                    }
                    C20073713Zk c20073713Zk4 = viewOnClickListenerC1323120kQV.i;
                    if (c20073713Zk4 != null) {
                        c20073713Zk4.LJIJI(false);
                    }
                } else {
                    C20073713Zk c20073713Zk5 = viewOnClickListenerC1323120kQV.i;
                    if (c20073713Zk5 != null && !c20073713Zk5.isPlaying()) {
                        viewOnClickListenerC1323120kQV.f3170m = "click";
                        ViewGroup viewGroup3 = viewOnClickListenerC1323120kQV.h;
                        if (viewGroup3 != null) {
                            C2193408bp.LIZ(viewGroup3);
                        }
                        C20073713Zk c20073713Zk6 = viewOnClickListenerC1323120kQV.i;
                        if (c20073713Zk6 != null) {
                            c20073713Zk6.resumePlay();
                        }
                    }
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb2 = new StringBuilder();
                sb2.append(System.currentTimeMillis());
                sb2.append(",2,");
                sb2.append(viewOnClickListenerC1323120kQV.toString());
                sb2.append(',');
                if (view != null) {
                    simpleName = view.getClass().getSimpleName();
                }
                sb2.append(simpleName);
                sb2.append(',');
                sb2.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb2.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fee4.ui.LiveSimplePureVideoPlayerView", "com_ss_android_ugc_aweme_feedliveshare_ui_LiveSimplePureVideoPlayerView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC20176913qO
    public final void onSurfaceAvailable(InterfaceC20093313cu interfaceC20093313cu, Surface surface, int i, int i2) {
        onSurfaceAvailable(i, i2);
    }

    @Override // com.bytedance.android.livehostapi.business.IMiddlewareHostBusiness.AwemeCustomPureVideoPlayerView
    public final void startVideoPlayer(Object obj, int i, int i2, long j) {
        Aweme aweme;
        ViewGroup viewGroup;
        C20073713Zk c20073713Zk;
        if ((obj instanceof Aweme) && (aweme = (Aweme) obj) != null) {
            this.a = aweme;
            if ((this.c != i2 || this.b != i) && (viewGroup = this.g) != null) {
                this.c = i2;
                this.b = i;
                LIZIZ(viewGroup);
            }
            if (j != this.d) {
                C1323180kQb c1323180kQb = new C1323180kQb();
                this.j = c1323180kQb;
                c1323180kQb.a = j;
                C20073713Zk c20073713Zk2 = this.i;
                if (c20073713Zk2 != null) {
                    c20073713Zk2.LJ = c1323180kQb;
                }
                this.d = j;
            }
            Video video = aweme.getVideo();
            if (video != null && (c20073713Zk = this.i) != null) {
                c20073713Zk.LLII(video, true);
            }
        }
    }
}
