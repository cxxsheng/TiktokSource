package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.drawable.Drawable;
import android.os.Vibrator;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.exview.ExViewStub;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0MEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569360MEp extends ExViewStub implements InterfaceC1725340utF<C1725270ut8> {
    public TickleAnimView a;
    public final Set<InterfaceC569380MEr> b;
    public boolean c;
    public final String d;

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final int layoutDesc() {
        return R.layout.__res_0x7f0d1c90;
    }

    @Override // X.InterfaceC1725340utF
    public final String getTag() {
        return this.d;
    }

    @Override // X.InterfaceC1725340utF
    public final void stop() {
        if (hasInflate()) {
            LIZLLL();
        }
    }

    public final void LIZLLL() {
        LottieAnimationView lottieAnimationView;
        Animator animator;
        Animator animator2;
        TickleAnimView tickleAnimView = this.a;
        if (tickleAnimView != null) {
            Vibrator vibratorLIZ = C559490LqC.LIZ();
            if (vibratorLIZ != null) {
                vibratorLIZ.cancel();
            }
            tickleAnimView.LIZIZ(0.0f, true);
            Animator animator3 = tickleAnimView.d;
            if (animator3 != null && animator3.isRunning() && (animator2 = tickleAnimView.d) != null) {
                animator2.cancel();
            }
            tickleAnimView.d = null;
            Animator animator4 = tickleAnimView.c;
            if (animator4 != null && animator4.isRunning() && (animator = tickleAnimView.c) != null) {
                animator.cancel();
            }
            tickleAnimView.c = null;
            LottieAnimationView lottieAnimationView2 = tickleAnimView.b;
            if (lottieAnimationView2 != null && lottieAnimationView2.isAnimating() && (lottieAnimationView = tickleAnimView.b) != null) {
                lottieAnimationView.cancelAnimation();
            }
        }
        LIZJ(true);
    }

    @Override // X.InterfaceC1725340utF
    public final boolean LIZIZ(InterfaceC1725230ut4 source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return source instanceof C1725270ut8;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub
    public final void init(View parentView) {
        TickleAnimView tickleAnimView;
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        if (parentView instanceof TickleAnimView) {
            tickleAnimView = (TickleAnimView) parentView;
        } else {
            tickleAnimView = null;
        }
        this.a = tickleAnimView;
    }

    @Override // com.ss.android.ugc.exview.ExViewStub, android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        super.onViewDetachedFromWindow(v);
        LIZLLL();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C569360MEp(ViewStub viewStub) {
        super(viewStub);
        Intrinsics.checkNotNullParameter(viewStub, "viewStub");
        this.b = new LinkedHashSet();
        this.d = "TickleEmojiAnimPlayer";
    }

    public final void LIZJ(boolean z) {
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callbackStop playing:");
        sb.append(this.c);
        IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (this.c) {
            this.c = false;
            Iterator<InterfaceC569380MEr> it = this.b.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(z);
            }
        }
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        TickleAnimView tickleAnimView = this.a;
        if (tickleAnimView != null) {
            tickleAnimView.f = i;
        }
    }

    /* JADX WARN: Type inference failed for: r0v48, types: [X.0MEn] */
    @Override // X.InterfaceC1725340utF
    public final void LIZ(InterfaceC1725230ut4 interfaceC1725230ut4, boolean z) {
        boolean z2;
        final boolean z3;
        float f;
        C1725270ut8 t2 = (C1725270ut8) interfaceC1725230ut4;
        Intrinsics.checkNotNullParameter(t2, "t");
        IMModuleTag iMModuleTag = IMModuleTag.IM_TICKLE;
        IMLog2.LJIIJ(iMModuleTag, "TickleEmojiAnimPlayer play", null);
        tryInflate();
        final TickleAnimView tickleAnimView = this.a;
        if (tickleAnimView != null) {
            C1725470utS state = t2.LIZ;
            ALambdaS844S0100000_13 aLambdaS844S0100000_13 = new ALambdaS844S0100000_13(this, 290);
            Intrinsics.checkNotNullParameter(state, "state");
            tickleAnimView.g = aLambdaS844S0100000_13;
            tickleAnimView.h = state;
            final View view = state.LIZIZ;
            Context context = tickleAnimView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            String str = state.LJII;
            Drawable realDrawable = EmojiServiceProxy.get().getSmartAdapter().getRealDrawable(context, str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getEmojiDrawable emoji: ");
            sb.append(str);
            sb.append("  drawable exist: ");
            if (realDrawable != null) {
                z2 = true;
            } else {
                z2 = false;
            }
            sb.append(z2);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
            if (realDrawable == null) {
                tickleAnimView.LIZ(view, true);
            } else {
                if (state.LIZ != 2) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), tickleAnimView.j);
                    tickleAnimView.j = new ViewTreeObserver.OnGlobalLayoutListener(view, tickleAnimView) { // from class: X.0MEn
                        public final float a;
                        public final int[] b;
                        public final /* synthetic */ View c;
                        public final /* synthetic */ TickleAnimView d;

                        @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
                        public final void onGlobalLayout() {
                            if (this.d.f != 0) {
                                return;
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(this.c, this.b);
                            this.d.LIZIZ(this.b[1] - this.a, false);
                        }

                        {
                            this.c = view;
                            this.d = tickleAnimView;
                            int[] iArr = new int[2];
                            this.b = iArr;
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                            this.a = iArr[1];
                        }
                    };
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), tickleAnimView.j);
                }
                tickleAnimView.LIZJ(false);
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                int i = iArr[0];
                int i2 = iArr[1];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(tickleAnimView, iArr);
                int i3 = iArr[0];
                int i4 = iArr[1];
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("parentScreenY :");
                sb2.append(i4);
                sb2.append(" parentScreenX: ");
                sb2.append(i3);
                IMLog2.LIZ(iMModuleTag, StringBuilderCache.release(sb2), null);
                int i5 = i2 - i4;
                if (i <= UIUtils.getScreenWidth(tickleAnimView.getContext()) / 2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                if (tickleAnimView.a == null) {
                    ImageView imageView = new ImageView(tickleAnimView.getContext());
                    tickleAnimView.a = imageView;
                    tickleAnimView.addView(imageView, new FrameLayout.LayoutParams(TickleAnimView.n, TickleAnimView.o));
                }
                final ImageView imageView2 = tickleAnimView.a;
                if (imageView2 != null) {
                    imageView2.setImageDrawable(realDrawable);
                    ViewExtensionsKt.LJIIIIZZ(imageView2);
                    int width = view.getWidth() / 4;
                    if (z3) {
                        width *= 3;
                    }
                    final float f2 = i + width;
                    float f3 = i5;
                    final float height = (view.getHeight() / 4.0f) + f3;
                    int i6 = TickleAnimView.p;
                    if (!z3) {
                        i6 = -i6;
                    }
                    int i7 = TickleAnimView.q;
                    if (!z3) {
                        i7 = -i7;
                    }
                    float f4 = i6 + f2;
                    float f5 = i7 + height;
                    float f6 = TickleAnimView.s;
                    if (z3) {
                        f = f6 + f2;
                    } else {
                        f = f2 - f6;
                        f3 = f5;
                    }
                    Path path = new Path();
                    path.moveTo(f4, f5);
                    path.quadTo(f, f3 - TickleAnimView.r, f2, height);
                    final PathMeasure pathMeasure = new PathMeasure(path, false);
                    final float[] fArr = new float[2];
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, pathMeasure.getLength());
                    valueAnimatorOfFloat.setDuration(330L);
                    valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
                    valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0MEq
                        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                        public final void onAnimationUpdate(ValueAnimator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            Object animatedValue = animator.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                            float fFloatValue = ((Float) animatedValue).floatValue();
                            pathMeasure.getPosTan(fFloatValue, fArr, null);
                            float length = ((fFloatValue / pathMeasure.getLength()) * 0.5f) + 0.5f;
                            imageView2.setX(fArr[0] - (r2.getWidth() / 2.0f));
                            imageView2.setY(fArr[1] - (r2.getHeight() / 2.0f));
                            imageView2.setScaleX(length);
                            imageView2.setScaleY(length);
                            imageView2.getScaleType();
                        }
                    });
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0MEl
                        public DelegateAnimatorListener _d_p;
                        public boolean a;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            this.a = true;
                            imageView2.setScaleX(1.0f);
                            imageView2.setScaleY(1.0f);
                            ViewExtensionsKt.makeGone(imageView2);
                        }

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            super.onAnimationStart(animation);
                            this.a = false;
                            imageView2.setScaleX(0.5f);
                            imageView2.setScaleY(0.5f);
                        }

                        /* JADX WARN: Removed duplicated region for block: B:12:0x0061  */
                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void onAnimationEnd(android.animation.Animator r20) {
                            /*
                                r19 = this;
                                java.lang.String r0 = "animation"
                                r1 = r20
                                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
                                r4 = r19
                                boolean r0 = r4.a
                                if (r0 == 0) goto Le
                                return
                            Le:
                                com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView r1 = r2
                                r0 = 0
                                r1.c = r0
                                android.widget.ImageView r0 = r1
                                r1 = 1065353216(0x3f800000, float:1.0)
                                r0.setScaleX(r1)
                                android.widget.ImageView r0 = r1
                                r0.setScaleY(r1)
                                com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView r2 = r2
                                android.view.View r1 = r3
                                r0 = 0
                                r2.LIZ(r1, r0)
                                com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView r10 = r2
                                boolean r11 = r4
                                float r8 = r5
                                float r9 = r6
                                r10.getClass()
                                kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings.IMTickleLottieAnimSafeSwitch.LIZ
                                java.lang.Object r0 = r0.getValue()
                                java.lang.Boolean r0 = (java.lang.Boolean) r0
                                boolean r0 = r0.booleanValue()
                                if (r0 == 0) goto L5b
                                X.0utS r7 = r10.h
                                if (r7 != 0) goto L6a
                                com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_TICKLE
                                java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                                java.lang.String r0 = "playEmojiBoomAnim failed state is "
                                r1.append(r0)
                                X.0utS r0 = r10.h
                                r1.append(r0)
                                java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                                com.ss.android.ugc.aweme.im.service.utils.IMLog2.LIZJ(r2, r0)
                            L5b:
                                com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView r0 = r2
                                kotlin.jvm.functions.Function0<kotlin.Unit> r0 = r0.g
                                if (r0 == 0) goto L64
                                r0.invoke()
                            L64:
                                android.widget.ImageView r0 = r1
                                com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r0)
                                return
                            L6a:
                                com.airbnb.lottie.LottieAnimationView r0 = r10.b
                                if (r0 != 0) goto L85
                                com.airbnb.lottie.LottieAnimationView r3 = new com.airbnb.lottie.LottieAnimationView
                                android.content.Context r0 = r10.getContext()
                                r3.<init>(r0)
                                r10.b = r3
                                android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
                                int r1 = com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView.k
                                int r0 = com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView.l
                                r2.<init>(r1, r0)
                                r10.addView(r3, r2)
                            L85:
                                com.airbnb.lottie.LottieAnimationView r6 = r10.b
                                if (r6 == 0) goto L5b
                                com.bytedance.dux.tools.ViewExtensionsKt.makeGone(r6)
                                kotlinx.coroutines.CoroutineScope r13 = r10.i
                                r12 = 0
                                com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView$playEmojiBoomAnim$1 r5 = new com.ss.android.ugc.aweme.im.business.chat.feature.fullscreenemoji.tickle.TickleAnimView$playEmojiBoomAnim$1
                                r5.<init>(r6, r7, r8, r9, r10, r11, r12)
                                r17 = 3
                                r14 = r12
                                r15 = r12
                                r16 = r5
                                r18 = r12
                                kotlinx.coroutines.BuildersKt.launch$default(r13, r14, r15, r16, r17, r18)
                                goto L64
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.C569320MEl.onAnimationEnd(android.animation.Animator):void");
                        }
                    });
                    valueAnimatorOfFloat.start();
                    tickleAnimView.c = valueAnimatorOfFloat;
                }
            }
        }
        IMLog2.LIZ(iMModuleTag, "callbackStart", null);
        this.c = true;
        Iterator<InterfaceC569380MEr> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().LIZ(t2, 0);
        }
    }

    @Override // X.InterfaceC1725340utF
    public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        TickleAnimView tickleAnimView = this.a;
        if (tickleAnimView != null) {
            C1725470utS c1725470utS = tickleAnimView.h;
            if (c1725470utS != null && c1725470utS.LIZ == 2) {
                return;
            }
            float f = tickleAnimView.e - i2;
            tickleAnimView.e = f;
            tickleAnimView.LIZIZ(f, false);
        }
    }
}
