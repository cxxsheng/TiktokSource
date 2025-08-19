package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PointF;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.193z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215208193z extends AnonymousClass1942 {
    public Animator LIZLLL;

    @Override // X.AnonymousClass1941
    public final boolean LIZIZ() {
        return this.LIZ.LJFF();
    }

    @Override // X.AnonymousClass1941
    public final void LIZ() {
        this.LIZ.LJFF();
        this.LIZ.LJI("egg");
        Runnable runnable = new Runnable() { // from class: X.193x
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                float startDuration;
                int width;
                int height;
                PointF pointF;
                int angle;
                float size;
                long j;
                AwemePlayFunModel awemePlayFunModel = this.a.LIZ.LIZLLL;
                if (awemePlayFunModel != null) {
                    startDuration = awemePlayFunModel.getStartDuration();
                } else {
                    startDuration = 0.0f;
                }
                float f = startDuration * 1000;
                AnonymousClass1940 anonymousClass1940 = new AnonymousClass1940();
                anonymousClass1940.LIZ = f;
                C215208193z c215208193z = this.a;
                if (awemePlayFunModel == null) {
                    c215208193z.getClass();
                    pointF = new PointF(0.0f, 0.0f);
                } else {
                    ViewParent parent = c215208193z.LIZ.LIZ.getParent();
                    Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.ViewGroup");
                    ViewGroup viewGroup = (ViewGroup) parent;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup, 0);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() > viewGroup.getWidth()) {
                        width = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() - viewGroup.getWidth()) / 2;
                    } else {
                        width = 0;
                    }
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() > viewGroup.getHeight()) {
                        height = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() - viewGroup.getHeight()) / 2;
                    } else {
                        height = 0;
                    }
                    int i = c215208193z.LIZ.LIZIZ.LIZ;
                    float width2 = (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getWidth() * awemePlayFunModel.getPositionX()) - width;
                    float f2 = i / 2;
                    pointF = new PointF(width2 - f2, ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getHeight() * awemePlayFunModel.getPositionY()) - height) - f2);
                }
                anonymousClass1940.LIZIZ = pointF.x;
                anonymousClass1940.LIZJ = pointF.y;
                C215208193z c215208193z2 = this.a;
                C194B c194b = c215208193z2.LIZ.LIZIZ;
                float f3 = c194b.LIZJ;
                float fLIZ = c194b.LIZIZ - C194D.LIZ(r10.LIZ);
                View view = c215208193z2.LIZ.LJIIIZ;
                if (view != null) {
                    int iLIZ = C194D.LIZ(view);
                    AppContextManager appContextManager = AppContextManager.INSTANCE;
                    float fDip2Px = c215208193z2.LIZ.LIZIZ.LIZ + fLIZ + UIUtils.dip2Px(appContextManager.getApplicationContext(), 32.0f);
                    float f4 = iLIZ;
                    if (f4 < fDip2Px) {
                        fLIZ = (fLIZ - (fDip2Px - f4)) - UIUtils.dip2Px(appContextManager.getApplicationContext(), 10.0f);
                    }
                }
                PointF pointF2 = new PointF(f3, fLIZ);
                anonymousClass1940.LJFF = pointF2.x;
                anonymousClass1940.LJI = pointF2.y;
                if (awemePlayFunModel != null) {
                    angle = awemePlayFunModel.getAngle();
                } else {
                    angle = 0;
                }
                anonymousClass1940.LJ = angle;
                if (awemePlayFunModel != null) {
                    size = awemePlayFunModel.getSize();
                } else {
                    size = 0.0f;
                }
                anonymousClass1940.LIZLLL = size;
                AnonymousClass1947 animParams = anonymousClass1940.LIZ();
                this.a.LIZ.LIZIZ.getClass();
                C215208193z c215208193z3 = this.a;
                C215201193s c215201193s = c215208193z3.LIZ;
                FrameLayout target = c215201193s.LJFF;
                C194B playFunParam = c215201193s.LIZIZ;
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(playFunParam, "playFunParam");
                Intrinsics.checkNotNullParameter(animParams, "animParams");
                target.setPivotX(playFunParam.LIZ / 2.0f);
                target.setPivotY(playFunParam.LIZ / 2.0f);
                target.setTranslationX(animParams.LIZIZ);
                target.setTranslationY(animParams.LIZJ);
                target.setScaleX(animParams.LIZLLL);
                target.setScaleY(animParams.LIZLLL);
                target.setRotation(animParams.LJ);
                Path path = new Path();
                path.moveTo(animParams.LIZIZ, animParams.LIZJ);
                path.lineTo(animParams.LJFF, animParams.LJI);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "translationX", "translationY", path);
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", animParams.LIZLLL, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", animParams.LIZLLL, 1.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(target, "rotation", animParams.LJ, 0.0f);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat4, "ofFloat(...)");
                AnimatorSet animatorSet = new AnimatorSet();
                float f5 = animParams.LIZ;
                if (f5 > 0.0f) {
                    j = (long) f5;
                } else {
                    j = 500;
                }
                animatorSet.setDuration(j);
                animatorSet.setInterpolator(new C1383480lzr());
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3).with(objectAnimatorOfFloat4);
                c215208193z3.LJFF(animatorSet);
                this.a.LIZ.LJFF.setAlpha(1.0f);
                Animator animator = this.a.LIZJ;
                if (animator != null) {
                    animator.start();
                }
                C193T c193t = this.a.LIZ.LJIIJ;
                if (c193t != null) {
                    c193t.LIZIZ();
                }
                this.a.LIZ.LJ.setAlpha(0.0f);
                C215208193z c215208193z4 = this.a;
                View target2 = c215208193z4.LIZ.LJ;
                Intrinsics.checkNotNullParameter(target2, "target");
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(target2, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat5.setDuration((long) f);
                Intrinsics.checkNotNull(objectAnimatorOfFloat5);
                c215208193z4.LIZLLL = objectAnimatorOfFloat5;
                Animator animator2 = this.a.LIZLLL;
                if (animator2 != null) {
                    animator2.start();
                }
                C215201193s c215201193s2 = this.a.LIZ;
                Point point = new Point((int) animParams.LIZIZ, (int) animParams.LIZJ);
                c215201193s2.getClass();
                AdPlayFunView adPlayFunView = c215201193s2.LIZ;
                adPlayFunView.getClass();
                C21415818kj.LIZLLL(adPlayFunView.j, true, "start_expand", point, null);
            }
        };
        this.LIZIZ = runnable;
        TimonTransmit.android_view_View_post(this.LIZ.LIZ, runnable);
    }

    @Override // X.AnonymousClass1941
    public final void LIZLLL() {
        Animator animator = this.LIZJ;
        if (animator != null) {
            animator.cancel();
        }
        LJFF(null);
        Animator animator2 = this.LIZLLL;
        if (animator2 != null) {
            animator2.cancel();
        }
        this.LIZLLL = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215208193z(C215201193s stateContext) {
        super(stateContext);
        Intrinsics.checkNotNullParameter(stateContext, "stateContext");
    }
}
