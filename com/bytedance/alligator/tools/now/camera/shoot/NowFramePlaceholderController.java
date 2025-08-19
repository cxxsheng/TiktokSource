package com.bytedance.alligator.tools.now.camera.shoot;

import X.C1771850w6G;
import X.C1772870w7u;
import X.C918803bj;
import X.InterfaceC1770840w4d;
import X.InterfaceC1770860w4f;
import Y.AConsumerS122S0100000_35;
import Y.AUListenerS189S0100000_1;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.alligator.tools.now.camera.enums.NowCameraFacing;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.utils.ThreadExtensionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS919S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes30.dex */
public final class NowFramePlaceholderController implements InterfaceC1770840w4d {
    public ImageView a;
    public Bitmap b;
    public Bitmap c;
    public Disposable d;
    public Disposable e;
    public InterfaceC1770860w4f f;

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceSecondaryFrame, bitmap=");
        sb.append((Object) null);
        sb.append(" isRecycled=");
        sb.append((Object) null);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        new ALambdaS560S0200000_35(this, (Bitmap) null, 10).invoke();
    }

    public final void LIZIZ(boolean z) {
        C1771850w6G.LJII("hideFrameHolder");
        if (z) {
            ImageView imageView = this.a;
            if (imageView != null) {
                C918803bj.LIZ(imageView);
                return;
            }
            return;
        }
        ImageView imageView2 = this.a;
        if (imageView2 == null) {
            return;
        }
        C1772870w7u.LIZLLL(imageView2);
    }

    public final void LIZJ(Bitmap bitmap) {
        Boolean boolValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("replaceLastFrame, bitmap=");
        sb.append(bitmap);
        sb.append(" isRecycled=");
        if (bitmap != null) {
            boolValueOf = Boolean.valueOf(bitmap.isRecycled());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        ALambdaS560S0200000_35 aLambdaS560S0200000_35 = new ALambdaS560S0200000_35(this, bitmap, 9);
        if (this.a != null && !Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()))) {
            ThreadExtensionKt.LIZLLL(0L, aLambdaS560S0200000_35);
        } else {
            aLambdaS560S0200000_35.invoke();
        }
    }

    public final void LJ(boolean z) {
        Animator animator;
        C1771850w6G.LJII("showFrameHolder");
        if (z) {
            final ImageView imageView = this.a;
            if (imageView != null) {
                if (imageView.getVisibility() == 0) {
                    imageView.setAlpha(1.0f);
                    return;
                }
                if (imageView.getTag(R.id.akx) != null) {
                    return;
                }
                Object tag = imageView.getTag(R.id.aks);
                if ((tag instanceof Animator) && (animator = (Animator) tag) != null) {
                    animator.end();
                }
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                imageView.setTag(R.id.akx, valueAnimatorOfFloat);
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS189S0100000_1((View) imageView, 393));
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.04WR
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                        imageView.setAlpha(0.0f);
                        imageView.setVisibility(0);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0w54
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator2) {
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator2) {
                        imageView.setTag(R.id.akx, null);
                    }
                });
                valueAnimatorOfFloat.setDuration(80L);
                valueAnimatorOfFloat.start();
                return;
            }
            return;
        }
        ImageView imageView2 = this.a;
        if (imageView2 == null) {
            return;
        }
        C1772870w7u.LJIIL(imageView2);
    }

    @Override // X.InterfaceC1770840w4d
    public final void LIZ(long j, long j2, boolean z, final boolean z2) {
        boolean z3;
        final long jMax = j2;
        final InterfaceC1770860w4f interfaceC1770860w4f = this.f;
        if (interfaceC1770860w4f == null) {
            return;
        }
        if (this.b == null && this.c == null) {
            z3 = false;
        } else {
            z3 = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showUntilNextFrame lastFrameBitmap null=");
        sb.append(!z3);
        sb.append(" imgMinDuration=");
        sb.append(j);
        C1771850w6G.LJII(StringBuilderCache.release(sb));
        if (z) {
            if (!z3) {
                return;
            }
        } else {
            if (z3) {
            }
            ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowFramePlaceholderController$showFrameUntilNextFrame$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Unit invoke() {
                    this.this$0.LJ(z2);
                    Disposable disposable = this.this$0.d;
                    if (disposable != null) {
                        disposable.dispose();
                    }
                    NowFramePlaceholderController nowFramePlaceholderController = this.this$0;
                    Observable<NowCameraFacing> observableTake = interfaceC1770860w4f.LIZ().take(1L);
                    long j3 = jMax;
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    nowFramePlaceholderController.d = observableTake.delay(j3, timeUnit).timeout(1000L, timeUnit).onErrorReturnItem(NowCameraFacing.Rear).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this.this$0, 64), 2), new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this.this$0, 65), 2));
                    return Unit.INSTANCE;
                }
            });
        }
        jMax = Math.max(jMax, j);
        ThreadExtensionKt.LIZLLL(0L, new Function0<Unit>() { // from class: com.bytedance.alligator.tools.now.camera.shoot.NowFramePlaceholderController$showFrameUntilNextFrame$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                this.this$0.LJ(z2);
                Disposable disposable = this.this$0.d;
                if (disposable != null) {
                    disposable.dispose();
                }
                NowFramePlaceholderController nowFramePlaceholderController = this.this$0;
                Observable<NowCameraFacing> observableTake = interfaceC1770860w4f.LIZ().take(1L);
                long j3 = jMax;
                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                nowFramePlaceholderController.d = observableTake.delay(j3, timeUnit).timeout(1000L, timeUnit).onErrorReturnItem(NowCameraFacing.Rear).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this.this$0, 64), 2), new AConsumerS122S0100000_35(new ALambdaS919S0100000_35(this.this$0, 65), 2));
                return Unit.INSTANCE;
            }
        });
    }
}
