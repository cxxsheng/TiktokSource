package com.bytedance.android.ec.core.toolbox.rxanimation;

import Y.AActionS114S1100000_19;
import Y.AFunctionS482S0100000_51;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.ViewPropertyAnimator;
import android.view.animation.CycleInterpolator;
import android.view.animation.Interpolator;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.Completable;
import io.reactivex.CompletableEmitter;
import io.reactivex.CompletableOnSubscribe;
import io.reactivex.CompletableSource;
import io.reactivex.Observable;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S0410001_51;
import kotlin.jvm.internal.ALambdaS151S0400000_32;
import kotlin.jvm.internal.ALambdaS1S0300002_51;
import kotlin.jvm.internal.ALambdaS4S0311000_51;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS882S0100000_51;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes48.dex */
public final class RxViewAnimationExtensionKt {
    public static final int dpToPx(int i) {
        return (int) (i * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }

    public static final int pxToDp(int i) {
        return (int) (i / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }

    public static final float dpToPx(float f) {
        return f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static final Completable animate(final ViewPropertyAnimator viewPropertyAnimator) {
        Intrinsics.checkNotNullParameter(viewPropertyAnimator, "<this>");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.animate.3
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                RxViewAnimationExtensionKt.animate(viewPropertyAnimator, new ALambdaS882S0100000_51(it, 3));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public static final void animate(ViewPropertyAnimator viewPropertyAnimator, final Function0<Unit> function0) {
        viewPropertyAnimator.withEndAction(new Runnable() { // from class: X.0JZY
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Function0<Unit> function02 = function0;
                if (function02 != null) {
                    function02.invoke();
                }
            }
        }).start();
    }

    public static final Completable reverse(Completable completable, boolean z, Function0<? extends Completable> function0) {
        if (z) {
            completable = completable.andThen(function0.invoke());
        }
        Intrinsics.checkNotNullExpressionValue(completable, "run(...)");
        return completable;
    }

    public static final Completable heightToCompletable(final View view, final int i, final Long l, final Interpolator interpolator) {
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.heightToCompletable.1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getHeight(), RxViewAnimationExtensionKt.dpToPx(i));
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
                RxViewAnimationExtensionKt.start(valueAnimatorOfInt, l, interpolator, new ALambdaS882S0100000_51(it, 5), new ALambdaS885S0100000_1(view, 5));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public static final Completable widthToCompletable(final View view, final int i, final Long l, final Interpolator interpolator) {
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.widthToCompletable.1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(view.getWidth(), RxViewAnimationExtensionKt.dpToPx(i));
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
                RxViewAnimationExtensionKt.start(valueAnimatorOfInt, l, interpolator, new ALambdaS882S0100000_51(it, 9), new ALambdaS885S0100000_1(view, 6));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public static final Completable shake(final View view, final long j, final float f, final float f2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.shake.1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                long j2 = j;
                float f3 = f;
                float f4 = f2;
                viewPropertyAnimatorAnimate.setDuration(j2);
                viewPropertyAnimatorAnimate.setInterpolator(new CycleInterpolator(f3));
                viewPropertyAnimatorAnimate.translationX(-RxViewAnimationExtensionKt.dpToPx(f4));
                viewPropertyAnimatorAnimate.translationX(RxViewAnimationExtensionKt.dpToPx(f4));
                RxViewAnimationExtensionKt.animate(viewPropertyAnimatorAnimate, new ALambdaS878S0100000_47(it, 5));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public static final Completable start(final ValueAnimator valueAnimator, final Long l, final Interpolator interpolator, final Function1<Object, Unit> action) {
        Intrinsics.checkNotNullParameter(valueAnimator, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.start.2
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                RxViewAnimationExtensionKt.start(valueAnimator, l, interpolator, new ALambdaS882S0100000_51(it, 8), action);
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public static final Completable backgroundColorToCompletable(final View view, final int i, final int i2, final Long l, final Interpolator interpolator) {
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.backgroundColorToCompletable.1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ValueAnimator valueAnimatorOfObject = ValueAnimator.ofObject(new ArgbEvaluator(), Integer.valueOf(i), Integer.valueOf(i2));
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfObject, "ofObject(...)");
                RxViewAnimationExtensionKt.start(valueAnimatorOfObject, l, interpolator, new ALambdaS882S0100000_51(it, 4), new ALambdaS888S0100000_4(view, 11));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }

    public static final Completable fadeOut(View view, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return alpha(view, 0.0f, l, timeInterpolator, l2, z);
    }

    public static final Completable fadeIn(View view, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return alpha(view, 1.0f, l, timeInterpolator, l2, z);
    }

    public static final Completable press(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 300;
        }
        return scale(view, f, Long.valueOf(jLongValue / 2), timeInterpolator, l2, true);
    }

    public static final Completable height(View view, int i, Long l, Interpolator interpolator, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Integer.valueOf(view.getHeight())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS4S0311000_51(view, i, l, interpolator, z, 0), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable rangeFloatToCompletable(final Pair<Float, Float> pair, final Long l, final Interpolator interpolator, boolean z, final Function1<? super Float, Unit> action) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.rangeFloatToCompletable.1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(pair.getFirst().floatValue(), pair.getSecond().floatValue());
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfFloat, "ofFloat(...)");
                Long l2 = l;
                Interpolator interpolator2 = interpolator;
                ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(it, 6);
                final Function1<Float, Unit> function1 = action;
                RxViewAnimationExtensionKt.start(valueAnimatorOfFloat, l2, interpolator2, aLambdaS882S0100000_51, new Function1<Object, Unit>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.rangeFloatToCompletable.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object value) {
                        Float f;
                        Intrinsics.checkNotNullParameter(value, "value");
                        if ((value instanceof Float) && (f = (Float) value) != null) {
                            function1.invoke(Float.valueOf(f.floatValue()));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return reverse(completableCreate, z, new ALambdaS151S0400000_32((Pair) pair, (Pair<Float, Float>) l, (Long) interpolator, (Interpolator) action, (Function1<? super Float, Unit>) 0));
    }

    public static final Completable rangeIntToCompletable(final Pair<Integer, Integer> pair, final Long l, final Interpolator interpolator, boolean z, final Function1<? super Integer, Unit> action) {
        Intrinsics.checkNotNullParameter(pair, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.rangeIntToCompletable.1
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(pair.getFirst().intValue(), pair.getSecond().intValue());
                Intrinsics.checkNotNullExpressionValue(valueAnimatorOfInt, "ofInt(...)");
                Long l2 = l;
                Interpolator interpolator2 = interpolator;
                ALambdaS882S0100000_51 aLambdaS882S0100000_51 = new ALambdaS882S0100000_51(it, 7);
                final Function1<Integer, Unit> function1 = action;
                RxViewAnimationExtensionKt.start(valueAnimatorOfInt, l2, interpolator2, aLambdaS882S0100000_51, new Function1<Object, Unit>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.rangeIntToCompletable.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Object value) {
                        Integer num;
                        Intrinsics.checkNotNullParameter(value, "value");
                        if ((value instanceof Integer) && (num = (Integer) value) != null) {
                            function1.invoke(Integer.valueOf(num.intValue()));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
        if (z) {
            completableCreate = completableCreate.andThen(rangeIntToCompletable(TuplesKt.to(pair.getSecond(), pair.getFirst()), l, interpolator, false, action));
        }
        Intrinsics.checkNotNullExpressionValue(completableCreate, "run(...)");
        return completableCreate;
    }

    public static final void start(ValueAnimator valueAnimator, Long l, Interpolator interpolator, final Function0<Unit> function0, Function1<Object, Unit> function1) {
        if (l != null) {
            valueAnimator.setDuration(l.longValue());
        }
        if (interpolator != null) {
            valueAnimator.setInterpolator(interpolator);
        }
        valueAnimator.addUpdateListener(new AUListenerS192S0100000_4(function1, 1));
        if (function0 != null) {
            TimonTransmit.android_animation_Animator_addListener(valueAnimator, new AnimatorListenerAdapter() { // from class: X.03ah
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    super.onAnimationEnd(animation);
                    function0.invoke();
                }
            });
        }
        valueAnimator.start();
    }

    public static final Completable width(View view, int i, Long l, Interpolator interpolator, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Integer.valueOf(view.getWidth())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS4S0311000_51(view, i, l, interpolator, z, 1), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable backgroundColor(final View view, final int i, final int i2, final Long l, final Interpolator interpolator, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        return reverse(backgroundColorToCompletable(view, i, i2, l, interpolator), z, new Function0<Completable>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.backgroundColor.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Completable invoke() {
                return RxViewAnimationExtensionKt.backgroundColorToCompletable(view, i2, i, l, interpolator);
            }
        });
    }

    public static final Completable alpha(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getAlpha())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 0), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable rotation(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getRotation())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 1), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable rotationX(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getRotationX())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 2), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable rotationY(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getRotationY())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 3), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable scale(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(TuplesKt.to(Float.valueOf(view.getScaleX()), Float.valueOf(view.getScaleY()))).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 4), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable scaleX(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getScaleX())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 5), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable scaleY(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getScaleY())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 6), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable text(final TextView textView, final String text, final long j, final TimeInterpolator timeInterpolator, final Long l, final boolean z) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Completable completableFlatMapCompletable = Observable.just(textView.getText().toString()).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new Function1<String, CompletableSource>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.text.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CompletableSource invoke(String str) {
                final String defaultText = str;
                Intrinsics.checkNotNullParameter(defaultText, "defaultText");
                long j2 = 2;
                Completable completableAndThen = RxViewAnimationExtensionKt.fadeOut(textView, Long.valueOf(j / j2), timeInterpolator, l, false).doOnComplete(new AActionS114S1100000_19(textView, text, 0)).andThen(RxViewAnimationExtensionKt.fadeIn(textView, Long.valueOf(j / j2), timeInterpolator, 300L, false));
                Intrinsics.checkNotNullExpressionValue(completableAndThen, "andThen(...)");
                boolean z2 = z;
                final TextView textView2 = textView;
                final long j3 = j;
                final TimeInterpolator timeInterpolator2 = timeInterpolator;
                return RxViewAnimationExtensionKt.reverse(completableAndThen, z2, new Function0<Completable>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.text.1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Completable invoke() {
                        TextView textView3 = textView2;
                        String str2 = defaultText;
                        Intrinsics.checkNotNull(str2);
                        return RxViewAnimationExtensionKt.text(textView3, str2, j3, timeInterpolator2, null, false);
                    }
                });
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable translationX(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getTranslationX())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 7), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable translationY(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getTranslationY())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 8), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable x(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getX())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 9), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable y(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getY())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 10), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable z(View view, float f, Long l, TimeInterpolator timeInterpolator, Long l2, boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(Float.valueOf(view.getZ())).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new ALambdaS0S0410001_51(view, f, l, timeInterpolator, l2, z, 11), 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable translation(final View view, final float f, final float f2, final Long l, final TimeInterpolator timeInterpolator, final Long l2, final boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(TuplesKt.to(Float.valueOf(view.getTranslationX()), Float.valueOf(view.getTranslationY()))).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new Function1<Pair<? extends Float, ? extends Float>, CompletableSource>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.translation.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CompletableSource invoke(Pair<? extends Float, ? extends Float> pair) {
                Pair<? extends Float, ? extends Float> pair2 = pair;
                Intrinsics.checkNotNullParameter(pair2, "<destruct>");
                return RxViewAnimationExtensionKt.reverse(RxViewAnimationExtensionKt.animate(view, null, Float.valueOf(f), Float.valueOf(f2), null, null, null, null, null, null, null, null, l, timeInterpolator, l2), z, new ALambdaS1S0300002_51(view, pair2.getFirst().floatValue(), pair2.getSecond().floatValue(), l, timeInterpolator, 1));
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable xyz(final View view, final Float f, final Float f2, final Float f3, final Long l, final TimeInterpolator timeInterpolator, final Long l2, final boolean z) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableFlatMapCompletable = Observable.just(new Triple(Float.valueOf(view.getX()), Float.valueOf(view.getY()), Float.valueOf(view.getZ()))).flatMapCompletable(new AFunctionS482S0100000_51((Function1) new Function1<Triple<? extends Float, ? extends Float, ? extends Float>, CompletableSource>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.xyz.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ CompletableSource invoke(Triple<? extends Float, ? extends Float, ? extends Float> triple) {
                Triple<? extends Float, ? extends Float, ? extends Float> triple2 = triple;
                Intrinsics.checkNotNullParameter(triple2, "<destruct>");
                final float fFloatValue = triple2.getFirst().floatValue();
                final float fFloatValue2 = triple2.getSecond().floatValue();
                final float fFloatValue3 = triple2.getThird().floatValue();
                Completable completableAnimate = RxViewAnimationExtensionKt.animate(view, null, null, null, null, null, null, null, null, f, f2, f3, l, timeInterpolator, l2);
                boolean z2 = z;
                final View view2 = view;
                final Long l3 = l;
                final TimeInterpolator timeInterpolator2 = timeInterpolator;
                return RxViewAnimationExtensionKt.reverse(completableAnimate, z2, new Function0<Completable>() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.xyz.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // kotlin.jvm.functions.Function0
                    public /* bridge */ /* synthetic */ Completable invoke() {
                        return RxViewAnimationExtensionKt.xyz(view2, Float.valueOf(fFloatValue), Float.valueOf(fFloatValue2), Float.valueOf(fFloatValue3), l3, timeInterpolator2, null, false);
                    }
                });
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public static final Completable animate(final View view, final Float f, final Float f2, final Float f3, final Float f4, final Float f5, final Float f6, final Float f7, final Float f8, final Float f9, final Float f10, final Float f11, final Long l, final TimeInterpolator timeInterpolator, final Long l2) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Completable completableCreate = Completable.create(new CompletableOnSubscribe() { // from class: com.bytedance.android.ec.core.toolbox.rxanimation.RxViewAnimationExtensionKt.animate.2
            @Override // io.reactivex.CompletableOnSubscribe
            public final void subscribe(CompletableEmitter it) {
                Intrinsics.checkNotNullParameter(it, "it");
                ViewPropertyAnimator viewPropertyAnimatorAnimate = view.animate();
                Float f12 = f;
                Float f13 = f2;
                Float f14 = f3;
                Float f15 = f4;
                Float f16 = f5;
                Float f17 = f6;
                Float f18 = f7;
                Float f19 = f8;
                Float f20 = f9;
                Float f21 = f10;
                Float f22 = f11;
                Long l3 = l;
                TimeInterpolator timeInterpolator2 = timeInterpolator;
                Long l4 = l2;
                if (f12 != null) {
                    viewPropertyAnimatorAnimate.alpha(f12.floatValue());
                }
                if (f13 != null) {
                    viewPropertyAnimatorAnimate.translationX(RxViewAnimationExtensionKt.dpToPx(f13.floatValue()));
                }
                if (f14 != null) {
                    viewPropertyAnimatorAnimate.translationY(RxViewAnimationExtensionKt.dpToPx(f14.floatValue()));
                }
                if (f15 != null) {
                    viewPropertyAnimatorAnimate.scaleX(f15.floatValue());
                }
                if (f16 != null) {
                    viewPropertyAnimatorAnimate.scaleY(f16.floatValue());
                }
                if (f17 != null) {
                    viewPropertyAnimatorAnimate.rotation(f17.floatValue());
                }
                if (f18 != null) {
                    viewPropertyAnimatorAnimate.rotationX(f18.floatValue());
                }
                if (f19 != null) {
                    viewPropertyAnimatorAnimate.rotationY(f19.floatValue());
                }
                if (f20 != null) {
                    viewPropertyAnimatorAnimate.x(f20.floatValue());
                }
                if (f21 != null) {
                    viewPropertyAnimatorAnimate.x(f21.floatValue());
                }
                if (f22 != null) {
                    viewPropertyAnimatorAnimate.x(f22.floatValue());
                }
                if (l3 != null) {
                    viewPropertyAnimatorAnimate.setDuration(l3.longValue());
                }
                if (timeInterpolator2 != null) {
                    viewPropertyAnimatorAnimate.setInterpolator(timeInterpolator2);
                }
                if (l4 != null) {
                    viewPropertyAnimatorAnimate.setStartDelay(l4.longValue());
                }
                Intrinsics.checkNotNullExpressionValue(viewPropertyAnimatorAnimate, "apply(...)");
                RxViewAnimationExtensionKt.animate(viewPropertyAnimatorAnimate, new ALambdaS878S0100000_47(it, 4));
            }
        });
        Intrinsics.checkNotNullExpressionValue(completableCreate, "create(...)");
        return completableCreate;
    }
}
