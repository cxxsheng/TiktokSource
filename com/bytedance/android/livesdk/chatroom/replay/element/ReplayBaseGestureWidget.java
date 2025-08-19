package com.bytedance.android.livesdk.chatroom.replay.element;

import X.AbstractC1711206gF;
import X.C06JY;
import X.C1483580obJ;
import X.C1621630sBy;
import X.C1634230sWI;
import X.C1704906fE;
import X.C1731106jS;
import X.C1731306jU;
import X.C1732106jc;
import X.C1754106nA;
import X.InterfaceC1716706h8;
import X.InterfaceC1729606jD;
import X.InterfaceC1730406jL;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AUListenerS191S0100000_3;
import Y.AUListenerS2S0100001_3;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.chatroom.replay.element.ReplayBaseGestureWidget;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.inner.IReplayInnerProgressService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.ReplayConfigSettingKeys;
import com.bytedance.android.livesdk.chatroom.vs_base.base.util.ReplayRoomFragmentScopeUtil;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeHighLight;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.context.VideoContext;
import com.ss.android.videoshop.entity.PlayEntity;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS118S0110000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes34.dex */
public class ReplayBaseGestureWidget extends LiveRecyclableWidget implements InterfaceC1729606jD {
    public static final /* synthetic */ int k = 0;
    public View a;
    public View b;
    public LottieAnimationView c;
    public Animator d;
    public Disposable e;
    public AnimatorSet f;
    public final CompositeDisposable g = new CompositeDisposable();
    public final C1731106jS h = new IVideoPlayListener.Stub() { // from class: X.06jS
        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoReleased(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            this.a.Kg();
            super.onVideoReleased(videoStateInquirer, playEntity);
        }

        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            View view;
            super.onVideoPlay(videoStateInquirer, playEntity);
            ReplayBaseGestureWidget replayBaseGestureWidget = this.a;
            if (replayBaseGestureWidget.j || ((view = replayBaseGestureWidget.a) != null && view.getVisibility() == 0)) {
                this.a.Ig(false);
            }
            this.a.j = false;
        }

        @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
        public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
            View view;
            super.onVideoPause(videoStateInquirer, playEntity);
            ReplayBaseGestureWidget replayBaseGestureWidget = this.a;
            if (replayBaseGestureWidget.j || ((view = replayBaseGestureWidget.a) != null && view.getVisibility() == 0)) {
                this.a.Ig(true);
            }
            ReplayBaseGestureWidget replayBaseGestureWidget2 = this.a;
            replayBaseGestureWidget2.j = false;
            replayBaseGestureWidget2.Jg(false);
            LottieAnimationView lottieAnimationView = this.a.c;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
        }
    };
    public final C1731306jU i = new InterfaceC1716706h8() { // from class: X.06jU
        @Override // X.InterfaceC1716706h8
        public final void LJIJ() {
        }

        @Override // X.InterfaceC1716706h8
        public final void LJJIJL() {
        }

        @Override // X.InterfaceC1716706h8
        public final void LLIILZL() {
        }

        @Override // X.InterfaceC1716706h8
        public final void S() {
        }

        @Override // X.InterfaceC1716706h8
        public final void onPlayPause() {
        }

        @Override // X.InterfaceC1716706h8
        public final void onRenderStart() {
        }

        @Override // X.InterfaceC1716706h8
        public final void onSeekStart() {
        }

        @Override // X.InterfaceC1716706h8
        public final void ye(float f, long j, boolean z) {
        }

        @Override // X.InterfaceC1716706h8
        public final void LLJJIJI(EpisodeHighLight episodeHighLight) {
            Intrinsics.checkNotNullParameter(episodeHighLight, "episodeHighLight");
        }

        @Override // X.InterfaceC1716706h8
        public final void N9(boolean z) {
            if (!z) {
                this.a.Kg();
            }
        }
    };
    public boolean j;

    @Override // com.bytedance.ies.sdk.widgets.Widget
    public final int getLayoutId() {
        return R.layout.__res_0x7f0d40d3;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        VideoContext.getVideoContext(this.context).unregisterVideoPlayListener(this.h);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        VideoContext.getVideoContext(this.context).registerVideoPlayListener(this.h);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onUnload() {
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        if (iReplayInnerProgressServiceProvideVSProgressService != null) {
            iReplayInnerProgressServiceProvideVSProgressService.removeProgressChangeListener(this.i);
        }
        InterfaceC1730406jL interfaceC1730406jLLIZ = C1754106nA.LIZ(this.dataCenter, this);
        if (interfaceC1730406jLLIZ != null) {
            interfaceC1730406jLLIZ.LIZIZ(this);
        }
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
        if (!this.g.isDisposed()) {
            this.g.dispose();
        }
    }

    public final void Kg() {
        boolean z;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.f;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.f = null;
        }
        Animator animator = this.d;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.d;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.d = null;
        }
        View view = this.a;
        if (view != null) {
            view.setScaleX(1.0f);
        }
        View view2 = this.a;
        if (view2 != null) {
            view2.setScaleY(1.0f);
        }
        View view3 = this.a;
        if (view3 != null) {
            view3.setVisibility(4);
        }
    }

    public static int Lg(boolean z) {
        if (Build.VERSION.SDK_INT < 24) {
            if (z) {
                return R.drawable.__res_0x7f087318;
            }
            return R.drawable.__res_0x7f08731a;
        }
        if (z) {
            return R.drawable.__res_0x7f087317;
        }
        return R.drawable.__res_0x7f087319;
    }

    public final void Ig(boolean z) {
        boolean z2;
        long j;
        Disposable disposable = this.e;
        if (disposable != null && !disposable.isDisposed()) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            Disposable disposable2 = this.e;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            this.e = null;
        }
        View view = this.a;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.a;
            if (view2 != null) {
                view2.setBackgroundResource(Lg(!z));
            }
            th(Boolean.valueOf(!z), false, new ALambdaS118S0110000_3(this, z, 0));
            j = 2600;
        } else {
            th(Boolean.valueOf(z), true, null);
            j = 2300;
        }
        this.e = Observable.timer(j, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 267), 154));
    }

    public final void Jg(final boolean z) {
        ValueAnimator valueAnimatorOfFloat;
        if (!z) {
            View view = this.b;
            if (view == null || view.getVisibility() != 0) {
                return;
            }
        } else {
            View view2 = this.b;
            if (view2 != null && view2.getVisibility() == 0) {
                return;
            }
        }
        View view3 = this.b;
        if (view3 != null) {
            UtilityKotlinExtentionsKt.LJIL(view3);
        }
        Animator animator = this.d;
        if (animator != null && animator.isRunning()) {
            Animator animator2 = this.d;
            if (animator2 != null) {
                animator2.cancel();
            }
            this.d = null;
        }
        float[] fArr = {1.0f, 0.0f};
        if (z) {
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        } else {
            valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        }
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 13));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter(this) { // from class: X.06jT
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ ReplayBaseGestureWidget b;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                View view4;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (view4 = this.b.b) != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(view4);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                View view4;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (!z && (view4 = this.b.b) != null) {
                    UtilityKotlinExtentionsKt.LJIJJ(view4);
                }
            }

            {
                this.b = this;
            }
        });
        valueAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        valueAnimatorOfFloat.setDuration(300L);
        this.d = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public void onLoad(Object[] objArr) {
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        float f;
        ViewGroup.MarginLayoutParams marginLayoutParams2;
        float fLJIIIZ;
        float fLJIIIZ2;
        View viewFindViewById = findViewById(R.id.s5g);
        this.a = viewFindViewById;
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(4);
        }
        View view = this.a;
        if (view != null) {
            view.setBackgroundResource(Lg(false));
        }
        this.b = findViewById(R.id.iar);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) findViewById(R.id.iau);
        this.c = lottieAnimationView;
        if (lottieAnimationView != null) {
            lottieAnimationView.setRepeatCount(-1);
        }
        LottieAnimationView lottieAnimationView2 = this.c;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setAnimation("fast_forward/play_rate.json");
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        AbstractC1711206gF abstractC1711206gFLIZ = ReplayRoomFragmentScopeUtil.LIZ(C06JY.class);
        View view2 = this.a;
        View view3 = this.b;
        abstractC1711206gFLIZ.getClass();
        ViewGroup.LayoutParams layoutParams2 = null;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (abstractC1711206gFLIZ.LJ()) {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(72.0f);
            } else {
                fLJIIIZ = UtilityKotlinExtentionsKt.LJIIIZ(58.0f);
            }
            marginLayoutParams2.width = (int) fLJIIIZ;
            if (abstractC1711206gFLIZ.LJ()) {
                fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(72.0f);
            } else {
                fLJIIIZ2 = UtilityKotlinExtentionsKt.LJIIIZ(58.0f);
            }
            marginLayoutParams2.height = (int) fLJIIIZ2;
        }
        if (view3 != null) {
            layoutParams2 = view3.getLayoutParams();
        }
        if ((layoutParams2 instanceof ConstraintLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams2) != null) {
            if (abstractC1711206gFLIZ.LJIIL()) {
                f = 114.0f;
            } else if (abstractC1711206gFLIZ.LJ()) {
                f = 54.0f;
            } else {
                f = 14.0f;
            }
            marginLayoutParams.topMargin = (int) UtilityKotlinExtentionsKt.LJIIIZ(f);
        }
        TextView textView = (TextView) findViewById(R.id.iav);
        if (textView != null) {
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11968c, ReplayConfigSettingKeys.REPLAY_FAST_FORWARD_SPEED.getValue()));
        }
        InterfaceC1730406jL interfaceC1730406jLLIZ = C1754106nA.LIZ(this.dataCenter, this);
        if (interfaceC1730406jLLIZ != null) {
            interfaceC1730406jLLIZ.LIZJ(this);
        }
        IReplayInnerProgressService iReplayInnerProgressServiceProvideVSProgressService = C1704906fE.LJ().provideVSProgressService(this.dataCenter);
        if (iReplayInnerProgressServiceProvideVSProgressService != null) {
            iReplayInnerProgressServiceProvideVSProgressService.addProgressChangeListener(this.i);
        }
        registerRxBus(C1732106jc.class, new AConsumerS91S0100000_3(this, 152));
        registerRxBus(C1483580obJ.class, new AConsumerS91S0100000_3(this, 153));
    }

    private final <T> void registerRxBus(Class<T> cls, Consumer<T> consumer) {
        this.g.add(((InterfaceC918970Zue) RxBus.LIZJ().LIZIZ(cls).observeOn(AndroidSchedulers.mainThread()).as(C1634230sWI.LJFF(this))).LIZ(consumer));
    }

    @Override // X.InterfaceC1729606jD
    public final void c8(int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i == 5) {
            Jg(false);
            LottieAnimationView lottieAnimationView = this.c;
            if (lottieAnimationView != null) {
                lottieAnimationView.cancelAnimation();
            }
        }
        if (i2 != 0) {
            if (i2 != 5) {
                if (i2 != 6 && i2 != 7) {
                    Kg();
                    return;
                } else {
                    this.j = true;
                    return;
                }
            }
            Jg(true);
            LottieAnimationView lottieAnimationView2 = this.c;
            if (lottieAnimationView2 == null) {
                return;
            }
            lottieAnimationView2.playAnimation();
        }
    }

    public final void th(Boolean bool, final boolean z, final Function0<Unit> function0) {
        boolean z2;
        float f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pauseIconShow pause:");
        sb.append(bool);
        sb.append(" show:");
        sb.append(z);
        sb.append(" has onAnimationEnd:");
        if (function0 != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        ALogger.i("ReplayBaseGestureWidget", StringBuilderCache.release(sb));
        if (bool != null) {
            boolean zBooleanValue = bool.booleanValue();
            View view = this.a;
            if (view != null) {
                view.setBackgroundResource(Lg(zBooleanValue));
            }
        }
        AnimatorSet animatorSet = this.f;
        if (animatorSet != null && animatorSet.isRunning()) {
            AnimatorSet animatorSet2 = this.f;
            if (animatorSet2 != null) {
                animatorSet2.cancel();
            }
            this.f = null;
        }
        ReplayFragmentScope replayFragmentScope = ReplayRoomFragmentScopeUtil.LIZ;
        if (ReplayRoomFragmentScopeUtil.LIZ(C06JY.class).LJIIIZ()) {
            f = 1.2f;
        } else {
            f = 1.4f;
        }
        float[] fArr = {1.0f, 0.0f};
        if (z) {
            // fill-array-data instruction
            fArr[0] = 0.0f;
            fArr[1] = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS191S0100000_3(this, 14));
        float[] fArr2 = {1.0f, 0.0f};
        if (z) {
            // fill-array-data instruction
            fArr2[0] = 0.0f;
            fArr2[1] = 1.0f;
        }
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(fArr2);
        valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.58f, 0.0f, 0.16f, 1.0f));
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS2S0100001_3(this, f, 0));
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.f = animatorSet3;
        TimonTransmit.android_animation_Animator_addListener(animatorSet3, new AnimatorListenerAdapter() { // from class: X.06jR
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationStart(animation);
                View view2 = this.a.a;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                View view2 = this.a.a;
                if (view2 != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    view2.setVisibility(i);
                }
                View view3 = this.a.a;
                if (view3 != null) {
                    view3.setScaleX(1.0f);
                }
                View view4 = this.a.a;
                if (view4 != null) {
                    view4.setScaleY(1.0f);
                }
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                int i;
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                View view2 = this.a.a;
                if (view2 != null) {
                    if (z) {
                        i = 0;
                    } else {
                        i = 4;
                    }
                    view2.setVisibility(i);
                }
                View view3 = this.a.a;
                if (view3 != null) {
                    view3.setScaleX(1.0f);
                }
                View view4 = this.a.a;
                if (view4 != null) {
                    view4.setScaleY(1.0f);
                }
                View view5 = this.a.a;
                if (view5 != null) {
                    final Function0<Unit> function02 = function0;
                    TimonTransmit.android_view_View_post(view5, new Runnable() { // from class: X.06jV
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            Function0<Unit> function03 = function02;
                            if (function03 != null) {
                                function03.invoke();
                            }
                        }
                    });
                }
            }
        });
        AnimatorSet animatorSet4 = this.f;
        if (animatorSet4 != null) {
            animatorSet4.setDuration(300L);
        }
        AnimatorSet animatorSet5 = this.f;
        if (animatorSet5 != null) {
            animatorSet5.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        }
        AnimatorSet animatorSet6 = this.f;
        if (animatorSet6 != null) {
            animatorSet6.start();
        }
    }
}
