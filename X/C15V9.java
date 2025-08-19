package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.common.api.xigua.AccessibilityUtils;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.core.opt.asyncInflate.ShoppingAsyncCacheInflater;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.core.utils.ResourceHelper;
import com.bytedance.android.ec.core.widget.ECStatusView;
import com.bytedance.android.ec.core.widget.RoundedFrameLayout;
import com.bytedance.android.ec.model.response.ECCommentVideo;
import com.bytedance.android.ec.model.response.anchorv3.PromotionVideoInfo;
import com.bytedance.android.ec.sdk.helper.ECALogService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.api.host.IECABHostService;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.bytedance.android.shopping.api.video.AVScene;
import com.bytedance.android.shopping.api.video.ECPlayItem;
import com.bytedance.android.shopping.api.video.ECPlayerOptions;
import com.bytedance.android.shopping.api.video.ECVideoModel;
import com.bytedance.android.shopping.api.video.ECVideoModelBuilder;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.api.video.IECPlayListener;
import com.bytedance.android.shopping.api.video.IECVideoPlayer;
import com.bytedance.android.shopping.api.video.IECVideoView;
import com.bytedance.android.shopping.api.video.PlayItemBuilder;
import com.bytedance.android.shopping.api.video.ScaleType;
import com.bytedance.android.shopping.api.video.SelectBitrateResolutionStrategy;
import com.bytedance.android.shopping.api.video.SimPlayerStrategyConfig;
import com.bytedance.android.shopping.api.video.VideoModelConvertor;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import com.bytedance.android.ui.base.widget.round.RoundFrameLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import com.xiaomi.push.BuildConfig;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.15V9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C15V9 extends RoundedFrameLayout implements InterfaceC20567115Te {
    public final String a;
    public final ViewGroup b;
    public final View c;
    public final ECStatusView d;
    public AbstractC20568415Tr e;
    public int f;
    public Function2<? super Integer, ? super Integer, Unit> g;
    public final ECVideoPlayerView h;
    public final SimpleDraweeView i;
    public final RoundFrameLayout j;
    public final TextView k;
    public ECVideoModel l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f4185m;

    @Override // X.InterfaceC20567115Te
    public ECVideoView getECVideoView() {
        return null;
    }

    @Override // X.InterfaceC20567115Te
    public View getView() {
        return this;
    }

    @Override // X.InterfaceC20567115Te
    public ECVideoPlayerView getECSimVideoView() {
        return this.h;
    }

    @Override // X.InterfaceC20567115Te
    public final boolean isPlaying() {
        ECVideoPlayerView eCVideoPlayerView = this.h;
        if (eCVideoPlayerView != null) {
            return eCVideoPlayerView.isPlaying();
        }
        return false;
    }

    @Override // X.InterfaceC20567115Te
    public final void pause() {
        ECLogService.INSTANCE.tag(this.a).i("pause");
        ECVideoPlayerView eCVideoPlayerView = this.h;
        if (eCVideoPlayerView != null) {
            eCVideoPlayerView.pause();
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // X.InterfaceC20567115Te
    public final void release() {
        ECLogService.INSTANCE.tag(this.a).i(BuildConfig.BUILD_TYPE);
        ECVideoPlayerView eCVideoPlayerView = this.h;
        if (eCVideoPlayerView != null) {
            eCVideoPlayerView.stop();
        }
        ECVideoPlayerView eCVideoPlayerView2 = this.h;
        if (eCVideoPlayerView2 != null) {
            eCVideoPlayerView2.release();
        }
    }

    @Override // X.InterfaceC20567115Te
    public final void stop() {
        ECLogService.INSTANCE.tag(this.a).i("stop");
        ECVideoPlayerView eCVideoPlayerView = this.h;
        if (eCVideoPlayerView != null) {
            eCVideoPlayerView.stop();
        }
        View view = this.c;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    public final void LIZ() {
        IECPlayListener iECPlayListener;
        IECABHostService iECHostABService = ((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getIECHostABService();
        if (iECHostABService != null && iECHostABService.getECPlayerMemLeakFixAB()) {
            final WeakReference weakReference = new WeakReference(this);
            iECPlayListener = new IECPlayListener(weakReference) { // from class: X.15VN
                public final WeakReference<C15V9> a;

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onBuffering(boolean z) {
                    IECPlayListener.DefaultImpls.onBuffering(this, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onDecoderBuffering(boolean z) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPausePlay(String str) {
                    IECPlayListener.DefaultImpls.onPausePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayFailed(Integer num) {
                    IECPlayListener.DefaultImpls.onPlayFailed(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPause(String str) {
                    IECPlayListener.DefaultImpls.onPlayPause(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPrepare(String str) {
                    IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayProgressChange(float f) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayRelease(String str) {
                    IECPlayListener.DefaultImpls.onPlayRelease(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlaying(String str) {
                    IECPlayListener.DefaultImpls.onPlaying(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrameFromResume(String str) {
                    IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderReady(String str) {
                    IECPlayListener.DefaultImpls.onRenderReady(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onResumePlay(String str) {
                    IECPlayListener.DefaultImpls.onResumePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRetryOnError(Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, num);
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "viewWeakRef");
                    this.a = weakReference;
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPreparePlay(String str) {
                    C15V9 c15v9 = this.a.get();
                    if (c15v9 != null) {
                        c15v9.LIZJ(true);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str) {
                    View view;
                    IECPlayListener.DefaultImpls.onPlayStop(this, str);
                    C15V9 c15v9 = this.a.get();
                    if (c15v9 != null && (view = c15v9.c) != null) {
                        view.setVisibility(0);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRenderFirstFrame(String str) {
                    View view;
                    SimpleDraweeView simpleDraweeView;
                    C15V9 c15v9 = this.a.get();
                    if (c15v9 != null && (simpleDraweeView = c15v9.i) != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                    C15V9 c15v92 = this.a.get();
                    if (c15v92 != null && (view = c15v92.c) != null) {
                        view.setVisibility(8);
                    }
                    C15V9 c15v93 = this.a.get();
                    if (c15v93 != null) {
                        c15v93.LIZJ(false);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedTimeMs(String str, long j) {
                    IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onCompleteLoaded(String str, boolean z) {
                    IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekEnd(String str, boolean z) {
                    IECPlayListener.DefaultImpls.onSeekEnd(this, str, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str, int i) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRetryOnError(String str, Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBuffering(String str, boolean z) {
                    C15V9 c15v9 = this.a.get();
                    if (c15v9 != null) {
                        c15v9.LIZJ(z);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onDecoderBuffering(String str, boolean z) {
                    C15V9 c15v9 = this.a.get();
                    if (c15v9 != null) {
                        c15v9.LIZJ(z);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayFailed(String str, Integer num) {
                    C15V9 c15v9 = this.a.get();
                    if (c15v9 != null) {
                        c15v9.LIZJ(false);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedPercent(String str, long j, int i) {
                    IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekStart(String str, int i, float f) {
                    IECPlayListener.DefaultImpls.onSeekStart(this, str, i, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoBitrateChanged(String str, String str2, int i) {
                    IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoSizeChanged(String str, int i, int i2) {
                    IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j, j2);
                }
            };
        } else {
            iECPlayListener = new IECPlayListener() { // from class: X.15VP
                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onBuffering(boolean z) {
                    IECPlayListener.DefaultImpls.onBuffering(this, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onDecoderBuffering(boolean z) {
                    IECPlayListener.DefaultImpls.onDecoderBuffering(this, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPausePlay(String str) {
                    IECPlayListener.DefaultImpls.onPausePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompletedFirstTime(String str) {
                    IECPlayListener.DefaultImpls.onPlayCompletedFirstTime(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayFailed(Integer num) {
                    IECPlayListener.DefaultImpls.onPlayFailed(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPause(String str) {
                    IECPlayListener.DefaultImpls.onPlayPause(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayPrepare(String str) {
                    IECPlayListener.DefaultImpls.onPlayPrepare(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onPlayProgressChange(float f) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayRelease(String str) {
                    IECPlayListener.DefaultImpls.onPlayRelease(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlaying(String str) {
                    IECPlayListener.DefaultImpls.onPlaying(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderFirstFrameFromResume(String str) {
                    IECPlayListener.DefaultImpls.onRenderFirstFrameFromResume(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRenderReady(String str) {
                    IECPlayListener.DefaultImpls.onRenderReady(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onResumePlay(String str) {
                    IECPlayListener.DefaultImpls.onResumePlay(this, str);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                @Deprecated(message = "")
                public final void onRetryOnError(Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPreparePlay(String str) {
                    this.a.LIZJ(true);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str);
                    View view = this.a.c;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRenderFirstFrame(String str) {
                    SimpleDraweeView simpleDraweeView = this.a.i;
                    if (simpleDraweeView != null) {
                        simpleDraweeView.setVisibility(8);
                    }
                    View view = this.a.c;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    this.a.LIZJ(false);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedTimeMs(String str, long j) {
                    IECPlayListener.DefaultImpls.onBufferedTimeMs(this, str, j);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onCompleteLoaded(String str, boolean z) {
                    IECPlayListener.DefaultImpls.onCompleteLoaded(this, str, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayStop(String str, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayStop(this, str, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekEnd(String str, boolean z) {
                    IECPlayListener.DefaultImpls.onSeekEnd(this, str, z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBuffering(String str, boolean z) {
                    this.a.LIZJ(z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onDecoderBuffering(String str, boolean z) {
                    this.a.LIZJ(z);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayCompleted(String str, int i) {
                    IECPlayListener.DefaultImpls.onPlayCompleted(this, str, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayFailed(String str, Integer num) {
                    this.a.LIZJ(false);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onRetryOnError(String str, Integer num) {
                    IECPlayListener.DefaultImpls.onRetryOnError(this, str, num);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onBufferedPercent(String str, long j, int i) {
                    IECPlayListener.DefaultImpls.onBufferedPercent(this, str, j, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
                    IECPlayListener.DefaultImpls.onPlayerInternalEvent(this, str, i, jSONObject);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onSeekStart(String str, int i, float f) {
                    IECPlayListener.DefaultImpls.onSeekStart(this, str, i, f);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoBitrateChanged(String str, String str2, int i) {
                    IECPlayListener.DefaultImpls.onVideoBitrateChanged(this, str, str2, i);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onVideoSizeChanged(String str, int i, int i2) {
                    IECPlayListener.DefaultImpls.onVideoSizeChanged(this, str, i, i2);
                }

                @Override // com.bytedance.android.shopping.api.video.IECPlayListener
                public final void onPlayProgressChange(String str, long j, long j2) {
                    IECPlayListener.DefaultImpls.onPlayProgressChange(this, str, j, j2);
                }
            };
        }
        ECVideoPlayerView eCVideoPlayerView = this.h;
        if (eCVideoPlayerView != null) {
            eCVideoPlayerView.registerPlayerListener(iECPlayListener);
        }
    }

    @Override // X.InterfaceC20567115Te
    public final void LIZIZ() {
        AbstractC20568415Tr abstractC20568415Tr = this.e;
        if (abstractC20568415Tr != null && !abstractC20568415Tr.a) {
            Function2<? super Integer, ? super Integer, Unit> function2 = this.g;
            if (function2 != null) {
                function2.invoke(Integer.valueOf(abstractC20568415Tr.LJI()), Integer.valueOf(this.f));
            }
            abstractC20568415Tr.a = true;
        }
    }

    public final void LIZJ(boolean z) {
        if (z) {
            ECStatusView eCStatusView = this.d;
            if (eCStatusView != null) {
                eCStatusView.showLoading();
                return;
            }
            return;
        }
        ECStatusView eCStatusView2 = this.d;
        if (eCStatusView2 == null) {
            return;
        }
        eCStatusView2.reset();
    }

    @Override // com.bytedance.android.ec.core.widget.RoundedFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentItemVideoViewNew", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentItemVideoViewNew_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0061  */
    @Override // X.InterfaceC20567115Te
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJJJ(boolean r5) {
        /*
            r4 = this;
            com.bytedance.android.ec.sdk.log.ECLogService r3 = com.bytedance.android.ec.sdk.log.ECLogService.INSTANCE
            java.lang.String r0 = r4.a
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r3.tag(r0)
            java.lang.String r0 = "playVideo"
            r1.i(r0)
            android.content.Context r0 = r4.getContext()
            boolean r0 = com.bytedance.common.utility.NetworkUtils.isWifi(r0)
            if (r0 != 0) goto L18
            return
        L18:
            com.bytedance.android.shopping.api.video.ECVideoPlayerView r0 = r4.h
            if (r0 == 0) goto L61
            boolean r1 = r0.isPaused()
            r0 = 1
            if (r1 != r0) goto L61
        L23:
            r2 = 8
            if (r0 == 0) goto L44
            java.lang.String r0 = r4.a
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r3.tag(r0)
            java.lang.String r0 = "resume"
            r1.i(r0)
            android.view.View r0 = r4.c
            if (r0 == 0) goto L39
            r0.setVisibility(r2)
        L39:
            r4.LIZ()
            com.bytedance.android.shopping.api.video.ECVideoPlayerView r0 = r4.h
            if (r0 == 0) goto L43
            r0.resume()
        L43:
            return
        L44:
            java.lang.String r0 = r4.a
            com.bytedance.android.ec.sdk.log.ECLogService$ECLogger r1 = r3.tag(r0)
            java.lang.String r0 = "play"
            r1.i(r0)
            android.view.View r0 = r4.c
            if (r0 == 0) goto L56
            r0.setVisibility(r2)
        L56:
            r4.LIZ()
            com.bytedance.android.shopping.api.video.ECVideoPlayerView r0 = r4.h
            if (r0 == 0) goto L43
            r0.play()
            return
        L61:
            r0 = 0
            goto L23
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C15V9.LJJJJ(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C15V9(Context context, AttributeSet attributeSet, int i) {
        int i2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentItemVideoViewNew");
        sb.append(hashCode());
        this.a = StringBuilderCache.release(sb);
        this.f = -1;
        this.f4185m = C02YD.LIZ();
        C344460DVp.LIZ.getClass();
        if (C344460DVp.LIZJ) {
            ShoppingAsyncCacheInflater.Companion.get(context).getView(R.layout.__res_0x7f0d0d03, this, true);
        } else {
            PluginResourcesKt.inflate(context, R.layout.__res_0x7f0d0d03, this, true);
        }
        ViewGroup viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eet);
        this.b = viewGroup;
        this.c = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eew);
        ECStatusView eCStatusView = (ECStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.eev);
        this.d = eCStatusView;
        this.j = (RoundFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_p_res_0x7f0a205b);
        this.k = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.d_o_res_0x7f0a205a);
        ECVideoPlayerView eCVideoPlayerView = new ECVideoPlayerView(context, null, 0, new SimPlayerStrategyConfig(AVScene.CONTENT_COMMENT_ITEM, true, true, 0, false, SelectBitrateResolutionStrategy.VIEW_SIZE_ADAPTION, true, false, 136, null));
        this.h = eCVideoPlayerView;
        if (viewGroup != null) {
            i2 = -1;
            viewGroup.addView(eCVideoPlayerView, 0, new ViewGroup.LayoutParams(-1, -1));
        } else {
            i2 = -1;
        }
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.i = simpleDraweeView;
        if (viewGroup != null) {
            viewGroup.addView(simpleDraweeView, 0, new ViewGroup.LayoutParams(i2, i2));
        }
        if (eCStatusView != null) {
            eCStatusView.setEmptyViewAndErrorView(context, null, null);
        }
    }

    @Override // X.InterfaceC20567115Te
    public final void LJJJJI(final AbstractC20568415Tr mediaInfo, final int i, int i2, final InterfaceC549920Lal interfaceC549920Lal, final Function2<? super Integer, ? super Integer, Unit> function2) {
        ECVideoModel eCVideoModelBuild;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(mediaInfo, "mediaInfo");
        this.e = mediaInfo;
        this.f = i;
        this.g = function2;
        ViewGroup viewGroup = this.b;
        if (viewGroup != null && (layoutParams = viewGroup.getLayoutParams()) != null) {
            layoutParams.width = i2;
            layoutParams.height = i2;
            ViewGroup viewGroup2 = this.b;
            if (viewGroup2 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup2, layoutParams);
            }
        }
        PromotionVideoInfo promotionVideoInfoLJII = mediaInfo.LJII();
        if (promotionVideoInfoLJII != null) {
            ECCommentVideo eCCommentVideoLJIIIZ = mediaInfo.LJIIIZ();
            SimpleDraweeView simpleDraweeView = this.i;
            if (simpleDraweeView != null) {
                simpleDraweeView.setImageURI(promotionVideoInfoLJII.getPosterUrl());
            }
            SimpleDraweeView simpleDraweeView2 = this.i;
            if (simpleDraweeView2 != null) {
                simpleDraweeView2.setVisibility(0);
            }
            ECPlayerOptions eCPlayerOptions = new ECPlayerOptions(true, false, 0, 0, 0, false, ECSettingKeys.getCOMMENT_ADD_COOKIE(), false, null, 444, null);
            if (eCCommentVideoLJIIIZ != null) {
                VideoModelConvertor.INSTANCE.getClass();
                eCVideoModelBuild = VideoModelConvertor.LIZIZ(eCCommentVideoLJIIIZ, eCPlayerOptions, null, null);
            } else {
                PlayItemBuilder playItemBuilder = new PlayItemBuilder();
                playItemBuilder.setVideoKey(promotionVideoInfoLJII.getVideoId());
                playItemBuilder.setKey(promotionVideoInfoLJII.getVideoId());
                playItemBuilder.addUrl(promotionVideoInfoLJII.getMainUrl());
                playItemBuilder.addUrl(promotionVideoInfoLJII.getBackupUrl());
                ECPlayItem eCPlayItemBuild = playItemBuilder.build();
                if (eCPlayItemBuild != null) {
                    ECVideoModelBuilder eCVideoModelBuilder = new ECVideoModelBuilder();
                    eCVideoModelBuilder.addPlayItem(eCPlayItemBuild);
                    eCVideoModelBuilder.setPlayerOptions(eCPlayerOptions);
                    eCVideoModelBuilder.setVideoSize((int) promotionVideoInfoLJII.getHeight(), (int) promotionVideoInfoLJII.getWidth());
                    eCVideoModelBuilder.setVid(promotionVideoInfoLJII.getVideoId());
                    eCVideoModelBuild = eCVideoModelBuilder.build();
                }
            }
            if (eCVideoModelBuild != null) {
                ECVideoPlayerView eCVideoPlayerView = this.h;
                if (eCVideoPlayerView != null) {
                    IECVideoView.DefaultImpls.setScaleType$default(eCVideoPlayerView, ScaleType.CENTER_CROP, null, 2, null);
                }
                ECVideoPlayerView eCVideoPlayerView2 = this.h;
                if (eCVideoPlayerView2 != null) {
                    eCVideoPlayerView2.bindVideoModel(eCVideoModelBuild);
                }
                this.l = eCVideoModelBuild;
            }
        }
        Boolean bool = mediaInfo.b;
        if (bool != null && bool.booleanValue() && this.f == 0 && !mediaInfo.LJIIJ()) {
            bool.booleanValue();
            RoundFrameLayout roundFrameLayout = this.j;
            if (roundFrameLayout != null) {
                roundFrameLayout.setVisibility(0);
            }
            TextView textView = this.k;
            if (textView != null) {
                textView.setText("买家秀");
            }
            TextView textView2 = this.k;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
        } else {
            RoundFrameLayout roundFrameLayout2 = this.j;
            if (roundFrameLayout2 != null) {
                roundFrameLayout2.setVisibility(8);
            }
        }
        ViewGroup viewGroup3 = this.b;
        if (viewGroup3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, new View.OnClickListener() { // from class: X.15V4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ViewEventTracker.onViewClick(view);
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        LIZ(this, view);
                    } else {
                        OperateMonitor.onClick(view, C15V4.class.getName());
                        LIZ(this, view);
                    }
                }

                public static void LIZ(C15V4 c15v4, View view) {
                    boolean z;
                    IECVideoPlayer iECVideoPlayerObtainPlayer;
                    String key;
                    String simpleName = null;
                    if (c15v4.a.f4185m) {
                        if (C359080Dvj.LJII() == 2) {
                            z = true;
                        } else {
                            z = false;
                        }
                        ECVideoPlayerView eCVideoPlayerView3 = c15v4.a.h;
                        if (eCVideoPlayerView3 != null && eCVideoPlayerView3.isPlaying()) {
                            if (z) {
                                ECVideoPlayerView eCVideoPlayerView4 = c15v4.a.h;
                                String strValueOf = String.valueOf(mediaInfo.LIZIZ());
                                ECVideoPlayerView eCVideoPlayerView5 = c15v4.a.h;
                                if (eCVideoPlayerView5 != null) {
                                    iECVideoPlayerObtainPlayer = eCVideoPlayerView5.obtainPlayer();
                                } else {
                                    iECVideoPlayerObtainPlayer = null;
                                }
                                ECVideoModel eCVideoModel = c15v4.a.l;
                                if (eCVideoModel != null) {
                                    key = eCVideoModel.getKey();
                                } else {
                                    key = null;
                                }
                                ECALogService eCALogService = ECALogService.INSTANCE;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("bindExternalPlayer, ");
                                sb.append(eCVideoPlayerView4);
                                sb.append(", ");
                                sb.append(strValueOf);
                                sb.append(", ");
                                sb.append(iECVideoPlayerObtainPlayer);
                                sb.append(", ");
                                sb.append(key);
                                eCALogService.logINFO("CommentVideoPlayerHelper", StringBuilderCache.release(sb));
                                C15V5.LIZLLL = eCVideoPlayerView4;
                                C15V5.LIZ = iECVideoPlayerObtainPlayer;
                                C15V5.LIZIZ = strValueOf;
                                C15V5.LIZJ = key;
                            } else {
                                ECVideoPlayerView eCVideoPlayerView6 = c15v4.a.h;
                                if (eCVideoPlayerView6 != null) {
                                    eCVideoPlayerView6.pause();
                                }
                            }
                        }
                    }
                    AbstractC20568415Tr abstractC20568415Tr = mediaInfo;
                    InterfaceC549920Lal interfaceC549920Lal2 = interfaceC549920Lal;
                    C15V9 c15v9 = c15v4.a;
                    if (interfaceC549920Lal2 != null) {
                        interfaceC549920Lal2.LIZ(abstractC20568415Tr, abstractC20568415Tr.LJ(), c15v9, String.valueOf(abstractC20568415Tr.LIZIZ()));
                    }
                    AbstractC20568415Tr abstractC20568415Tr2 = mediaInfo;
                    if (!abstractC20568415Tr2.a) {
                        Function2<Integer, Integer, Unit> function22 = function2;
                        if (function22 != null) {
                            function22.invoke(Integer.valueOf(abstractC20568415Tr2.LJI()), Integer.valueOf(i));
                        }
                        mediaInfo.a = true;
                    }
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb2 = new StringBuilder();
                            sb2.append(System.currentTimeMillis());
                            sb2.append(",2,");
                            sb2.append(c15v4.toString());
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
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.anc.com4.w.CommentItemVideoViewNew$bindVideo$6", "com_bytedance_android_shopping_anchorv3_comment_widget_CommentItemVideoViewNew$bindVideo$6_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            });
        }
        ResourceHelper.Companion companion = ResourceHelper.Companion;
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AccessibilityUtils.setContentDescriptionWithButtonType(this.b, companion.getString(context, R.string.__res_0x7f1116cb, String.valueOf(this.f + 1)));
    }
}
