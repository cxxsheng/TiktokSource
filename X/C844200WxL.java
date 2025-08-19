package X;

import Y.AConsumerS107S0100000_20;
import android.content.Context;
import android.net.TrafficStats;
import android.view.View;
import androidx.lifecycle.ViewModelLazy;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionChangeViewModel;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0WxL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C844200WxL extends AbstractC843410Ww4 implements InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public final ViewModelLazy f2414m = new ViewModelLazy(Reflection.getOrCreateKotlinClass(ResolutionChangeViewModel.class), new ALambdaS851S0100000_20((QPresenter) this, 202), AFLambdaS318S0000000_20.get$arr$(85), 0);
    public LottieAnimationView n;
    public DuxTextView o;
    public Disposable p;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    public final ResolutionChangeViewModel v0() {
        return (ResolutionChangeViewModel) this.f2414m.getValue();
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        LottieAnimationView lottieAnimationView = null;
        this.p = null;
        if (isViewInitialized()) {
            LottieAnimationView lottieAnimationView2 = this.n;
            if (lottieAnimationView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
            } else {
                lottieAnimationView = lottieAnimationView2;
            }
            lottieAnimationView.cancelAnimation();
        }
        v0().b = 0;
        C842180Wu5.LJIILL(this, this);
        super.onUnBind();
    }

    public final void w0() {
        if (isViewInitialized()) {
            ViewExtensionsKt.makeGone(getView());
            LottieAnimationView lottieAnimationView = this.n;
            if (lottieAnimationView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("lottieView");
                lottieAnimationView = null;
            }
            lottieAnimationView.cancelAnimation();
            Disposable disposable = this.p;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    public final void x0() {
        String strRelease;
        DuxTextView duxTextView = this.o;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedText");
            duxTextView = null;
        }
        Context context = QPresenterKt.getContext(this);
        Intrinsics.checkNotNullParameter(context, "context");
        context.getApplicationInfo();
        long totalRxBytes = TrafficStats.getTotalRxBytes() / 1024;
        if (totalRxBytes == -1) {
            strRelease = "UNSUPPORTED";
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                long j = ((totalRxBytes - C0I82.LIZ) * 1000) / (jCurrentTimeMillis - C0I82.LIZIZ);
                C0I82.LIZIZ = jCurrentTimeMillis;
                C0I82.LIZ = totalRxBytes;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(j);
                sb.append(" KB/s");
                strRelease = StringBuilderCache.release(sb);
            } catch (ArithmeticException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.ut.epn", "gdowspe1", "java/lang/ArithmeticException", ProfileManager.VERSION);
                strRelease = "0 KB/s";
            }
        }
        duxTextView.setText(strRelease);
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        C842180Wu5.LJIILJJIL(this, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.l1b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.n = (LottieAnimationView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getView(), R.id.ykc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.o = duxTextView;
        if (duxTextView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("speedText");
            duxTextView = null;
        }
        duxTextView.setShadowLayer(2.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#33000000"));
        w0();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(getView(), new View.OnClickListener() { // from class: X.04fK
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ViewEventTracker.onViewClick(view);
                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                    LIZ(this, view);
                } else {
                    OperateMonitor.onClick(view, ViewOnClickListenerC1195904fK.class.getName());
                    LIZ(this, view);
                }
            }

            public static void LIZ(ViewOnClickListenerC1195904fK viewOnClickListenerC1195904fK, View view) {
                String simpleName;
                viewOnClickListenerC1195904fK.getClass();
                try {
                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                        String strLIZ = v2.LIZ();
                        StringBuilder sb = new StringBuilder();
                        sb.append(System.currentTimeMillis());
                        sb.append(",2,");
                        sb.append(viewOnClickListenerC1195904fK.toString());
                        sb.append(',');
                        if (view == null) {
                            simpleName = null;
                        } else {
                            simpleName = view.getClass().getSimpleName();
                        }
                        sb.append(simpleName);
                        sb.append(',');
                        sb.append(strLIZ);
                        C0XNL.LIZJ.LIZ(sb.toString());
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.cla.cou6.vi.buffering.VideoBufferingPresenter$initComponent$1", "com_bytedance_ies_ugc_aweme_classroom_course_video_buffering_VideoBufferingPresenter$initComponent$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        });
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPrepare(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekStart(EPVideoStateInquirer videoStateInquirer, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRelease(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoReplay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoCompleted");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoPause");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoPlay");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoResume");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoStop");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeekEnd(EPVideoStateInquirer videoStateInquirer, boolean z, long j) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onSeepedChange(EPVideoStateInquirer videoStateInquirer, float f, float f2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoRenderStart(InterfaceC842820Wv7 stateInquirer, String str, FirstFrameEvent event) {
        Intrinsics.checkNotNullParameter(stateInquirer, "stateInquirer");
        Intrinsics.checkNotNullParameter(event, "event");
        C844740WyD.LIZIZ(stateInquirer, event);
        v0().b = 0;
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoRenderStart");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        C844080Wx9.LIZIZ("VideoBufferingPresenter", String.valueOf(z));
        if (z) {
            v0().b++;
            if (v0().b >= 3 && C842180Wu5.LIZJ(this) && !n0().ml1()) {
                v0().gl1();
                v0().b = 0;
            }
            Disposable disposable = this.p;
            if (disposable != null) {
                disposable.dispose();
            }
            this.p = Observable.interval(1L, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 46), 9), new AConsumerS107S0100000_20((Function1) new ALambdaS904S0100000_20(this, 47), 9));
            return;
        }
        w0();
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPlayStateChange(EPVideoStateInquirer ePVideoStateInquirer, String str, EPPlayerState ePPlayerState, EPPlayerState ePPlayerState2) {
        C844740WyD.LIZ(ePVideoStateInquirer, ePPlayerState, ePPlayerState2);
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBufferedPercent(EPVideoStateInquirer videoStateInquirer, String str, long j, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onProgressUpdate(EPVideoStateInquirer videoStateInquirer, String str, long j, long j2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoBitrateChanged(EPVideoStateInquirer videoStateInquirer, String str, IEPVideoResolution iEPVideoResolution, int i) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        w0();
        C844080Wx9.LIZIZ("VideoBufferingPresenter", "hideBuffering onVideoError");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final boolean onInterceptFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        return false;
    }

    @Override // X.InterfaceC2362161HRz
    public final void onPreFullScreenChange(EPVideoStateInquirer videoStateInquirer, boolean z, int i, boolean z2, boolean z3) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }
}
