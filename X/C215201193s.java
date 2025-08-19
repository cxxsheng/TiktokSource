package X;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.drawable.Animatable;
import android.view.View;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.playfun.AdPlayFunView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemePlayFunModel;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.193s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215201193s {
    public final AdPlayFunView LIZ;
    public final C194B LIZIZ;
    public String LIZJ;
    public AwemePlayFunModel LIZLLL;
    public final View LJ;
    public final FrameLayout LJFF;
    public final SmartImageView LJI;
    public final SmartImageView LJII;
    public final DmtTextView LJIIIIZZ;
    public View LJIIIZ;
    public C193T LJIIJ;
    public final boolean LJIIJJI;
    public boolean LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public PointF LJIILL;
    public boolean LJIILLIIL;
    public final HashMap<String, String> LJIIZILJ;
    public final HashMap<String, AnonymousClass1941> LJIJ;

    public final boolean LJFF() {
        AwemePlayFunModel awemePlayFunModel = this.LIZLLL;
        if (awemePlayFunModel == null || awemePlayFunModel.getType() != 1) {
            return false;
        }
        return true;
    }

    public final void LJII() {
        this.LJFF.setAlpha(0.0f);
        this.LJIIIIZZ.setAlpha(0.0f);
        this.LJ.setAlpha(0.0f);
        Collection<AnonymousClass1941> collectionValues = this.LJIJ.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            ((AnonymousClass1941) it.next()).LIZLLL();
        }
        this.LIZJ = "IdleState";
    }

    public final PointF LIZ() {
        if (this.LIZ.getMAdNewButton() != null) {
            float f = ((1 - this.LIZIZ.LIZLLL) / 2.0f) * r1.LIZ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            float fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), 20.0f) - f;
            Intrinsics.checkNotNull(this.LIZ.getMAdNewButton());
            return new PointF(fDip2Px, ((C194D.LIZ(r0) - C194D.LIZ(this.LIZ)) - this.LIZIZ.LIZ) + f + UIUtils.dip2Px(appContextManager.getApplicationContext(), 44.0f));
        }
        return LIZIZ();
    }

    public final PointF LIZIZ() {
        int iLIZ;
        int translationY;
        float f = ((1 - this.LIZIZ.LIZLLL) / 2.0f) * r1.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        float fDip2Px = UIUtils.dip2Px(appContextManager.getApplicationContext(), 12.0f) - f;
        View view = this.LJIIIZ;
        if (view != null) {
            Intrinsics.checkNotNull(view);
            iLIZ = C194D.LIZ(view);
        } else {
            iLIZ = C194D.LIZ(this.LIZ) + this.LIZ.getHeight();
        }
        if (this.LJIIL) {
            View view2 = this.LJIIIZ;
            if (view2 != null) {
                translationY = (int) view2.getTranslationY();
            } else {
                translationY = 0;
            }
            iLIZ -= translationY;
        }
        return new PointF(fDip2Px, (((iLIZ - C194D.LIZ(this.LIZ)) - this.LIZIZ.LIZ) + f) - UIUtils.dip2Px(appContextManager.getApplicationContext(), 8.0f));
    }

    public final void LJ() {
        if (!Intrinsics.areEqual(this.LIZJ, "IdleState") && !Intrinsics.areEqual(this.LIZJ, "FinishState")) {
            this.LJIILLIIL = true;
            AnonymousClass1941 anonymousClass1941 = this.LJIJ.get(this.LIZJ);
            if (anonymousClass1941 != null) {
                anonymousClass1941.LIZLLL();
            }
            this.LIZJ = "WidgetShowState";
            PointF pointFLIZ = LIZ();
            C193T c193t = this.LJIIJ;
            if (c193t != null) {
                c193t.LJI(true);
            }
            FrameLayout frameLayout = this.LJFF;
            frameLayout.setPivotX(this.LIZIZ.LIZ / 2.0f);
            frameLayout.setPivotY(this.LIZIZ.LIZ / 2.0f);
            frameLayout.setTranslationX(pointFLIZ.x);
            frameLayout.setTranslationY(pointFLIZ.y);
            frameLayout.setScaleX(this.LIZIZ.LIZLLL);
            frameLayout.setScaleY(this.LIZIZ.LIZLLL);
            frameLayout.setRotation(0.0f);
            this.LJIIIIZZ.setAlpha(0.0f);
            AnonymousClass1941 anonymousClass19412 = this.LJIJ.get(this.LIZJ);
            if (anonymousClass19412 != null) {
                anonymousClass19412.LIZ();
            }
        }
    }

    public final PointF LIZJ(int i) {
        float f = ((1 - this.LIZIZ.LIZLLL) / 2.0f) * r1.LIZ;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        return new PointF(UIUtils.dip2Px(appContextManager.getApplicationContext(), 12.0f) - f, (((i - C194D.LIZ(this.LIZ)) - this.LIZIZ.LIZ) + f) - UIUtils.dip2Px(appContextManager.getApplicationContext(), 8.0f));
    }

    public final void LIZLLL(int i) {
        if (i != 0) {
            if (i == 1) {
                this.LIZJ = "FinishState";
                return;
            }
            return;
        }
        String str = this.LJIIZILJ.get(this.LIZJ);
        if (str == null) {
            return;
        }
        this.LIZJ = str;
        AnonymousClass1941 anonymousClass1941 = this.LJIJ.get(str);
        if (anonymousClass1941 == null) {
            return;
        }
        anonymousClass1941.LIZ();
    }

    public final void LJI(String type) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (this.LJIIJ == null) {
            AdPlayFunView adPlayFunView = this.LIZ;
            adPlayFunView.getClass();
            Aweme aweme = adPlayFunView.j;
            if (aweme != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            } else {
                awemeRawAdLIZIZ = null;
            }
            C12YW.LJFF(awemeRawAdLIZIZ, "othershow", C12YW.LIZ(awemeRawAdLIZIZ, type));
        }
    }

    public C215201193s(AdPlayFunView playFunView, C194B playFunParam) {
        Intrinsics.checkNotNullParameter(playFunView, "playFunView");
        Intrinsics.checkNotNullParameter(playFunParam, "playFunParam");
        this.LIZ = playFunView;
        this.LIZIZ = playFunParam;
        this.LIZJ = "IdleState";
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playFunView, R.id._1v_res_0x7f0a04ae);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playFunView, R.id._1z_res_0x7f0a04b2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playFunView, R.id._1y_res_0x7f0a04b1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playFunView, R.id._12_res_0x7f0a04b5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(playFunView, R.id._10_res_0x7f0a04b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIIZZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.LJIIJJI = true;
        this.LJIIZILJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("IdleState", "ExpandState"), TuplesKt.to("ExpandState", "EggShowState"), TuplesKt.to("EggShowState", "CollapseState"), TuplesKt.to("CollapseState", "WidgetShowState"), TuplesKt.to("WidgetShowState", "FinishState"));
        this.LJIJ = MapsKt__MapsKt.hashMapOf(TuplesKt.to("IdleState", new AnonymousClass1941(this) { // from class: X.1946
            @Override // X.AnonymousClass1941
            public final void LIZ() {
                C193T c193t = this.LIZ.LJIIJ;
                if (c193t != null) {
                    c193t.LIZIZ();
                }
                C215201193s c215201193s = this.LIZ;
                c215201193s.LJIILLIIL = false;
                c215201193s.LIZLLL(0);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateContext");
            }
        }), TuplesKt.to("ExpandState", new C215208193z(this)), TuplesKt.to("EggShowState", new C215204193v(this)), TuplesKt.to("CollapseState", new AnonymousClass1942(this) { // from class: X.193w
            public List<? extends Animator> LIZLLL;

            @Override // X.AnonymousClass1942, X.AnonymousClass1941
            public final void LIZJ() {
                super.LIZJ();
                LJII(new C194I() { // from class: X.194E
                    @Override // X.C194I
                    public final void LIZ(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        animator.pause();
                    }
                });
                C193T c193t = this.LIZ.LJIIJ;
                if (c193t != null) {
                    c193t.LIZJ();
                }
            }

            @Override // X.AnonymousClass1941
            public final void LIZLLL() {
                Animator animator = this.LIZJ;
                if (animator != null) {
                    animator.cancel();
                }
                LJFF(null);
                LJII(new C194I() { // from class: X.194F
                    @Override // X.C194I
                    public final void LIZ(Animator animator2) {
                        Intrinsics.checkNotNullParameter(animator2, "animator");
                        animator2.cancel();
                    }
                });
                this.LIZLLL = null;
                C193T c193t = this.LIZ.LJIIJ;
                if (c193t != null) {
                    c193t.LIZLLL();
                }
            }

            @Override // X.AnonymousClass1942, X.AnonymousClass1941
            public final void LJ() {
                super.LJ();
                LJII(new C194I() { // from class: X.194G
                    @Override // X.C194I
                    public final void LIZ(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        animator.resume();
                    }
                });
                C193T c193t = this.LIZ.LJIIJ;
                if (c193t != null) {
                    c193t.LJ();
                }
            }

            public final void LJI() {
                AnimatedDrawable2 animatedDrawable2;
                this.LIZ.LJII.setAlpha(1.0f);
                this.LIZ.LJI.setAlpha(0.0f);
                DraweeController controller = this.LIZ.LJII.getController();
                Animatable animatable = null;
                if (controller != null) {
                    animatable = controller.getAnimatable();
                }
                if ((animatable instanceof AnimatedDrawable2) && (animatedDrawable2 = (AnimatedDrawable2) animatable) != null && !animatedDrawable2.isRunning()) {
                    animatedDrawable2.start();
                    animatedDrawable2.setAnimationListener(new C21421618lf(animatedDrawable2.getFrameCount()));
                }
            }

            @Override // X.AnonymousClass1941
            public final void LIZ() {
                float endDuration;
                PointF pointFLIZ;
                long j;
                int i;
                if (this.LIZ.LJFF()) {
                    LJI();
                }
                AwemePlayFunModel awemePlayFunModel = this.LIZ.LIZLLL;
                if (awemePlayFunModel != null) {
                    endDuration = awemePlayFunModel.getEndDuration();
                } else {
                    endDuration = 0.0f;
                }
                float f = endDuration * 1000;
                C215201193s c215201193s = this.LIZ;
                if (c215201193s.LJIILIIL && ((i = c215201193s.LJIILJJIL) != 0 || c215201193s.LJIILL != null)) {
                    pointFLIZ = c215201193s.LJIILL;
                    if (pointFLIZ == null) {
                        pointFLIZ = c215201193s.LIZJ(i);
                    }
                } else {
                    pointFLIZ = c215201193s.LIZ();
                }
                AnonymousClass1940 anonymousClass1940 = new AnonymousClass1940();
                anonymousClass1940.LIZ = f;
                PointF pointF = new PointF(this.LIZ.LJFF.getTranslationX(), this.LIZ.LJFF.getTranslationY());
                anonymousClass1940.LIZIZ = pointF.x;
                anonymousClass1940.LIZJ = pointF.y;
                PointF pointF2 = new PointF(pointFLIZ.x, pointFLIZ.y);
                anonymousClass1940.LJFF = pointF2.x;
                anonymousClass1940.LJI = pointF2.y;
                AnonymousClass1947 animParams = anonymousClass1940.LIZ();
                C215201193s c215201193s2 = this.LIZ;
                FrameLayout target = c215201193s2.LJFF;
                C194B playFunParam2 = c215201193s2.LIZIZ;
                Intrinsics.checkNotNullParameter(target, "target");
                Intrinsics.checkNotNullParameter(playFunParam2, "playFunParam");
                Intrinsics.checkNotNullParameter(animParams, "animParams");
                target.setPivotX(playFunParam2.LIZ / 2.0f);
                target.setPivotY(playFunParam2.LIZ / 2.0f);
                Path path = new Path();
                path.moveTo(animParams.LIZIZ, animParams.LIZJ);
                float f2 = animParams.LIZIZ;
                float f3 = animParams.LJFF;
                float f4 = 2;
                float f5 = animParams.LIZJ;
                float f6 = animParams.LJI;
                path.cubicTo((f2 + f3) / f4, f5, f3, (f5 + f6) / f4, f3, f6);
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(target, "translationX", "translationY", path);
                Intrinsics.checkNotNull(objectAnimatorOfFloat);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(target, "scaleX", target.getScaleX(), playFunParam2.LIZLLL);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat2, "ofFloat(...)");
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(target, "ScaleY", target.getScaleY(), playFunParam2.LIZLLL);
                Intrinsics.checkNotNullExpressionValue(objectAnimatorOfFloat3, "ofFloat(...)");
                AnimatorSet animatorSet = new AnimatorSet();
                float f7 = animParams.LIZ;
                if (f7 > 0.0f) {
                    j = (long) f7;
                } else {
                    j = 400;
                }
                animatorSet.setDuration(j);
                animatorSet.setInterpolator(new C1383480lzr());
                animatorSet.play(objectAnimatorOfFloat).with(objectAnimatorOfFloat2).with(objectAnimatorOfFloat3);
                LJFF(animatorSet);
                Animator animator = this.LIZJ;
                if (animator != null) {
                    animator.start();
                }
                View target2 = this.LIZ.LJ;
                Intrinsics.checkNotNullParameter(target2, "target");
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(target2, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat4.setDuration(((long) f) / 2);
                Intrinsics.checkNotNull(objectAnimatorOfFloat4);
                objectAnimatorOfFloat4.start();
                DmtTextView target3 = this.LIZ.LJIIIIZZ;
                Intrinsics.checkNotNullParameter(target3, "target");
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(target3, "alpha", 1.0f, 0.0f);
                objectAnimatorOfFloat5.setDuration(200L);
                Intrinsics.checkNotNull(objectAnimatorOfFloat5);
                objectAnimatorOfFloat5.start();
                List<? extends Animator> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Animator[]{objectAnimatorOfFloat4, objectAnimatorOfFloat5});
                Intrinsics.checkNotNull(listListOf);
                this.LIZLLL = listListOf;
                String msg = String.valueOf(this.LIZ.LJIIJ);
                Intrinsics.checkNotNullParameter(msg, "msg");
                C193T c193t = this.LIZ.LJIIJ;
                if (c193t != null) {
                    c193t.LJFF(2);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateContext");
            }

            public final void LJII(C194I operation) {
                Intrinsics.checkNotNullParameter(operation, "operation");
                List<? extends Animator> list = this.LIZLLL;
                if (list != null) {
                    for (Animator animator : list) {
                        if (animator != null) {
                            operation.LIZ(animator);
                        }
                    }
                }
            }
        }), TuplesKt.to("WidgetShowState", new C215202193t(this)), TuplesKt.to("FinishState", new AnonymousClass1941(this) { // from class: X.194H
            @Override // X.AnonymousClass1941
            public final void LIZ() {
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(this);
                Intrinsics.checkNotNullParameter(this, "stateContext");
            }
        }));
    }
}
