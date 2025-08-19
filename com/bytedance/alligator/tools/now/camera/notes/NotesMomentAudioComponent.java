package com.bytedance.alligator.tools.now.camera.notes;

import X.C1406830mbW;
import X.C1406860mbZ;
import X.C1771650w5w;
import X.C1771850w6G;
import X.C1772500w7J;
import X.C1772870w7u;
import X.C1773020w89;
import X.C1795780wir;
import X.C277470AnO;
import X.C284650Ayy;
import X.C370590EYc;
import X.InterfaceC1772740w7h;
import Y.ATListenerS641S0100000_35;
import Y.AUListenerS193S0100000_6;
import Y.AUListenerS219S0100000_35;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.CountDownTimer;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.LinearInterpolator;
import android.view.animation.OvershootInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.api.CameraLayoutCalculator;
import com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent;
import com.bytedance.alligator.tools.now.camera.publish.NowCameraPublishView;
import com.bytedance.alligator.tools.now.camera.publish.NowPublishViewModel;
import com.bytedance.alligator.tools.now.camera.recorder.NowAudioPageEvent;
import com.bytedance.alligator.tools.now.camera.recorder.NowCameraRecordEvent;
import com.bytedance.alligator.tools.now.camera.shoot.NowShootViewModel;
import com.bytedance.alligator.tools.now.camera.ui.NotesMomentAudioBubble;
import com.bytedance.alligator.tools.now.camera.viewmodel.NowCameraStageViewModel;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.api.model.TabIndexChangeEvent;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.async.stack.transmitter.AsyncContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS502S0200000_29;
import kotlin.jvm.internal.ALambdaS508S0200000_35;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS837S0100000_6;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.ALambdaS866S0100000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.flow.MutableStateFlow;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NotesMomentAudioComponent implements InterfaceC1772740w7h, LifecycleEventObserver {
    public final ShapeDrawable A;
    public final String B;
    public final String C;
    public final NotesMomentAudioComponent$timer$1 D;
    public final Lazy E;
    public ValueAnimator F;
    public ValueAnimator G;
    public final Context a;
    public final FragmentActivity b;
    public final View c;
    public final ImageView d;
    public final SmartCircleImageView e;
    public final LifecycleOwner f;
    public final NowShootViewModel g;
    public final NowCameraStageViewModel h;
    public final NowPublishViewModel i;
    public final C1771650w5w j;
    public final Pair<Integer, Integer> k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final FrameLayout f5237m;
    public final NotesMomentAudioBubble n;
    public final ImageView o;
    public final TextView p;
    public final FrameLayout q;
    public final FrameLayout r;
    public final DuxImageView s;

    /* renamed from: t, reason: collision with root package name */
    public final Lazy f5238t;
    public final float u;
    public final GradientDrawable v;
    public final Lazy w;
    public final int x;
    public final int y;
    public final ShapeDrawable z;

    @Override // X.InterfaceC1772740w7h
    public final void LIZIZ() {
        C1772870w7u.LIZLLL(this.n);
    }

    @Override // X.InterfaceC1772740w7h
    public final void hide() {
        LJ(false);
    }

    public final void LJII() {
        Object value;
        MutableLiveData mutableLiveData;
        NowShootViewModel nowShootViewModel = this.g;
        if (nowShootViewModel != null && (mutableLiveData = nowShootViewModel.f5248J) != null) {
            value = mutableLiveData.getValue();
        } else {
            value = null;
        }
        if (value != NowAudioPageEvent.RECORD) {
            return;
        }
        if (this.g.H.getValue() != NowCameraRecordEvent.RECORDING) {
            C1406860mbZ.LIZ(this.g.K.LIZIZ);
        } else {
            this.g.ml1(new ALambdaS919S0100000_35(this, 8));
            cancel();
        }
    }

    public final void LJFF() {
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n.setPivotX(r1.getWidth() / 2.0f);
        this.n.setPivotY(((r2.getHeight() + this.e.getTop()) + (this.e.getHeight() / 2.0f)) - this.n.getBottom());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS219S0100000_35(this, 1));
        valueAnimatorOfFloat.setInterpolator(new OvershootInterpolator());
        valueAnimatorOfFloat.setDuration(350L);
        ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat2.addUpdateListener(new AUListenerS219S0100000_35(this, 0));
        valueAnimatorOfFloat2.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat2.setDuration(350L);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.playTogether(valueAnimatorOfFloat, valueAnimatorOfFloat2);
        animatorSet.start();
    }

    @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$1", f = "NotesMomentAudioComponent.kt", i = {}, l = {224}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$1, reason: invalid class name */
    /* loaded from: classes54.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotesMomentAudioComponent.this.new AnonymousClass1(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                MutableStateFlow mutableStateFlow = C1773020w89.LJ;
                C00591 c00591 = new C00591(NotesMomentAudioComponent.this, null);
                this.label = 1;
                if (FlowKt.collectLatest(mutableStateFlow, c00591, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }

        @DebugMetadata(c = "com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$1$1", f = "NotesMomentAudioComponent.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00591 extends SuspendLambda implements Function2<C370590EYc, Continuation<? super Unit>, Object> {
            public int label;
            public final /* synthetic */ NotesMomentAudioComponent this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00591(NotesMomentAudioComponent notesMomentAudioComponent, Continuation<? super C00591> continuation) {
                super(2, continuation);
                this.this$0 = notesMomentAudioComponent;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new C00591(this.this$0, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(C370590EYc c370590EYc, Continuation<? super Unit> continuation) {
                return ((BaseContinuationImpl) create(c370590EYc, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label == 0) {
                    ResultKt.throwOnFailure(obj);
                    CameraLayoutCalculator cameraLayoutCalculator = C1773020w89.LIZ;
                    ImageView imageView = this.this$0.o;
                    CameraLayoutCalculator cameraLayoutCalculator2 = null;
                    if (imageView != null) {
                        ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                        if (layoutParams != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                            CameraLayoutCalculator cameraLayoutCalculator3 = C1773020w89.LIZ;
                            if (cameraLayoutCalculator3 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                                cameraLayoutCalculator3 = null;
                            }
                            marginLayoutParams.bottomMargin = cameraLayoutCalculator3.getAudioRecordCancelBtnBottomMargin();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, marginLayoutParams);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                    }
                    TextView textView = this.this$0.p;
                    if (textView != null) {
                        ViewGroup.LayoutParams layoutParams2 = textView.getLayoutParams();
                        if (layoutParams2 != null) {
                            ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                            CameraLayoutCalculator cameraLayoutCalculator4 = C1773020w89.LIZ;
                            if (cameraLayoutCalculator4 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("delegate");
                            } else {
                                cameraLayoutCalculator2 = cameraLayoutCalculator4;
                            }
                            marginLayoutParams2.bottomMargin = cameraLayoutCalculator2.getAudioRecordCancelTipBottomMargin();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView, marginLayoutParams2);
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
                        }
                    }
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        }
    }

    @Override // X.InterfaceC1772740w7h
    public final void LIZ(boolean z) {
        if (z) {
            if (!C1772870w7u.LJ(this.n) && this.e.getWidth() != 0 && this.e.getHeight() != 0) {
                C1772870w7u.LJIIL(this.n);
                LJFF();
            } else {
                C1771850w6G.LIZ("NotesMoment", "NotesMomentAudioComponent, show, fromCamera, notesMomentAudioBubble.isGone()");
                C1772870w7u.LIZLLL(this.n);
                C1772870w7u.LIZLLL(this.e);
                TimonTransmit.android_view_View_post(this.n, new Runnable() { // from class: X.0w7P
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws IllegalAccessException, IllegalArgumentException {
                        C1772870w7u.LJIIL(this.a.e);
                        this.a.e.onVisibilityAggregated(true);
                        C1772870w7u.LJIIL(this.a.n);
                        this.a.LJFF();
                    }
                });
            }
        } else if (C1772870w7u.LJ(this.n)) {
            C1772870w7u.LIZLLL(this.n);
            TimonTransmit.android_view_View_post(this.n, new Runnable() { // from class: X.0w7e
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LJ(true);
                }
            });
        } else {
            LJ(true);
        }
        NowShootViewModel nowShootViewModel = this.g;
        if (nowShootViewModel != null) {
            nowShootViewModel.K = C1406830mbW.LIZLLL;
            nowShootViewModel.G.setValue(NowCameraRecordEvent.IDLE);
        }
        this.n.LIZ();
    }

    public final void LIZJ(final boolean z) {
        ValueAnimator valueAnimator = this.G;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0w7L
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                float fLIZIZ;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                View view = this.a.c;
                boolean z2 = z;
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (z2) {
                        fLIZIZ = C1773020w89.LIZIZ() * (1 - fFloatValue);
                    } else {
                        fLIZIZ = C1773020w89.LIZIZ() * fFloatValue;
                    }
                    marginLayoutParams.bottomMargin = (int) fLIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    if (z) {
                        this.a.o.setAlpha(fFloatValue);
                        this.a.o.setScaleX(fFloatValue);
                        this.a.o.setScaleY(fFloatValue);
                        this.a.p.setAlpha(fFloatValue);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        });
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0w7O
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                Drawable drawable;
                NotesMomentAudioComponent notesMomentAudioComponent = this.a;
                View view = notesMomentAudioComponent.c;
                if (z) {
                    drawable = (Drawable) notesMomentAudioComponent.w.getValue();
                } else {
                    drawable = notesMomentAudioComponent.v;
                }
                view.setBackground(drawable);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0w7K
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                Drawable drawable;
                int iLIZIZ;
                NotesMomentAudioComponent notesMomentAudioComponent = this.a;
                View view = notesMomentAudioComponent.c;
                if (z) {
                    drawable = notesMomentAudioComponent.v;
                } else {
                    drawable = (Drawable) notesMomentAudioComponent.w.getValue();
                }
                view.setBackground(drawable);
                View view2 = this.a.c;
                ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                if (layoutParams != null) {
                    ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                    if (z) {
                        iLIZIZ = C1773020w89.LIZIZ();
                    } else {
                        iLIZIZ = 0;
                    }
                    marginLayoutParams.bottomMargin = iLIZIZ;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, marginLayoutParams);
                    if (z) {
                        this.a.o.setAlpha(0.0f);
                        this.a.o.setScaleX(0.0f);
                        this.a.o.setScaleY(0.0f);
                        this.a.p.setAlpha(0.0f);
                        return;
                    }
                    return;
                }
                throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            }
        });
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.start();
        this.G = valueAnimatorOfFloat;
    }

    public final void LIZLLL(final boolean z) {
        Pair pair;
        NowShootViewModel nowShootViewModel = this.g;
        if (nowShootViewModel != null && z == nowShootViewModel.B) {
            return;
        }
        if (z) {
            pair = TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.25f));
        } else {
            pair = TuplesKt.to(Float.valueOf(1.25f), Float.valueOf(1.0f));
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS193S0100000_6(this, 0));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(200L);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0BQX
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NotesMomentAudioComponent b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                float f;
                if (z) {
                    f = 1.25f;
                } else {
                    f = 1.0f;
                }
                this.b.o.setScaleX(f);
                this.b.o.setScaleY(f);
            }

            {
                this.b = this;
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void LJI(final boolean z) {
        Pair pair;
        Float fValueOf = Float.valueOf(1.0f);
        Float fValueOf2 = Float.valueOf(1.5f);
        if (z) {
            pair = TuplesKt.to(fValueOf, fValueOf2);
        } else {
            pair = TuplesKt.to(fValueOf2, fValueOf);
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((Number) pair.getFirst()).floatValue(), ((Number) pair.getSecond()).floatValue());
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS193S0100000_6(this, 1));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(250L);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0BQY
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NotesMomentAudioComponent b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                float f;
                if (z) {
                    f = 1.0f;
                } else {
                    f = 1.5f;
                }
                ImageView imageView = this.b.d;
                if (imageView != null) {
                    imageView.setScaleX(f);
                }
                ImageView imageView2 = this.b.d;
                if (imageView2 != null) {
                    imageView2.setScaleY(f);
                }
            }

            {
                this.b = this;
            }
        });
        valueAnimatorOfFloat.start();
    }

    public final void LJ(final boolean z) {
        TimeInterpolator linearInterpolator;
        long j;
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        ValueAnimator valueAnimator = this.F;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.n.setPivotX(r1.getWidth() / 2.0f);
        this.n.setPivotY(((r4.getHeight() + this.e.getTop()) + (this.e.getHeight() / 2.0f)) - this.n.getBottom());
        valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0mba
            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator animation) {
                float f;
                float f2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                Object animatedValue = animation.getAnimatedValue();
                Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                float fFloatValue = ((Float) animatedValue).floatValue();
                NotesMomentAudioBubble notesMomentAudioBubble = this.a.n;
                if (z) {
                    f = fFloatValue;
                } else {
                    f = 1 - fFloatValue;
                }
                notesMomentAudioBubble.setAlpha(f);
                NotesMomentAudioBubble notesMomentAudioBubble2 = this.a.n;
                if (z) {
                    f2 = 60 * (1 - fFloatValue);
                } else {
                    f2 = 60 * fFloatValue;
                }
                notesMomentAudioBubble2.setRotation(f2);
                if (!z && !booleanRef.element && fFloatValue > 0.6d) {
                    NowCameraStageViewModel nowCameraStageViewModel = this.a.h;
                    if (nowCameraStageViewModel != null) {
                        nowCameraStageViewModel.l.LJI(Unit.INSTANCE);
                    }
                    booleanRef.element = true;
                }
            }
        });
        if (z) {
            linearInterpolator = new OvershootInterpolator();
        } else {
            linearInterpolator = new LinearInterpolator();
        }
        valueAnimatorOfFloat.setInterpolator(linearInterpolator);
        if (z) {
            j = 350;
        } else {
            j = 250;
        }
        valueAnimatorOfFloat.setDuration(j);
        Intrinsics.checkNotNull(valueAnimatorOfFloat);
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0w7T
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
                C1772870w7u.LJIIL(this.a.n);
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0w7S
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NotesMomentAudioComponent b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
                if (z) {
                    C1772870w7u.LIZLLL(this.b.n);
                } else {
                    C1772870w7u.LJIIL(this.b.n);
                }
            }

            {
                this.b = this;
            }
        });
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener(this) { // from class: X.0mbb
            public DelegateAnimatorListener _d_p;
            public final /* synthetic */ NotesMomentAudioComponent b;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationRepeat(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationStart(Animator animator) {
            }

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animator) {
                NowCameraStageViewModel nowCameraStageViewModel;
                if (z) {
                    C1772870w7u.LJIIL(this.b.n);
                } else {
                    C1772870w7u.LIZLLL(this.b.n);
                }
                if (!z && !booleanRef.element && (nowCameraStageViewModel = this.b.h) != null) {
                    nowCameraStageViewModel.l.LJI(Unit.INSTANCE);
                }
            }

            {
                this.b = this;
            }
        });
        this.F = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        NowCameraStageViewModel nowCameraStageViewModel = this.h;
        if (nowCameraStageViewModel != null && nowCameraStageViewModel.Yk1() && C277470AnO.LIZ[event.ordinal()] == 1) {
            LJII();
        }
    }

    /* JADX WARN: Type inference failed for: r11v3, types: [com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$timer$1] */
    public NotesMomentAudioComponent(Context context, FragmentActivity activity, View notesMomentContentBg, ViewGroup notesMomentLayout, NowCameraPublishView publishView, ImageView imageView, SmartCircleImageView notesMomentImageView, LifecycleOwner lifecycleOwner, CoroutineScope coroutineScope, NowShootViewModel nowShootViewModel, NowCameraStageViewModel nowCameraStageViewModel, NowPublishViewModel nowPublishViewModel, C1771650w5w c1771650w5w, Pair<Integer, Integer> colors) {
        ImageView imageView2;
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData<TabIndexChangeEvent> mutableLiveData3;
        MutableLiveData mutableLiveData4;
        Triple<Integer, Integer, Integer> triple;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(notesMomentContentBg, "notesMomentContentBg");
        Intrinsics.checkNotNullParameter(notesMomentLayout, "notesMomentLayout");
        Intrinsics.checkNotNullParameter(publishView, "publishView");
        Intrinsics.checkNotNullParameter(notesMomentImageView, "notesMomentImageView");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        Intrinsics.checkNotNullParameter(colors, "colors");
        this.a = context;
        this.b = activity;
        this.c = notesMomentContentBg;
        this.d = imageView;
        this.e = notesMomentImageView;
        this.f = lifecycleOwner;
        this.g = nowShootViewModel;
        this.h = nowCameraStageViewModel;
        this.i = nowPublishViewModel;
        this.j = c1771650w5w;
        this.k = colors;
        if (c1771650w5w != null && (triple = c1771650w5w.g) != null) {
            imageView2 = (ImageView) activity.findViewById(triple.getFirst().intValue());
        } else {
            imageView2 = null;
        }
        this.l = imageView2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        FrameLayout frameLayout = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.f5237m = frameLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(notesMomentLayout, R.id.sfb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.n = (NotesMomentAudioBubble) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(publishView, R.id.sfi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.o = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(publishView, R.id.sfj);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        this.p = textView;
        this.q = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u7i);
        this.r = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u7h);
        this.s = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.u7k);
        this.f5238t = LazyKt__LazyJVMKt.lazy(new ALambdaS837S0100000_6(this, 0));
        float f = C1772500w7J.LJIJJ * context.getResources().getDisplayMetrics().density;
        this.u = f;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setCornerRadius(f);
        gradientDrawable.setColor(colors.getSecond().intValue());
        this.v = gradientDrawable;
        this.w = LazyKt__LazyJVMKt.lazy(new ALambdaS866S0100000_35(this, 13));
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614fe);
        this.x = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0614fd);
        this.y = iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22;
        ShapeDrawable shapeDrawable = new ShapeDrawable(new OvalShape());
        shapeDrawable.getPaint().setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f061500));
        this.z = shapeDrawable;
        ShapeDrawable shapeDrawable2 = new ShapeDrawable(new OvalShape());
        shapeDrawable2.getPaint().setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor22);
        this.A = shapeDrawable2;
        String string = context.getString(R.string.__res_0x7f112389);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.B = string;
        String string2 = context.getString(R.string.__res_0x7f11238a);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        this.C = string2;
        final long jLJIIIZ = (C1795780wir.LIZ().LJIIIIZZ().LJIIIZ() + 1) * 1000;
        this.D = new CountDownTimer(jLJIIIZ) { // from class: com.bytedance.alligator.tools.now.camera.notes.NotesMomentAudioComponent$timer$1
            public AsyncContext _async_context;

            @Override // android.os.CountDownTimer
            public final void onFinish() {
                boolean zReplay = CallbackContextCarrier.replay(this._async_context);
                try {
                    ThreadExtensionKt.LIZLLL(0L, new ALambdaS560S0200000_35(this, this.LIZ, 1));
                } finally {
                    CallbackContextCarrier.restore(zReplay);
                }
            }

            @Override // android.os.CountDownTimer
            public final void onTick(long j) {
                if (j <= 5000) {
                    NowShootViewModel nowShootViewModel2 = this.LIZ.g;
                    if (nowShootViewModel2 != null) {
                        nowShootViewModel2.A = true;
                    }
                    int iCeil = (int) Math.ceil(j / 1000.0d);
                    if (j == 0) {
                        onFinish();
                        C1772870w7u.LIZLLL(this.LIZ.p);
                    }
                    NotesMomentAudioComponent notesMomentAudioComponent = this.LIZ;
                    notesMomentAudioComponent.p.setText(notesMomentAudioComponent.a.getString(R.string.__res_0x7f116454, Integer.valueOf(iCeil)));
                }
            }
        };
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 27));
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, Dispatchers.getMain().getImmediate(), null, new AnonymousClass1(null), 2, null);
        if (nowShootViewModel != null) {
            nowShootViewModel.fl1(context, lifecycleOwner);
        }
        textView.setTextColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        textView.setText(string);
        lifecycleOwner.getLifecycle().addObserver(this);
        ATListenerS641S0100000_35 aTListenerS641S0100000_35 = new ATListenerS641S0100000_35(this, 0);
        if (nowShootViewModel != null && (mutableLiveData4 = nowShootViewModel.H) != null) {
            mutableLiveData4.observe(lifecycleOwner, new C284650Ayy(new ALambdaS919S0100000_35(this, 7)));
        }
        if (nowCameraStageViewModel != null && (mutableLiveData3 = nowCameraStageViewModel.i) != null) {
            mutableLiveData3.observe(lifecycleOwner, new C284650Ayy(new ALambdaS508S0200000_35(this, aTListenerS641S0100000_35, 1)));
        }
        if (nowShootViewModel != null && (mutableLiveData2 = nowShootViewModel.f5248J) != null) {
            mutableLiveData2.observe(lifecycleOwner, new C284650Ayy(new ALambdaS502S0200000_29(this, aTListenerS641S0100000_35, 1)));
        }
        if (nowCameraStageViewModel != null && (mutableLiveData = nowCameraStageViewModel.k) != null) {
            mutableLiveData.observe(lifecycleOwner, new C284650Ayy(new ALambdaS508S0200000_35(this, aTListenerS641S0100000_35, 2)));
        }
    }
}
