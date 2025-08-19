package X;

import Y.ACListenerS43S0100000_6;
import android.util.TypedValue;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.FirstFrameEvent;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.classroom.hostapi.foundation.IHostStorage;
import com.bytedance.classroom.hostapi.foundation.base.IBaseHostStorage;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.course.video.right.note.NoteModule;
import com.bytedance.ies.ugc.aweme.classroom.player.info.EPVideoStateInquirer;
import com.bytedance.ies.ugc.aweme.classroom.player.info.state.EPPlayerState;
import com.bytedance.ies.ugc.aweme.classroom.utils.UserGuideHelper;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS294S0300000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0Wu8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C842210Wu8 extends AbstractC843410Ww4 implements InterfaceC2362161HRz {

    /* renamed from: m, reason: collision with root package name */
    public DuxPopover f2403m;

    @Override // X.InterfaceC2362161HRz
    public final void screenOrientationChangeBySensorRotate(int i, boolean z, boolean z2) {
    }

    @Override // com.bytedance.ies.ugc.aweme.classroom.utils.quickutil.BasePresenter, com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
    public final void onUnBind() {
        super.onUnBind();
        C842180Wu5.LJIILL(this, this);
    }

    @Override // X.AbstractC843410Ww4
    public final void s0(QModel qModel) {
        C842180Wu5.LJIILJJIL(this, this);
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
    public final void onVideoPause(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoPlay(EPVideoStateInquirer videoStateInquirer, String str) {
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
    public final void onVideoResume(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoStop(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoCompleted(EPVideoStateInquirer videoStateInquirer, String str) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
        DuxPopover duxPopover = this.f2403m;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }

    @Override // X.InterfaceC2362161HRz
    public final void onBuffering(EPVideoStateInquirer videoStateInquirer, String str, boolean z) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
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
        if (!U(e0())) {
            return;
        }
        TimonTransmit.android_view_View_postDelayed(getView(), new Runnable() { // from class: X.0Wu9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                View rootView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                final C842210Wu8 c842210Wu8 = this.a;
                Fragment fragment = c842210Wu8.getQContext().getUiManager().getFragment();
                if (fragment != null && fragment.isAdded() && !fragment.isDetached() && !fragment.isRemoving() && fragment.getActivity() != null && (rootView = c842210Wu8.getQContext().getUiManager().getRootView(NoteModule.class)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.sbc)) != null) {
                    if (UserGuideHelper.LIZ()) {
                        c842210Wu8.n0().ol1();
                    }
                    if (!C842180Wu5.LIZJ(c842210Wu8) && viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getVisibility() == 0) {
                        View view = c842210Wu8.getView();
                        ViewExtensionsKt.LJIIIIZZ(view);
                        view.setEnabled(true);
                        view.setClickable(true);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS43S0100000_6(c842210Wu8, 335));
                        if (c842210Wu8.f2403m == null) {
                            DuxPopover.Builder builder = new DuxPopover.Builder(QPresenterKt.getActivity(c842210Wu8));
                            builder.setBgColor(C842950WvK.LIZJ(c842210Wu8.getQContext().context(), R.color.__res_0x7f0601d2));
                            builder.setBubbleText("点此开始记笔记");
                            builder.setXOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0WuA
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                public final void bubbleDismiss() {
                                    C842210Wu8 c842210Wu82 = c842210Wu8;
                                    ViewExtensionsKt.LJII(c842210Wu82.getView());
                                    c842210Wu82.n0().ql1(true);
                                }
                            });
                            builder.setAutoDismissDelayMillis(0L);
                            c842210Wu8.f2403m = builder.build();
                        }
                        ALambdaS294S0300000_20 aLambdaS294S0300000_20 = new ALambdaS294S0300000_20(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, fragment, c842210Wu8, 5);
                        IBaseHostStorage iBaseHostStorage = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                        if (iBaseHostStorage == null || !iBaseHostStorage.getBoolean("ep_classroom_video_lesson_user_guide_repo", "ep_classroom_kk_note_guide", false)) {
                            aLambdaS294S0300000_20.invoke();
                            IBaseHostStorage iBaseHostStorage2 = (IBaseHostStorage) C0X0O.LIZIZ(Reflection.getOrCreateKotlinClass(IHostStorage.class));
                            if (iBaseHostStorage2 != null) {
                                iBaseHostStorage2.storeBoolean("ep_classroom_video_lesson_user_guide_repo", "ep_classroom_kk_note_guide", true);
                            }
                        }
                    }
                }
            }
        }, 500L);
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
    public final void onVideoError(EPVideoStateInquirer videoStateInquirer, String str, Integer num, String str2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
    }

    @Override // X.InterfaceC2362161HRz
    public final void onVideoSizeChange(EPVideoStateInquirer videoStateInquirer, String str, int i, int i2) {
        Intrinsics.checkNotNullParameter(videoStateInquirer, "videoStateInquirer");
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
        DuxPopover duxPopover = this.f2403m;
        if (duxPopover != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(duxPopover);
        }
    }
}
