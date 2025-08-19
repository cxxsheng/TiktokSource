package X;

import Y.AUListenerS1S0102000_1;
import Y.AUListenerS20S0101000_1;
import Y.AUListenerS211S0200000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.text.Editable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.animation.PathInterpolatorCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.FullPageAnimHelper;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.inputbar.anim.InputAnimViewModel;
import com.ss.android.ugc.aweme.comment.settings.FixInputContainerHeightSettings;
import com.ss.android.ugc.aweme.comment.ui.InputFunctionConfig;
import com.ss.android.ugc.aweme.comment.util.CommentKeyboardUtils;
import com.ss.android.ugc.aweme.comment.widget.CommentMentionEditText;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0dfR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1063300dfR extends BaseCmtInputModule<C1063290dfQ, InputAnimViewModel> implements InterfaceC1060250daW {

    /* renamed from: m, reason: collision with root package name */
    public TextView f2881m;
    public ViewGroup n;
    public ViewGroup o;
    public ValueAnimator p;
    public FullPageAnimHelper q;
    public CommentMentionEditText r;
    public ViewGroup s;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f2882t;

    @Override // X.InterfaceC1060250daW
    public final boolean lY0() {
        FullPageAnimHelper fullPageAnimHelper = this.q;
        if (fullPageAnimHelper != null) {
            return fullPageAnimHelper.LJJIIJZLJL;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ImageView imageView;
        ImageView imageView2;
        ViewGroup viewGroup;
        ImageView imageView3;
        ImageView imageView4;
        ViewGroup viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        this.f2881m = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebz);
        this.n = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ebv);
        this.o = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ct1);
        this.r = (CommentMentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.d_r);
        this.s = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.fnr);
        FullPageAnimHelper fullPageAnimHelper = new FullPageAnimHelper(this.e, (InputAnimViewModel) this.a);
        this.q = fullPageAnimHelper;
        CommentMentionEditText commentMentionEditText = this.r;
        ViewGroup viewGroup3 = this.s;
        ViewGroup viewGroup4 = this.n;
        ViewGroup viewGroup5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.jn8);
        fullPageAnimHelper.LIZJ = commentMentionEditText;
        fullPageAnimHelper.LJFF = viewGroup3;
        fullPageAnimHelper.LIZLLL = viewGroup4;
        fullPageAnimHelper.LJIIL = viewGroup5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        if (viewGroup3 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.hri);
        } else {
            imageView = null;
        }
        fullPageAnimHelper.LJII = imageView;
        if (viewGroup3 != null) {
            imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.hrj);
        } else {
            imageView2 = null;
        }
        fullPageAnimHelper.LJIIIIZZ = imageView2;
        if (viewGroup3 != null) {
            viewGroup = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.hrk);
        } else {
            viewGroup = null;
        }
        fullPageAnimHelper.LJIIIZ = viewGroup;
        fullPageAnimHelper.LJI = C1059400dZ9.LIZ(fullPageAnimHelper.LIZ, fullPageAnimHelper.LJII, fullPageAnimHelper.LJIIIIZZ);
        if (viewGroup5 != null) {
            imageView3 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup5, R.id.h1p);
        } else {
            imageView3 = null;
        }
        fullPageAnimHelper.LJIIJJI = imageView3;
        if (viewGroup3 != null) {
            imageView4 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.hf0);
        } else {
            imageView4 = null;
        }
        fullPageAnimHelper.LJIIJ = imageView4;
        ImageView imageView5 = fullPageAnimHelper.LJIIJJI;
        if (imageView5 != null) {
            imageView5.setVisibility(8);
        }
        ViewGroup viewGroup6 = fullPageAnimHelper.LJFF;
        if (viewGroup6 != null) {
            viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup6, R.id.ct1);
        } else {
            viewGroup2 = null;
        }
        fullPageAnimHelper.LJ = viewGroup2;
        ViewGroup viewGroup7 = fullPageAnimHelper.LJFF;
        if (viewGroup7 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup7, R.id.u51);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        fullPageAnimHelper.LJIILIIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (viewGroup3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.jn7);
        }
        fullPageAnimHelper.LJIILJJIL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.f2882t = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.s2n);
    }

    @Override // com.ss.android.ugc.aweme.comment.keyboard.refactor.BaseCmtInputModule, X.InterfaceC1038770d1s
    public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
        FullPageAnimHelper fullPageAnimHelper;
        ViewGroup.LayoutParams layoutParams;
        FullPageAnimHelper fullPageAnimHelper2;
        C1055690dTA c1055690dTA;
        InterfaceC1049520dJD interfaceC1049520dJD;
        FragmentActivity fragmentActivity;
        int height;
        C1055690dTA c1055690dTA2;
        final FragmentActivity fragmentActivity2;
        Boolean boolValueOf;
        int height2;
        int height3;
        ViewGroup.LayoutParams layoutParams2;
        Integer numValueOf;
        Integer numValueOf2;
        Integer numValueOf3;
        InterfaceC1052840dOZ interfaceC1052840dOZ;
        long jLongValue;
        ViewGroup viewGroup;
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewGroup.LayoutParams layoutParams3;
        ConstraintLayout.LayoutParams layoutParams4;
        int i;
        ViewPropertyAnimator viewPropertyAnimatorAnimate2;
        ViewPropertyAnimator viewPropertyAnimatorAnimate3;
        ViewGroup viewGroup2;
        C1063290dfQ s = (C1063290dfQ) interfaceC374110Ees;
        Intrinsics.checkNotNullParameter(s, "s");
        C964500b65 c964500b65 = s.LIZ;
        int i2 = 0;
        if (c964500b65 != null) {
            Long l = c964500b65.LIZIZ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 200;
            }
            if (((c964500b65.LIZ && ((viewGroup2 = this.n) == null || viewGroup2.getVisibility() != 0)) || (!c964500b65.LIZ && (viewGroup = this.n) != null && viewGroup.getVisibility() == 0)) && this.o != null) {
                InterfaceC1058400dXX interfaceC1058400dXXLJJIIJ = LJJIIJ();
                if (interfaceC1058400dXXLJJIIJ != null && interfaceC1058400dXXLJJIIJ.BE0()) {
                    return;
                }
                TextView textView = this.f2881m;
                if (textView != null && (viewPropertyAnimatorAnimate3 = textView.animate()) != null) {
                    viewPropertyAnimatorAnimate3.cancel();
                }
                if (c964500b65.LIZ) {
                    ViewGroup viewGroup3 = this.n;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(0);
                    }
                    TextView textView2 = this.f2881m;
                    if (textView2 != null) {
                        textView2.setVisibility(0);
                    }
                    TextView textView3 = this.f2881m;
                    if (textView3 != null) {
                        textView3.setEnabled(true);
                    }
                    TextView textView4 = this.f2881m;
                    if (textView4 != null) {
                        textView4.setAlpha(0.0f);
                    }
                    TextView textView5 = this.f2881m;
                    if (textView5 != null && (viewPropertyAnimatorAnimate2 = textView5.animate()) != null) {
                        viewPropertyAnimatorAnimate2.setStartDelay(0L);
                        viewPropertyAnimatorAnimate2.setDuration(jLongValue);
                        viewPropertyAnimatorAnimate2.alpha(1.0f);
                        viewPropertyAnimatorAnimate2.withEndAction(new Runnable() { // from class: X.0dfd
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C1060470das c1060470das = InterfaceC1060480dat.i0;
                                C1055690dTA c1055690dTA3 = this.a.e;
                                c1060470das.getClass();
                                InterfaceC1060480dat interfaceC1060480datLIZ = C1060470das.LIZ(c1055690dTA3);
                                if (interfaceC1060480datLIZ != null) {
                                    interfaceC1060480datLIZ.Vu(true);
                                }
                            }
                        });
                        viewPropertyAnimatorAnimate2.start();
                    }
                    C1055690dTA c1055690dTA3 = this.e;
                    C1054680dRX.LJFF(c1055690dTA3.d, c1055690dTA3.q);
                } else {
                    TextView textView6 = this.f2881m;
                    if (textView6 != null && (viewPropertyAnimatorAnimate = textView6.animate()) != null) {
                        viewPropertyAnimatorAnimate.setStartDelay(0L);
                        viewPropertyAnimatorAnimate.setDuration(jLongValue);
                        viewPropertyAnimatorAnimate.alpha(0.0f);
                        viewPropertyAnimatorAnimate.withEndAction(new Runnable() { // from class: X.0dfW
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                ViewGroup viewGroup4 = this.a.n;
                                if (viewGroup4 != null) {
                                    viewGroup4.setVisibility(8);
                                }
                                TextView textView7 = this.a.f2881m;
                                if (textView7 != null) {
                                    textView7.setVisibility(8);
                                }
                                TextView textView8 = this.a.f2881m;
                                if (textView8 != null) {
                                    textView8.setEnabled(false);
                                }
                                C1060470das c1060470das = InterfaceC1060480dat.i0;
                                C1055690dTA c1055690dTA4 = this.a.e;
                                c1060470das.getClass();
                                InterfaceC1060480dat interfaceC1060480datLIZ = C1060470das.LIZ(c1055690dTA4);
                                if (interfaceC1060480datLIZ != null) {
                                    interfaceC1060480datLIZ.Vu(true);
                                }
                            }
                        });
                        viewPropertyAnimatorAnimate.start();
                    }
                }
                if (this.e.LJIIIZ()) {
                    return;
                }
                ViewGroup viewGroup4 = this.o;
                if (viewGroup4 != null) {
                    layoutParams3 = viewGroup4.getLayoutParams();
                } else {
                    layoutParams3 = null;
                }
                if (layoutParams3 instanceof ConstraintLayout.LayoutParams) {
                    layoutParams4 = (ConstraintLayout.LayoutParams) layoutParams3;
                } else {
                    layoutParams4 = null;
                }
                ValueAnimator valueAnimator = this.p;
                if (valueAnimator != null) {
                    valueAnimator.cancel();
                }
                boolean z = c964500b65.LIZ;
                if (z) {
                    i = C1049320dIt.LIZ;
                } else {
                    i = C1049320dIt.LIZIZ;
                }
                ValueAnimator duration = ValueAnimator.ofInt(i, C1049320dIt.LIZ(z)).setDuration(jLongValue);
                this.p = duration;
                if (duration != null) {
                    duration.addUpdateListener(new AUListenerS211S0200000_4(layoutParams4, this, 8));
                }
                ValueAnimator valueAnimator2 = this.p;
                if (valueAnimator2 != null) {
                    valueAnimator2.setStartDelay(0L);
                }
                ValueAnimator valueAnimator3 = this.p;
                if (valueAnimator3 == null) {
                    return;
                }
                valueAnimator3.start();
                return;
            }
            return;
        }
        C1063430dfe c1063430dfe = s.LIZIZ;
        if (c1063430dfe != null) {
            if (c1063430dfe.LIZ) {
                final FullPageAnimHelper fullPageAnimHelper3 = this.q;
                if (fullPageAnimHelper3 == null || (c1055690dTA2 = fullPageAnimHelper3.LIZ) == null || (fragmentActivity2 = c1055690dTA2.b) == null) {
                    return;
                }
                C1052330dNk c1052330dNkLIZ = C1052270dNe.LIZ(fragmentActivity2);
                C1055690dTA c1055690dTA4 = fullPageAnimHelper3.LIZ;
                if (c1055690dTA4 != null && (interfaceC1052840dOZ = c1055690dTA4.c) != null) {
                    boolValueOf = Boolean.valueOf(interfaceC1052840dOZ.LLIL());
                } else {
                    boolValueOf = null;
                }
                c1052330dNkLIZ.a = boolValueOf;
                ValueAnimator valueAnimator4 = fullPageAnimHelper3.LJIIZILJ;
                if (valueAnimator4 != null) {
                    valueAnimator4.cancel();
                }
                ViewGroup viewGroup5 = fullPageAnimHelper3.LJFF;
                if (viewGroup5 != null) {
                    height2 = viewGroup5.getHeight();
                } else {
                    height2 = 0;
                }
                fullPageAnimHelper3.LJIJI = height2;
                ViewGroup viewGroup6 = fullPageAnimHelper3.LJ;
                if (viewGroup6 != null) {
                    height3 = viewGroup6.getHeight();
                } else {
                    height3 = 0;
                }
                fullPageAnimHelper3.LJIJJ = height3;
                View view = fullPageAnimHelper3.LJIILIIL;
                if (view != null && (layoutParams2 = view.getLayoutParams()) != null) {
                    ViewGroup viewGroup7 = fullPageAnimHelper3.LIZLLL;
                    if (viewGroup7 != null) {
                        numValueOf = Integer.valueOf(viewGroup7.getHeight());
                    } else {
                        numValueOf = null;
                    }
                    int iLJI = C0G0D.LJI(numValueOf);
                    ViewGroup viewGroup8 = fullPageAnimHelper3.LIZLLL;
                    if (viewGroup8 != null) {
                        numValueOf2 = Integer.valueOf(C1214150hak.LIZ(viewGroup8));
                    } else {
                        numValueOf2 = null;
                    }
                    int iLJI2 = iLJI + C0G0D.LJI(numValueOf2);
                    ViewGroup viewGroup9 = fullPageAnimHelper3.LIZLLL;
                    if (viewGroup9 != null) {
                        numValueOf3 = Integer.valueOf(C1214150hak.LIZLLL(viewGroup9));
                    } else {
                        numValueOf3 = null;
                    }
                    layoutParams2.height = iLJI2 + C0G0D.LJI(numValueOf3) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                }
                fullPageAnimHelper3.LJIL = StatusBarUtil.LIZJ(fragmentActivity2);
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity2.getWindow()), android.R.id.content).getY() == 0.0f) {
                    ViewGroup viewGroup10 = fullPageAnimHelper3.LJIIL;
                    if (viewGroup10 != null) {
                        viewGroup10.setPadding(viewGroup10.getPaddingLeft(), ((Number) fullPageAnimHelper3.LJIILLIIL.getValue()).intValue(), viewGroup10.getPaddingRight(), viewGroup10.getPaddingBottom());
                    }
                } else {
                    ViewGroup viewGroup11 = fullPageAnimHelper3.LJIIL;
                    if (viewGroup11 != null) {
                        viewGroup11.setPadding(viewGroup11.getPaddingLeft(), 0, viewGroup11.getPaddingRight(), viewGroup11.getPaddingBottom());
                    }
                }
                int iIntValue = ((Number) fullPageAnimHelper3.LJIILLIIL.getValue()).intValue() + ((int) UIUtils.dip2Px(fragmentActivity2, 44.0f));
                int[] iArr = new int[2];
                ViewGroup viewGroup12 = fullPageAnimHelper3.LJFF;
                if (viewGroup12 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(viewGroup12, iArr);
                }
                final int i3 = iArr[1];
                final int iRoundToInt = (i3 - iIntValue) - MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                final int iLIZ = C1049320dIt.LIZ(fullPageAnimHelper3.LJFF()) - C1049320dIt.LIZ(false);
                final int iLIZ2 = C1049320dIt.LIZ(false);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("FullEditPage#clickFullPage: start full page animation(containerPos: y-");
                sb.append(iArr[1]);
                sb.append(')');
                C1053000dOp.LJI(StringBuilderCache.release(sb));
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat.setDuration(320L);
                valueAnimatorOfFloat.setInterpolator(PathInterpolatorCompat.create(0.65f, 0.0f, 0.35f, 1.0f));
                valueAnimatorOfFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dfV
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        InputFunctionConfig inputFunctionConfig;
                        int iFloatValue;
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        int iFloatValue2 = ((int) (((Float) animatedValue).floatValue() * r2.LJJI)) + fullPageAnimHelper3.LJJ;
                        float f = 1;
                        Object animatedValue2 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                        int iFloatValue3 = ((int) ((f - ((Float) animatedValue2).floatValue()) * iLIZ)) + iLIZ2;
                        ViewGroup viewGroup13 = fullPageAnimHelper3.LJFF;
                        if (viewGroup13 != null) {
                            Object animatedValue3 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                            C1044620dBJ.LJJJJZI(viewGroup13, null, Integer.valueOf(((int) (((Float) animatedValue3).floatValue() * i3)) + fullPageAnimHelper3.LJIJI), null, null, null, null);
                        }
                        ViewGroup viewGroup14 = fullPageAnimHelper3.LJ;
                        if (viewGroup14 != null) {
                            Object animatedValue4 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                            C1044620dBJ.LJJJJZI(viewGroup14, null, Integer.valueOf(((int) (((Float) animatedValue4).floatValue() * iRoundToInt)) + fullPageAnimHelper3.LJIJJ), null, null, Integer.valueOf(iFloatValue3), null);
                        }
                        ViewGroup viewGroup15 = fullPageAnimHelper3.LIZLLL;
                        if (viewGroup15 != null) {
                            Integer numValueOf4 = Integer.valueOf(iFloatValue2);
                            Object animatedValue5 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                            C1044620dBJ.LJJJJZI(viewGroup15, null, null, null, null, numValueOf4, Integer.valueOf((int) (((Float) animatedValue5).floatValue() * fullPageAnimHelper3.LJJIFFI)));
                        }
                        if (!C0QME.LIZ()) {
                            C1055690dTA c1055690dTA5 = fullPageAnimHelper3.LIZ;
                            if (c1055690dTA5 != null) {
                                inputFunctionConfig = c1055690dTA5.A;
                            } else {
                                inputFunctionConfig = null;
                            }
                            if (C1059410dZA.LIZ(inputFunctionConfig)) {
                                Object animatedValue6 = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                                iFloatValue = (int) ((f - ((Float) animatedValue6).floatValue()) * fullPageAnimHelper3.LJJIIJ);
                            } else {
                                Object animatedValue7 = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue7, "null cannot be cast to non-null type kotlin.Float");
                                iFloatValue = (int) (((Float) animatedValue7).floatValue() * fullPageAnimHelper3.LJJII);
                            }
                            fullPageAnimHelper3.LIZJ(iFloatValue);
                        }
                        ViewGroup viewGroup16 = fullPageAnimHelper3.LJIIL;
                        if (viewGroup16 != null) {
                            Object animatedValue8 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue8, "null cannot be cast to non-null type kotlin.Float");
                            viewGroup16.setAlpha(((Float) animatedValue8).floatValue());
                        }
                        fullPageAnimHelper3.getClass();
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0dfS
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        FullPageAnimHelper fullPageAnimHelper4 = fullPageAnimHelper3;
                        fullPageAnimHelper4.LJJIIJZLJL = false;
                        fullPageAnimHelper4.LJIIZILJ = null;
                        C1053000dOp.LJI("FullEditPage#clickFullPage: full page animation end");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        InputFunctionConfig inputFunctionConfig;
                        boolean z2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        FullPageAnimHelper fullPageAnimHelper4 = fullPageAnimHelper3;
                        fullPageAnimHelper4.LJJIIJZLJL = false;
                        fullPageAnimHelper4.LIZLLL(false);
                        ViewGroup viewGroup13 = fullPageAnimHelper3.LJFF;
                        if (viewGroup13 != null) {
                            C1044620dBJ.LJJJJZI(viewGroup13, null, -2, null, null, null, null);
                        }
                        ViewGroup viewGroup14 = fullPageAnimHelper3.LJ;
                        if (viewGroup14 != null) {
                            C1044620dBJ.LJJJJZI(viewGroup14, null, -2, null, null, Integer.valueOf(C1049320dIt.LIZ(fullPageAnimHelper3.LJFF())), null);
                        }
                        FullPageAnimHelper fullPageAnimHelper5 = fullPageAnimHelper3;
                        ViewGroup viewGroup15 = fullPageAnimHelper5.LIZLLL;
                        if (viewGroup15 != null) {
                            Integer numValueOf4 = Integer.valueOf(fullPageAnimHelper5.LJJ);
                            fullPageAnimHelper3.getClass();
                            C1044620dBJ.LJJJJZI(viewGroup15, null, null, null, null, numValueOf4, 0);
                        }
                        C1055690dTA c1055690dTA5 = fullPageAnimHelper3.LIZ;
                        if (c1055690dTA5 != null) {
                            inputFunctionConfig = c1055690dTA5.A;
                        } else {
                            inputFunctionConfig = null;
                        }
                        if (C1059410dZA.LIZ(inputFunctionConfig)) {
                            FullPageAnimHelper fullPageAnimHelper6 = fullPageAnimHelper3;
                            fullPageAnimHelper6.LIZJ(fullPageAnimHelper6.LJJIIJ);
                        } else {
                            FullPageAnimHelper fullPageAnimHelper7 = fullPageAnimHelper3;
                            fullPageAnimHelper7.LIZJ(fullPageAnimHelper7.LJJIII);
                        }
                        View view2 = fullPageAnimHelper3.LJIILIIL;
                        if (view2 != null) {
                            view2.setVisibility(8);
                        }
                        ViewGroup viewGroup16 = fullPageAnimHelper3.LJIIL;
                        if (viewGroup16 != null) {
                            viewGroup16.setVisibility(8);
                        }
                        fullPageAnimHelper3.LIZ(16.0f);
                        StatusBarUtil.LJ(fragmentActivity2, fullPageAnimHelper3.LJIL);
                        FullPageAnimHelper fullPageAnimHelper8 = fullPageAnimHelper3;
                        CommentMentionEditText commentMentionEditText = fullPageAnimHelper8.LIZJ;
                        if (commentMentionEditText != null) {
                            Editable text = commentMentionEditText.getText();
                            int i4 = 1;
                            if (text != null && text.length() != 0) {
                                z2 = false;
                            } else {
                                z2 = true;
                            }
                            C1055690dTA c1055690dTA6 = fullPageAnimHelper8.LIZ;
                            if (c1055690dTA6 != null && c1055690dTA6.f2865t) {
                                i4 = UserPublishActiveness.INVALID_VALUE;
                            } else if (!z2) {
                                i4 = fullPageAnimHelper8.LIZIZ;
                            }
                            commentMentionEditText.setMaxLines(i4);
                        }
                        fullPageAnimHelper3.LIZIZ();
                        C1053000dOp.LJI("FullEditPage#clickFullPage: full page animation cancel");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        CommentColorMode commentColorMode;
                        FragmentActivity fragmentActivity3;
                        InterfaceC1052840dOZ interfaceC1052840dOZ2;
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        FullPageAnimHelper fullPageAnimHelper4 = fullPageAnimHelper3;
                        fullPageAnimHelper4.LJJIIJZLJL = true;
                        fullPageAnimHelper4.LIZLLL(true);
                        FullPageAnimHelper fullPageAnimHelper5 = fullPageAnimHelper3;
                        C1055690dTA c1055690dTA5 = fullPageAnimHelper5.LIZ;
                        if (c1055690dTA5 != null) {
                            commentColorMode = c1055690dTA5.g;
                        } else {
                            commentColorMode = null;
                        }
                        if (commentColorMode != CommentColorMode.MODE_DARK) {
                            fullPageAnimHelper5.LJ();
                        }
                        CommentMentionEditText commentMentionEditText = fullPageAnimHelper3.LIZJ;
                        if (commentMentionEditText != null) {
                            commentMentionEditText.setMaxLines(UserPublishActiveness.INVALID_VALUE);
                        }
                        ImageView imageView = fullPageAnimHelper3.LJI;
                        if (imageView != null) {
                            imageView.setVisibility(8);
                        }
                        ImageView imageView2 = fullPageAnimHelper3.LJIIIIZZ;
                        if (imageView2 != null) {
                            imageView2.setVisibility(8);
                        }
                        ImageView imageView3 = fullPageAnimHelper3.LJIIJ;
                        if (imageView3 != null) {
                            imageView3.setVisibility(0);
                        }
                        View view2 = fullPageAnimHelper3.LJIILIIL;
                        if (view2 != null) {
                            view2.setVisibility(0);
                        }
                        ViewGroup viewGroup13 = fullPageAnimHelper3.LJIIL;
                        if (viewGroup13 != null) {
                            viewGroup13.setAlpha(0.0f);
                        }
                        ViewGroup viewGroup14 = fullPageAnimHelper3.LJIIL;
                        if (viewGroup14 != null) {
                            ViewExtensionsKt.LJIIIIZZ(viewGroup14);
                        }
                        fullPageAnimHelper3.LIZ(8.0f);
                        FullPageAnimHelper fullPageAnimHelper6 = fullPageAnimHelper3;
                        C1055690dTA c1055690dTA6 = fullPageAnimHelper6.LIZ;
                        if (c1055690dTA6 != null && (interfaceC1052840dOZ2 = c1055690dTA6.c) != null) {
                            interfaceC1052840dOZ2.B(new C1053950dQM(c1055690dTA6.q, "full_edit_page"));
                        }
                        C1055690dTA c1055690dTA7 = fullPageAnimHelper6.LIZ;
                        if (c1055690dTA7 != null && (fragmentActivity3 = c1055690dTA7.b) != null) {
                            C1052270dNe.LIZ(fragmentActivity3).a = Boolean.FALSE;
                        }
                    }
                });
                fullPageAnimHelper3.LJIIZILJ = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
                return;
            }
            final FullPageAnimHelper fullPageAnimHelper4 = this.q;
            if (fullPageAnimHelper4 == null) {
                return;
            }
            final boolean z2 = c1063430dfe.LIZIZ;
            C1055690dTA c1055690dTA5 = fullPageAnimHelper4.LIZ;
            if (c1055690dTA5 == null || (fragmentActivity = c1055690dTA5.b) == null) {
                return;
            }
            C1053000dOp.LJI("FullEditPage#clickExitFullPage: start exit full page animation");
            ValueAnimator valueAnimator5 = fullPageAnimHelper4.LJIJ;
            if (valueAnimator5 != null) {
                valueAnimator5.cancel();
            }
            ViewGroup viewGroup13 = fullPageAnimHelper4.LJFF;
            if (viewGroup13 != null) {
                height = viewGroup13.getHeight();
            } else {
                height = 0;
            }
            final int i4 = height - fullPageAnimHelper4.LJIJI;
            final int iLIZ3 = C1049320dIt.LIZ(fullPageAnimHelper4.LJFF()) - C1049320dIt.LIZ(false);
            final int iLIZ4 = C1049320dIt.LIZ(false);
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(fragmentActivity.getWindow()), android.R.id.content).getY() == 0.0f) {
                StatusBarUtil.LJ(fragmentActivity, fullPageAnimHelper4.LJIL);
            }
            ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(1.0f, 0.0f);
            valueAnimatorOfFloat2.setDuration(320L);
            valueAnimatorOfFloat2.setInterpolator(PathInterpolatorCompat.create(0.65f, 0.0f, 0.35f, 1.0f));
            valueAnimatorOfFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dfU
                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator it) {
                    InputFunctionConfig inputFunctionConfig;
                    float fFloatValue;
                    int i5;
                    int i6;
                    Intrinsics.checkNotNullParameter(it, "it");
                    Object animatedValue = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                    int iFloatValue = ((int) (((Float) animatedValue).floatValue() * r1.LJJI)) + fullPageAnimHelper4.LJJ;
                    float f = 1;
                    Object animatedValue2 = it.getAnimatedValue();
                    Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
                    int iFloatValue2 = ((int) ((f - ((Float) animatedValue2).floatValue()) * iLIZ3)) + iLIZ4;
                    ViewGroup viewGroup14 = fullPageAnimHelper4.LJFF;
                    if (viewGroup14 != null) {
                        Object animatedValue3 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue3, "null cannot be cast to non-null type kotlin.Float");
                        C1044620dBJ.LJJJJZI(viewGroup14, null, Integer.valueOf(((int) (((Float) animatedValue3).floatValue() * i4)) + fullPageAnimHelper4.LJIJI), null, null, null, null);
                    }
                    ViewGroup viewGroup15 = fullPageAnimHelper4.LJ;
                    if (viewGroup15 != null) {
                        C1044620dBJ.LJJJJZI(viewGroup15, null, null, null, null, Integer.valueOf(iFloatValue2), null);
                    }
                    ViewGroup viewGroup16 = fullPageAnimHelper4.LIZLLL;
                    if (viewGroup16 != null) {
                        Integer numValueOf4 = Integer.valueOf(iFloatValue);
                        Object animatedValue4 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue4, "null cannot be cast to non-null type kotlin.Float");
                        C1044620dBJ.LJJJJZI(viewGroup16, null, null, null, null, numValueOf4, Integer.valueOf((int) (((Float) animatedValue4).floatValue() * fullPageAnimHelper4.LJJIFFI)));
                    }
                    if (!C0QME.LIZ()) {
                        FullPageAnimHelper fullPageAnimHelper5 = fullPageAnimHelper4;
                        C1055690dTA c1055690dTA6 = fullPageAnimHelper5.LIZ;
                        if (c1055690dTA6 != null) {
                            inputFunctionConfig = c1055690dTA6.A;
                        } else {
                            inputFunctionConfig = null;
                        }
                        if (C1059410dZA.LIZ(inputFunctionConfig)) {
                            CommentMentionEditText commentMentionEditText = fullPageAnimHelper5.LIZJ;
                            if (commentMentionEditText != null && commentMentionEditText.getLineCount() > 2) {
                                Object animatedValue5 = it.getAnimatedValue();
                                Intrinsics.checkNotNull(animatedValue5, "null cannot be cast to non-null type kotlin.Float");
                                fFloatValue = f - ((Float) animatedValue5).floatValue();
                                i5 = fullPageAnimHelper5.LJJIIJ;
                            } else {
                                i6 = fullPageAnimHelper5.LJJIII;
                                fullPageAnimHelper5.LIZJ(i6);
                            }
                        } else {
                            Object animatedValue6 = it.getAnimatedValue();
                            Intrinsics.checkNotNull(animatedValue6, "null cannot be cast to non-null type kotlin.Float");
                            fFloatValue = ((Float) animatedValue6).floatValue();
                            i5 = fullPageAnimHelper5.LJJII;
                        }
                        i6 = (int) (fFloatValue * i5);
                        fullPageAnimHelper5.LIZJ(i6);
                    }
                    ViewGroup viewGroup17 = fullPageAnimHelper4.LJIIL;
                    if (viewGroup17 != null) {
                        Object animatedValue7 = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue7, "null cannot be cast to non-null type kotlin.Float");
                        viewGroup17.setAlpha(((Float) animatedValue7).floatValue());
                    }
                    fullPageAnimHelper4.getClass();
                }
            });
            TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.0dfT
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationRepeat(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FullPageAnimHelper fullPageAnimHelper5 = fullPageAnimHelper4;
                    fullPageAnimHelper5.LJJIIJZLJL = false;
                    fullPageAnimHelper5.LJIJ = null;
                    ViewGroup viewGroup14 = fullPageAnimHelper5.LJFF;
                    if (viewGroup14 != null) {
                        C1044620dBJ.LJJJJZI(viewGroup14, null, -2, null, null, null, null);
                    }
                    ViewGroup viewGroup15 = fullPageAnimHelper5.LJIIL;
                    if (viewGroup15 != null) {
                        viewGroup15.setVisibility(8);
                    }
                    fullPageAnimHelper5.LIZIZ();
                    C1053000dOp.LJI("FullEditPage#clickExitFullPage: exit full page animation end");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationCancel(Animator animation) {
                    InputFunctionConfig inputFunctionConfig;
                    ViewGroup.LayoutParams layoutParams5;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FullPageAnimHelper fullPageAnimHelper5 = fullPageAnimHelper4;
                    fullPageAnimHelper5.LJJIIJZLJL = false;
                    fullPageAnimHelper5.LIZLLL(false);
                    ViewGroup viewGroup14 = fullPageAnimHelper5.LJFF;
                    if (viewGroup14 != null && (layoutParams5 = viewGroup14.getLayoutParams()) != null) {
                        layoutParams5.height = fullPageAnimHelper5.LJIJI;
                    }
                    ViewGroup viewGroup15 = fullPageAnimHelper5.LJ;
                    if (viewGroup15 != null) {
                        C1044620dBJ.LJJJJZI(viewGroup15, null, null, null, null, Integer.valueOf(C1049320dIt.LIZ(fullPageAnimHelper5.LJFF())), null);
                    }
                    ViewGroup viewGroup16 = fullPageAnimHelper5.LIZLLL;
                    if (viewGroup16 != null) {
                        C1044620dBJ.LJJJJZI(viewGroup16, null, null, null, null, Integer.valueOf(fullPageAnimHelper5.LJJ), 0);
                    }
                    C1055690dTA c1055690dTA6 = fullPageAnimHelper5.LIZ;
                    if (c1055690dTA6 != null) {
                        inputFunctionConfig = c1055690dTA6.A;
                    } else {
                        inputFunctionConfig = null;
                    }
                    if (C1059410dZA.LIZ(inputFunctionConfig)) {
                        fullPageAnimHelper5.LIZJ(fullPageAnimHelper5.LJJIIJ);
                    } else {
                        fullPageAnimHelper5.LIZJ(fullPageAnimHelper5.LJJIII);
                    }
                    ViewGroup viewGroup17 = fullPageAnimHelper5.LJIIL;
                    if (viewGroup17 != null) {
                        viewGroup17.setVisibility(8);
                    }
                    C1053000dOp.LJI("FullEditPage#clickExitFullPage: exit full page animation cancel");
                }

                @Override // android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animation) {
                    ViewGroup viewGroup14;
                    C1055690dTA c1055690dTA6;
                    ViewGroup viewGroup15;
                    InputContent inputContentLJI;
                    Editable editable;
                    boolean z3;
                    int i5;
                    ValueAnimator valueAnimator6;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    FullPageAnimHelper fullPageAnimHelper5 = fullPageAnimHelper4;
                    boolean z4 = z2;
                    fullPageAnimHelper5.getClass();
                    Lazy lazy = FixInputContainerHeightSettings.LIZ;
                    if (((Boolean) lazy.getValue()).booleanValue() && fullPageAnimHelper5.LJIILL && (valueAnimator6 = fullPageAnimHelper5.LJIIZILJ) != null) {
                        valueAnimator6.cancel();
                    }
                    fullPageAnimHelper5.LJJIIJZLJL = true;
                    fullPageAnimHelper5.LIZLLL(false);
                    if (!z4) {
                        C1060470das c1060470das = InterfaceC1060480dat.i0;
                        C1055690dTA c1055690dTA7 = fullPageAnimHelper5.LIZ;
                        c1060470das.getClass();
                        InterfaceC1060480dat interfaceC1060480datLIZ = C1060470das.LIZ(c1055690dTA7);
                        if (interfaceC1060480datLIZ != null) {
                            interfaceC1060480datLIZ.Vu(false);
                        }
                    }
                    CommentMentionEditText commentMentionEditText = fullPageAnimHelper5.LIZJ;
                    if (commentMentionEditText != null) {
                        Editable text = commentMentionEditText.getText();
                        if (text != null && text.length() != 0) {
                            z3 = false;
                        } else {
                            z3 = true;
                        }
                        C1055690dTA c1055690dTA8 = fullPageAnimHelper5.LIZ;
                        if (c1055690dTA8 != null && c1055690dTA8.f2865t) {
                            i5 = UserPublishActiveness.INVALID_VALUE;
                        } else if (z3) {
                            i5 = 1;
                        } else {
                            i5 = fullPageAnimHelper5.LIZIZ;
                        }
                        commentMentionEditText.setMaxLines(i5);
                    }
                    ViewGroup viewGroup16 = fullPageAnimHelper5.LJ;
                    if (viewGroup16 != null) {
                        C1044620dBJ.LJJJJZI(viewGroup16, null, -2, null, null, null, null);
                    }
                    View view2 = fullPageAnimHelper5.LJIILIIL;
                    if (view2 != null) {
                        view2.setVisibility(8);
                    }
                    CommentMentionEditText commentMentionEditText2 = fullPageAnimHelper5.LIZJ;
                    if ((commentMentionEditText2 == null || commentMentionEditText2.getLineCount() <= 2) && (viewGroup14 = fullPageAnimHelper5.LJIIIZ) != null) {
                        viewGroup14.setVisibility(8);
                    }
                    if (((Boolean) lazy.getValue()).booleanValue() && (((c1055690dTA6 = fullPageAnimHelper5.LIZ) == null || (inputContentLJI = c1055690dTA6.LJI()) == null || (editable = inputContentLJI.LIZ) == null || editable.length() == 0) && (viewGroup15 = fullPageAnimHelper5.LJIIIZ) != null)) {
                        viewGroup15.setVisibility(8);
                    }
                    ImageView imageView = fullPageAnimHelper5.LJIIJ;
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    fullPageAnimHelper5.LIZ(16.0f);
                }
            });
            fullPageAnimHelper4.LJIJ = valueAnimatorOfFloat2;
            valueAnimatorOfFloat2.start();
            return;
        }
        C1060320dad c1060320dad = s.LIZJ;
        if (c1060320dad != null) {
            Boolean bool = c1060320dad.LIZ;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                if (this.e.o) {
                    if (this.q == null) {
                        return;
                    }
                    final ViewGroup viewGroup14 = this.f2882t;
                    if (C1044620dBJ.LJIILL(viewGroup14) > 0 && C1044620dBJ.LJIILL(viewGroup14) == CommentKeyboardUtils.LIZLLL(false, true) && viewGroup14 != null && viewGroup14.getVisibility() == 0) {
                        return;
                    }
                    C1053000dOp.LJI("FullEditPage: full page with keyboard animation start");
                    if (viewGroup14 != null) {
                        ViewExtensionsKt.LJIIIIZZ(viewGroup14);
                    }
                    final int iLIZLLL = CommentKeyboardUtils.LIZLLL(false, true) - C1044620dBJ.LJIILL(viewGroup14);
                    final int iLJIILL = C1044620dBJ.LJIILL(viewGroup14);
                    ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat3.setDuration(80L);
                    valueAnimatorOfFloat3.addUpdateListener(new AUListenerS1S0102000_1(iLIZLLL, iLJIILL, (View) viewGroup14, 7));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.0dff
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1044620dBJ.LJJJLL(viewGroup14, iLJIILL + iLIZLLL);
                            C1053000dOp.LJI("FullEditPage: full page with keyboard animation cancel");
                        }
                    });
                    valueAnimatorOfFloat3.start();
                    return;
                }
                final FullPageAnimHelper fullPageAnimHelper5 = this.q;
                if (fullPageAnimHelper5 == null) {
                    return;
                }
                final ViewGroup viewGroup15 = this.f2882t;
                if (C1044620dBJ.LJIILL(viewGroup15) > 0 && C1044620dBJ.LJIILL(viewGroup15) == CommentKeyboardUtils.LIZLLL(false, true) && viewGroup15 != null && viewGroup15.getVisibility() == 0) {
                    return;
                }
                C1053000dOp.LJI("FullEditPage: full page with keyboard animation start");
                final int iLJIILL2 = C1044620dBJ.LJIILL(fullPageAnimHelper5.LJFF);
                final int iLJIILL3 = C1044620dBJ.LJIILL(fullPageAnimHelper5.LJ);
                if (viewGroup15 != null) {
                    ViewExtensionsKt.LJIIIIZZ(viewGroup15);
                }
                final int iLIZLLL2 = CommentKeyboardUtils.LIZLLL(false, true) - C1044620dBJ.LJIILL(viewGroup15);
                final int iLJIILL4 = C1044620dBJ.LJIILL(viewGroup15);
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat4.setDuration(80L);
                valueAnimatorOfFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dfZ
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        int iFloatValue = (int) (((Float) animatedValue).floatValue() * iLIZLLL2);
                        C1044620dBJ.LJJJLL(fullPageAnimHelper5.LJFF, iLJIILL2 - iFloatValue);
                        C1044620dBJ.LJJJLL(fullPageAnimHelper5.LJ, iLJIILL3 - iFloatValue);
                        C1044620dBJ.LJJJLL(viewGroup15, iLJIILL4 + iFloatValue);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new Animator.AnimatorListener() { // from class: X.0dfc
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1053000dOp.LJI("FullEditPage: full page with keyboard animation end");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        C1044620dBJ.LJJJLL(fullPageAnimHelper5.LJFF, iLJIILL2 - iLIZLLL2);
                        C1044620dBJ.LJJJLL(fullPageAnimHelper5.LJ, iLJIILL3 - iLIZLLL2);
                        C1044620dBJ.LJJJLL(viewGroup15, iLJIILL4 + iLIZLLL2);
                        C1053000dOp.LJI("FullEditPage: full page with keyboard animation cancel");
                    }
                });
                valueAnimatorOfFloat4.start();
                return;
            }
            if (Intrinsics.areEqual(c1060320dad.LIZ, Boolean.FALSE)) {
                if (this.e.o) {
                    if (this.q == null) {
                        return;
                    }
                    final ViewGroup viewGroup16 = this.f2882t;
                    int iLJIILL5 = C1044620dBJ.LJIILL(viewGroup16);
                    ValueAnimator valueAnimatorOfFloat5 = ValueAnimator.ofFloat(0.0f, 1.0f);
                    valueAnimatorOfFloat5.setDuration(80L);
                    valueAnimatorOfFloat5.addUpdateListener(new AUListenerS20S0101000_1(iLJIILL5, viewGroup16, 8));
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat5, new Animator.AnimatorListener() { // from class: X.0dfb
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            C1044620dBJ.LJJJLL(viewGroup16, 0);
                            C1053000dOp.LJI("FullEditPage: full page without keyboard animation cancel");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation) {
                            Intrinsics.checkNotNullParameter(animation, "animation");
                            View view2 = viewGroup16;
                            if (view2 != null) {
                                ViewExtensionsKt.makeGone(view2);
                            }
                            C1053000dOp.LJI("FullEditPage: full page without keyboard animation end");
                        }
                    });
                    valueAnimatorOfFloat5.start();
                    return;
                }
                final FullPageAnimHelper fullPageAnimHelper6 = this.q;
                if (fullPageAnimHelper6 == null) {
                    return;
                }
                final ViewGroup viewGroup17 = this.f2882t;
                C1053000dOp.LJI("FullEditPage: full page without keyboard animation start");
                ValueAnimator valueAnimator6 = fullPageAnimHelper6.LJIIZILJ;
                if (valueAnimator6 != null && valueAnimator6.isRunning()) {
                    ValueAnimator valueAnimator7 = fullPageAnimHelper6.LJIIZILJ;
                    if (valueAnimator7 != null) {
                        valueAnimator7.cancel();
                    }
                    C1055690dTA c1055690dTA6 = fullPageAnimHelper6.LIZ;
                    if (c1055690dTA6 == null || (interfaceC1049520dJD = c1055690dTA6.B) == null) {
                        return;
                    }
                    interfaceC1049520dJD.K7(null);
                    return;
                }
                fullPageAnimHelper6.LJIJJLI = C1044620dBJ.LJIILL(viewGroup17);
                final int iLJIILL6 = C1044620dBJ.LJIILL(fullPageAnimHelper6.LJFF);
                final int iLJIILL7 = C1044620dBJ.LJIILL(fullPageAnimHelper6.LJ);
                ValueAnimator valueAnimatorOfFloat6 = ValueAnimator.ofFloat(0.0f, 1.0f);
                valueAnimatorOfFloat6.setDuration(80L);
                valueAnimatorOfFloat6.addUpdateListener(new ValueAnimator.AnimatorUpdateListener() { // from class: X.0dfX
                    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                    public final void onAnimationUpdate(ValueAnimator it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        Object animatedValue = it.getAnimatedValue();
                        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
                        float fFloatValue = ((Float) animatedValue).floatValue();
                        int i5 = (int) (fFloatValue * r1.LJIJJLI);
                        C1044620dBJ.LJJJLL(fullPageAnimHelper6.LJFF, iLJIILL6 + i5);
                        C1044620dBJ.LJJJLL(fullPageAnimHelper6.LJ, iLJIILL7 + i5);
                        C1044620dBJ.LJJJLL(viewGroup17, fullPageAnimHelper6.LJIJJLI - i5);
                    }
                });
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat6, new Animator.AnimatorListener() { // from class: X.0dfY
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        View view2 = viewGroup17;
                        if (view2 != null) {
                            ViewExtensionsKt.makeGone(view2);
                        }
                        C1053000dOp.LJI("FullEditPage: full page without keyboard animation end");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        FullPageAnimHelper fullPageAnimHelper7 = fullPageAnimHelper6;
                        C1044620dBJ.LJJJLL(fullPageAnimHelper7.LJFF, iLJIILL6 + fullPageAnimHelper7.LJIJJLI);
                        FullPageAnimHelper fullPageAnimHelper8 = fullPageAnimHelper6;
                        C1044620dBJ.LJJJLL(fullPageAnimHelper8.LJ, iLJIILL7 + fullPageAnimHelper8.LJIJJLI);
                        C1044620dBJ.LJJJLL(viewGroup17, 0);
                        C1053000dOp.LJI("FullEditPage: full page without keyboard animation cancel");
                    }
                });
                valueAnimatorOfFloat6.start();
                return;
            }
            View panelHolderView = null;
            if (!Intrinsics.areEqual(c1060320dad.LIZIZ, bool2) || (fullPageAnimHelper2 = this.q) == null || (c1055690dTA = fullPageAnimHelper2.LIZ) == null || c1055690dTA.h) {
                return;
            }
            InterfaceC1049550dJG.LLZLLIL.getClass();
            InterfaceC1049550dJG interfaceC1049550dJGLIZ = C1036370cy0.LIZ(c1055690dTA);
            if (interfaceC1049550dJGLIZ != null) {
                panelHolderView = interfaceC1049550dJGLIZ.getPanelHolderView();
            }
            C1044620dBJ.LJJJLL(panelHolderView, fullPageAnimHelper2.LJIJJLI);
            if (panelHolderView == null) {
                return;
            }
            ViewExtensionsKt.LJIIIIZZ(panelHolderView);
            return;
        }
        C1063390dfa c1063390dfa = s.LIZLLL;
        if (c1063390dfa != null) {
            FullPageAnimHelper fullPageAnimHelper7 = this.q;
            if (fullPageAnimHelper7 == null) {
                return;
            }
            int i5 = c1063390dfa.LIZ;
            boolean z3 = c1063390dfa.LIZIZ;
            View view2 = fullPageAnimHelper7.LJIILJJIL;
            if (view2 != null && (layoutParams = view2.getLayoutParams()) != null) {
                layoutParams.height = i5;
                View view3 = fullPageAnimHelper7.LJIILJJIL;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, layoutParams);
                }
            }
            View view4 = fullPageAnimHelper7.LJIILJJIL;
            if (view4 == null) {
                return;
            }
            if (!z3) {
                i2 = 8;
            }
            view4.setVisibility(i2);
            return;
        }
        if (!s.LJ || (fullPageAnimHelper = this.q) == null) {
            return;
        }
        fullPageAnimHelper.LJ();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1063300dfR(C1055690dTA inputContext, InputAnimViewModel viewModel) {
        super(inputContext, viewModel);
        Intrinsics.checkNotNullParameter(inputContext, "inputContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Fragment fragment = inputContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1060250daW.class, this, fragment);
        }
    }
}
