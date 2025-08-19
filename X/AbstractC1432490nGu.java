package X;

import Y.AActionS591S0100000_30;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.LiveEffectScene;
import com.bytedance.android.live.effect.sticker.ui.stickerdialogv2.StickerLoadingStatus;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDataViewModel;
import com.bytedance.android.live.effect.sticker.viewmodel.StickerDialogUIViewModel;
import com.bytedance.android.live.uikit.recyclerview.LoadingStatusView;
import com.bytedance.android.livesdk.chatroom.ui.LiveDoubleColorBallAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import io.reactivex.Completable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public abstract class AbstractC1432490nGu extends ConstraintLayout {
    public final LiveEffectContextFactoryDelegate$Type a;
    public final LiveEffectScene b;
    public final CompositeDisposable c;

    public void E1() {
    }

    public final CompositeDisposable getCompositeDisposable() {
        return this.c;
    }

    public final LiveEffectScene getScene() {
        return this.b;
    }

    public final LiveEffectContextFactoryDelegate$Type getType() {
        return this.a;
    }

    public final StickerDataViewModel getStickerDataViewModel() {
        return (StickerDataViewModel) C1431410nFA.LIZ(this.b, StickerDataViewModel.class);
    }

    public final StickerDialogUIViewModel getUiViewModel() {
        return (StickerDialogUIViewModel) C1431410nFA.LIZ(this.b, StickerDialogUIViewModel.class);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        I1();
        E1();
    }

    public void I1() {
        Completable completableYk1;
        Disposable disposableSubscribe;
        StickerDataViewModel stickerDataViewModel = getStickerDataViewModel();
        if (stickerDataViewModel != null && (completableYk1 = stickerDataViewModel.Yk1()) != null && (disposableSubscribe = completableYk1.subscribe(new AActionS591S0100000_30(this, 17))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.c);
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.st.ui.stickerdialogv2.StickerBaseTabView", "com_bytedance_android_live_effect_sticker_ui_stickerdialogv2_StickerBaseTabView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public static void H1(LoadingStatusView loadingStatusView, StickerLoadingStatus loadingStatus) {
        Intrinsics.checkNotNullParameter(loadingStatus, "loadingStatus");
        int i = C1431760nFj.LIZ[loadingStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (loadingStatusView != null) {
                    loadingStatusView.LIZ();
                    return;
                }
                return;
            } else {
                if (loadingStatusView == null) {
                    return;
                }
                loadingStatusView.LIZJ();
                return;
            }
        }
        if (loadingStatusView == null) {
            return;
        }
        loadingStatusView.LIZLLL();
    }

    public final void D1(LoadingStatusView loadingStatusView, View.OnClickListener onClickListener) {
        Intrinsics.checkNotNullParameter(onClickListener, "onClickListener");
        if (loadingStatusView != null) {
            C07IB c07ibLIZ = C07IB.LIZ(getContext());
            LiveDoubleColorBallAnimationView liveDoubleColorBallAnimationView = null;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3b3e, null, false);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, onClickListener);
            c07ibLIZ.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
            Context context = getContext();
            if (context != null) {
                liveDoubleColorBallAnimationView = new LiveDoubleColorBallAnimationView(context);
                int dimensionPixelSize = liveDoubleColorBallAnimationView.getResources().getDimensionPixelSize(R.dimen.__res_0x7f070b5c);
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(dimensionPixelSize, dimensionPixelSize);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(liveDoubleColorBallAnimationView, layoutParams);
            }
            c07ibLIZ.LIZIZ = liveDoubleColorBallAnimationView;
            loadingStatusView.setBuilder(c07ibLIZ);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AbstractC1432490nGu(Context mContext, int i, LiveEffectContextFactoryDelegate$Type type, LiveEffectScene scene) throws Throwable {
        super(mContext);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.a = type;
        this.b = scene;
        this.c = new CompositeDisposable();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), i, this, true);
    }
}
