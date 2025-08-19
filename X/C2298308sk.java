package X;

import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.util.TypedValue;
import android.view.ViewGroup;
import android.view.animation.Interpolator;
import android.widget.FrameLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.08sk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2298308sk extends AbstractC2295308sG {
    public final FrameLayout o;
    public final DuxTextView p;
    public final DuxImageView q;
    public boolean r;
    public AnimatorSet s;

    /* renamed from: t, reason: collision with root package name */
    public final Interpolator f1297t;

    public final void LJFF() {
        if (!this.r) {
            AnimatorSet animatorSet = this.s;
            if (animatorSet != null) {
                animatorSet.cancel();
            }
            this.o.setVisibility(0);
            this.p.setVisibility(0);
            this.q.setVisibility(0);
            DuxImageView duxImageView = this.q;
            ViewGroup.LayoutParams layoutParams = duxImageView.getLayoutParams();
            layoutParams.width = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
            this.q.setScaleX(1.0f);
            this.q.setScaleY(1.0f);
            this.q.setAlpha(0.0f);
            this.p.setAlpha(1.0f);
            return;
        }
        this.o.setVisibility(8);
    }

    @Override // X.AbstractC2295308sG
    public final void LIZLLL(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        this.r = z;
        this.p.getPaint().setFakeBoldText(true);
        LJFF();
    }

    @Override // X.AbstractC2295308sG
    public final void LJ(int i) {
        if (!this.r && (i == 1 || i == 2)) {
            this.r = true;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
            valueAnimatorOfFloat.setDuration(300L);
            valueAnimatorOfFloat.setInterpolator(this.f1297t);
            valueAnimatorOfFloat.addUpdateListener(new AUListenerS192S0100000_4(this, 118));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.08sm
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.p.setVisibility(8);
                }
            });
            float f = 18;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 34, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            valueAnimatorOfInt.setDuration(300L);
            valueAnimatorOfInt.setInterpolator(this.f1297t);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, BuildConfig.VERSION_CODE));
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(200L);
            valueAnimatorOfFloat2.setInterpolator(this.f1297t);
            valueAnimatorOfFloat2.setStartDelay(2000L);
            valueAnimatorOfFloat2.addUpdateListener(new AUListenerS192S0100000_4(this, 119));
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
            valueAnimatorOfInt2.setDuration(300L);
            valueAnimatorOfInt2.setInterpolator(this.f1297t);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(this, 120));
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfInt2, new AnimatorListenerAdapter() { // from class: X.08sl
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    this.a.q.setVisibility(8);
                }
            });
            AnimatorSet animatorSet = new AnimatorSet();
            this.s = animatorSet;
            animatorSet.playSequentially(valueAnimatorOfFloat, valueAnimatorOfInt, valueAnimatorOfFloat2, valueAnimatorOfInt2);
            AnimatorSet animatorSet2 = this.s;
            if (animatorSet2 != null) {
                animatorSet2.start();
                return;
            }
            return;
        }
        if (i != 0) {
            return;
        }
        this.r = false;
        LJFF();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2298308sk(Context mContext, FrameLayout followView, String mEventType, String mEnterMethod, Integer num, Function0 onFollow, int i, int i2, String fromPage) {
        super(mContext, mEventType, mEnterMethod, followView, num, onFollow, i, i2, fromPage);
        Intrinsics.checkNotNullParameter(mContext, "mContext");
        Intrinsics.checkNotNullParameter(followView, "followView");
        Intrinsics.checkNotNullParameter(mEventType, "mEventType");
        Intrinsics.checkNotNullParameter(mEnterMethod, "mEnterMethod");
        Intrinsics.checkNotNullParameter(onFollow, "onFollow");
        Intrinsics.checkNotNullParameter(fromPage, "fromPage");
        this.o = followView;
        this.p = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followView, R.id.n8i);
        this.q = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(followView, R.id.n8h);
        Interpolator interpolatorCreate = PathInterpolatorCompat.create(0.25f, 0.1f, 0.25f, 1.0f);
        Intrinsics.checkNotNullExpressionValue(interpolatorCreate, "create(...)");
        this.f1297t = interpolatorCreate;
    }
}
