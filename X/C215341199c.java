package X;

import Y.ACListenerS40S0100000_2;
import Y.AUListenerS232S0200000_44;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Observer;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieComposition;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.AnimationImageView;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.commercialize.egg.impl.view.CommerceEggLayout;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.199c, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215341199c extends C199P {
    public AnimationImageView LJI;
    public AnimationImageView LJII;
    public long LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public View LJIIJJI;
    public final Lazy LJIIL;
    public ViewOnLayoutChangeListenerC215343199e LJIILIIL;

    public final void LJFF() {
        AnimationImageView animationImageView = this.LJI;
        if (animationImageView != null) {
            animationImageView.setVisibility(8);
        }
        AnimationImageView animationImageView2 = this.LJII;
        if (animationImageView2 != null) {
            animationImageView2.setVisibility(8);
        }
        View view = this.LJIIJJI;
        if (view != null) {
            view.setVisibility(8);
        }
        InterfaceC1899660zQP interfaceC1899660zQP = this.LIZLLL;
        if (interfaceC1899660zQP != null) {
            interfaceC1899660zQP.hide();
        }
    }

    public final boolean LJI() {
        Integer num;
        C199L c199l = this.LIZJ;
        if (c199l == null || (num = c199l.LIZJ) == null || num.intValue() != 1) {
            return false;
        }
        return true;
    }

    public final void LIZLLL() {
        ViewGroup viewGroup;
        Object parent;
        View view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (this.LJIILIIL != null) {
            ViewParent parent2 = this.LIZ.getParent();
            if (parent2 != null) {
                parent = parent2.getParent();
            } else {
                parent = null;
            }
            if ((parent instanceof ViewGroup) && (view = (View) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.bh4)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.removeOnLayoutChangeListener(this.LJIILIIL);
            }
            this.LJIILIIL = null;
        }
        LJFF();
        this.LJIIIZ = false;
        this.LJIIJ = false;
        AnimationImageView animationImageView = this.LJI;
        if (animationImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, animationImageView);
            animationImageView.cancelAnimation();
        }
        AnimationImageView animationImageView2 = this.LJII;
        if (animationImageView2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LIZ, animationImageView2);
            animationImageView2.cancelAnimation();
        }
        View view2 = this.LJIIJJI;
        if (view2 != null) {
            ViewParent parent3 = this.LIZ.getParent();
            if ((parent3 instanceof RelativeLayout) && (viewGroup = (ViewGroup) parent3) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view2);
            }
        }
        this.LIZLLL = null;
        this.LJI = null;
        this.LJII = null;
        this.LJIIJJI = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v33, types: [X.199e, android.view.View$OnLayoutChangeListener] */
    @Override // X.C199P
    public final void LIZJ() {
        LottieComposition lottieComposition;
        ViewParent parent;
        final ViewGroup viewGroup;
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        final RelativeLayout relativeLayout;
        AnimationImageView animationImageView;
        C1355770lHA c1355770lHA;
        C199L c199l = this.LIZJ;
        if (c199l != null && (c1355770lHA = c199l.LJIIJJI) != null) {
            lottieComposition = c1355770lHA.LIZ;
        } else {
            lottieComposition = null;
        }
        if (lottieComposition != null) {
            if (LJI() && (animationImageView = this.LJI) != null && animationImageView.isAnimating()) {
                return;
            }
            Context context = this.LIZIZ;
            if (this.LJI == null) {
                AnimationImageView animationImageViewLJ = LJ(context);
                this.LJI = animationImageViewLJ;
                this.LIZ.addView(animationImageViewLJ);
            }
            if (LJI()) {
                FrameLayout frameLayout = this.LIZ;
                ViewParent parent2 = frameLayout.getParent();
                if (parent2 != null) {
                    parent = parent2.getParent();
                } else {
                    parent = null;
                }
                if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.bh4)) != 0) {
                    ViewParent parent3 = frameLayout.getParent();
                    if ((parent3 instanceof RelativeLayout) && (relativeLayout = (RelativeLayout) parent3) != null) {
                        ?? r0 = new View.OnLayoutChangeListener() { // from class: X.199e
                            @Override // android.view.View.OnLayoutChangeListener
                            public final void onLayoutChange(View view, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                                this.a.LJII(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, relativeLayout);
                            }
                        };
                        this.LJIILIIL = r0;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.addOnLayoutChangeListener(r0);
                        LJII(viewGroup, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, relativeLayout);
                    }
                }
            } else if (this.LJII == null) {
                AnimationImageView animationImageViewLJ2 = LJ(context);
                this.LJII = animationImageViewLJ2;
                this.LIZ.addView(animationImageViewLJ2);
            }
            if (this.LJIIIIZZ == 0 || System.currentTimeMillis() - this.LJIIIIZZ > 800) {
                if (LJI()) {
                    if (this.LJI == null) {
                        return;
                    }
                } else if (this.LJI == null || this.LJII == null) {
                    return;
                }
                AnimationImageView animationImageView2 = this.LJI;
                if (animationImageView2 != null && animationImageView2.isAnimating()) {
                    if (!LJI()) {
                        AnimationImageView animationImageView3 = this.LJII;
                        if (animationImageView3 != null && animationImageView3.isAnimating()) {
                            return;
                        }
                        AnimationImageView animationImageView4 = this.LJII;
                        if (animationImageView4 != null) {
                            animationImageView4.setVisibility(0);
                        }
                        AnimationImageView animationImageView5 = this.LJII;
                        if (animationImageView5 != null) {
                            animationImageView5.setComposition(lottieComposition);
                        }
                        AnimationImageView animationImageView6 = this.LJII;
                        if (animationImageView6 != null) {
                            animationImageView6.playAnimation();
                        }
                        InterfaceC1899660zQP interfaceC1899660zQP = this.LIZLLL;
                        if (interfaceC1899660zQP != null) {
                            interfaceC1899660zQP.LJJJIL();
                        }
                        this.LJIIIIZZ = System.currentTimeMillis();
                        this.LJIIIZ = false;
                        this.LJIIJ = true;
                        LIZ(null, true);
                        return;
                    }
                    return;
                }
                AnimationImageView animationImageView7 = this.LJI;
                if (animationImageView7 != null) {
                    animationImageView7.setVisibility(0);
                }
                AnimationImageView animationImageView8 = this.LJI;
                if (animationImageView8 != null) {
                    animationImageView8.setComposition(lottieComposition);
                }
                AnimationImageView animationImageView9 = this.LJI;
                if (animationImageView9 != null) {
                    animationImageView9.playAnimation();
                }
                InterfaceC1899660zQP interfaceC1899660zQP2 = this.LIZLLL;
                if (interfaceC1899660zQP2 != null) {
                    interfaceC1899660zQP2.LJJJIL();
                }
                this.LJIIIIZZ = System.currentTimeMillis();
                this.LJIIIZ = false;
                this.LJIIJ = true;
                LIZ(null, true);
                return;
            }
            return;
        }
        InterfaceC1899660zQP interfaceC1899660zQP3 = this.LIZLLL;
        if (interfaceC1899660zQP3 != null) {
            interfaceC1899660zQP3.LLIILII();
        }
        LIZ(null, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C215341199c(CommerceEggLayout eggLayout) {
        super(eggLayout);
        Intrinsics.checkNotNullParameter(eggLayout, "eggLayout");
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 212));
    }

    @Override // X.C199P
    public final void LIZIZ(Function0<? extends Fragment> function0) {
        Fragment fragmentInvoke;
        C1673740tY1 c1673740tY1LIZ;
        C1673830tYA<Boolean> c1673830tYA;
        if (LJI() && function0 != null && (c1673740tY1LIZ = C08OV.LIZ((fragmentInvoke = function0.invoke()), 6)) != null && (c1673830tYA = c1673740tY1LIZ.p) != null) {
            c1673830tYA.observe(fragmentInvoke, (Observer) this.LJIIL.getValue(), false);
        }
    }

    public final AnimationImageView LJ(Context context) {
        final AnimationImageView animationImageView = new AnimationImageView(context);
        animationImageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageView, new ViewGroup.LayoutParams(-1, -1));
        if (LJI()) {
            animationImageView.addAnimatorUpdateListener(new AUListenerS232S0200000_44(this, animationImageView, 1));
        }
        animationImageView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.199d
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                animationImageView.setLayerType(0, null);
                animationImageView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                C199L c199l = this.a.LIZJ;
                if (c199l != null && c199l.LJIIIZ) {
                    animationImageView.setLayerType(0, null);
                    animationImageView.setVisibility(8);
                    this.a.LJIIJ = false;
                }
            }
        });
        return animationImageView;
    }

    public final void LJII(ViewGroup viewGroup, View view, RelativeLayout relativeLayout) {
        int screenWidth = ScreenUtils.getScreenWidth(this.LIZ.getContext());
        int i = screenWidth * 2;
        float f = i;
        float f2 = 0.16266666f * f;
        float f3 = f * 0.093333334f;
        float f4 = screenWidth * 0.40666667f;
        int[] iArr = {0, 0};
        int[] iArr2 = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup, iArr2);
        int height = ((viewGroup.getHeight() + iArr2[1]) - iArr[1]) + ((int) C085A.LIZIZ(16));
        float f5 = height - f2;
        AnimationImageView animationImageView = this.LJI;
        if (animationImageView != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(screenWidth, i);
            layoutParams.bottomMargin = (int) f5;
            layoutParams.gravity = 80;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(animationImageView, layoutParams);
        }
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(relativeLayout, R.id.y3) == null) {
            int childCount = relativeLayout.getChildCount();
            int i2 = 0;
            while (true) {
                if (i2 < childCount) {
                    if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(relativeLayout, i2).getId() == R.id.zo) {
                        break;
                    } else {
                        i2++;
                    }
                } else {
                    i2 = -1;
                    break;
                }
            }
            Context context = view.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            View view2 = new View(context);
            RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams((int) f4, (int) f3);
            layoutParams2.addRule(12);
            layoutParams2.setMarginStart((int) C085A.LIZIZ(12));
            layoutParams2.bottomMargin = height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
            view2.setId(R.id.y3);
            SceneContextHookUtil.setViewInvokePoint(view2, "com.ss.android.ugc.aweme.commercialize.egg.impl.controller.LottieEggController.addClickEggView()");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, new ACListenerS40S0100000_2(this, 1672));
            this.LJIIJJI = view2;
            relativeLayout.addView(view2, i2);
            return;
        }
        View view3 = this.LJIIJJI;
        if (view3 != null) {
            ViewGroup.LayoutParams layoutParams3 = view3.getLayoutParams();
            Intrinsics.checkNotNull(layoutParams3, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams3;
            marginLayoutParams.bottomMargin = height;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
        }
    }
}
