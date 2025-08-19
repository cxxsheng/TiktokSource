package X;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Dialog;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.AbsoluteSizeSpan;
import android.view.View;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ug.sdk.luckycat.impl.bigredpacket.model.RedPacketModel;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ViewType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0fiM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1141990fiM extends AbstractC1141970fiK<C1141870fiA> {
    public Boolean LIZIZ;

    @Override // X.AbstractC1141970fiK
    public final void LJFF() {
        this.LIZ.setContentView(R.layout.__res_0x7f0d14ba);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1141990fiM(Dialog dialog) {
        super(dialog);
        Intrinsics.checkNotNullParameter(dialog, "dialog");
    }

    @Override // X.AbstractC1141970fiK
    public final void LJII(final C1141910fiE callback) {
        final LottieAnimationView lottieAnimationView;
        Intrinsics.checkNotNullParameter(callback, "callback");
        View viewLJIIIIZZ = LJIIIIZZ(C1142530fjE.LIZIZ);
        if (viewLJIIIIZZ != null) {
            viewLJIIIIZZ.setVisibility(4);
        }
        View viewLIZIZ = LIZIZ();
        if (viewLIZIZ != null && (lottieAnimationView = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.skw)) != null) {
            lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03gQ
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animation) {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                    int i;
                    Intrinsics.checkNotNullParameter(animation, "animation");
                    lottieAnimationView.setVisibility(4);
                    C1141990fiM c1141990fiM = this;
                    AnimatorListenerAdapter animatorListenerAdapter = callback;
                    View viewLIZIZ2 = c1141990fiM.LIZIZ();
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
                    if (viewLIZIZ2 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr5);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                    }
                    View viewLIZIZ3 = c1141990fiM.LIZIZ();
                    if (viewLIZIZ3 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.vr4);
                    } else {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                    }
                    boolean zAreEqual = Intrinsics.areEqual(c1141990fiM.LIZIZ, Boolean.TRUE);
                    View viewLIZIZ4 = c1141990fiM.LIZIZ();
                    if (zAreEqual) {
                        if (viewLIZIZ4 != null) {
                            i = R.id.vr__res_0x7f0a8eac;
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, i);
                        }
                    } else if (viewLIZIZ4 != null) {
                        i = R.id.vr__res_0x7f0a8eab;
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, i);
                    }
                    ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "alpha", 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "alpha", 1.0f, 0.0f);
                    ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleX", 1.0f, 1.4f);
                    ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleX", 1.0f, 1.4f);
                    ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "scaleY", 1.0f, 1.4f);
                    ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "scaleY", 1.0f, 1.4f);
                    ObjectAnimator objectAnimatorOfFloat7 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "translationY", 0.0f, -814.0f);
                    ObjectAnimator objectAnimatorOfFloat8 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "translationY", 0.0f, 705.0f);
                    ObjectAnimator objectAnimatorOfFloat9 = ObjectAnimator.ofFloat(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "translationY", 0.0f, -814.0f);
                    final AnimatorSet animatorSet = new AnimatorSet();
                    animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
                    animatorSet.setDuration(250L);
                    TimonTransmit.android_animation_Animator_addListener(animatorSet, animatorListenerAdapter);
                    AnimatorSet animatorSet2 = new AnimatorSet();
                    animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat5, objectAnimatorOfFloat7, objectAnimatorOfFloat4, objectAnimatorOfFloat6, objectAnimatorOfFloat8, objectAnimatorOfFloat9);
                    animatorSet2.setDuration(250L);
                    animatorSet2.setInterpolator(new C1383490lzs());
                    TimonTransmit.android_animation_Animator_addListener(animatorSet2, new AnimatorListenerAdapter() { // from class: X.03ZN
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animation2) {
                            Intrinsics.checkNotNullParameter(animation2, "animation");
                            animatorSet.start();
                        }
                    });
                    animatorSet2.start();
                }
            });
            lottieAnimationView.playAnimation();
        }
    }

    @Override // X.AbstractC1141970fiK
    public final View LIZJ(ViewType type) {
        View viewLIZIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        if (type == C1142530fjE.LJ) {
            View viewLIZIZ2 = LIZIZ();
            if (viewLIZIZ2 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.root);
        }
        if (type == C1142530fjE.LIZLLL) {
            View viewLIZIZ3 = LIZIZ();
            if (viewLIZIZ3 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.b1);
        }
        if (type == C1142530fjE.LIZ) {
            View viewLIZIZ4 = LIZIZ();
            if (viewLIZIZ4 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.oft);
        }
        if (type == C1142530fjE.LIZJ) {
            View viewLIZIZ5 = LIZIZ();
            if (viewLIZIZ5 == null) {
                return null;
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3w);
        }
        if (type != C1142530fjE.LIZIZ || (viewLIZIZ = LIZIZ()) == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id.f3z);
    }

    @Override // X.AbstractC1141970fiK
    public final void LIZ(C1141870fiA c1141870fiA) {
        boolean z;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        String string;
        int iLIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        C1141870fiA c1141870fiA2 = c1141870fiA;
        if (c1141870fiA2 != null) {
            if (c1141870fiA2.LIZ() > 0) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            this.LIZIZ = boolValueOf;
            Boolean bool = Boolean.TRUE;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = null;
            if (Intrinsics.areEqual(boolValueOf, bool)) {
                View viewLIZIZ2 = LIZIZ();
                if (viewLIZIZ2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ2, R.id.vr__res_0x7f0a8eac)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.setVisibility(0);
                }
                View viewLIZIZ3 = LIZIZ();
                if (viewLIZIZ3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ3, R.id.vr__res_0x7f0a8eab)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8.setVisibility(4);
                }
                View viewLIZIZ4 = LIZIZ();
                if (viewLIZIZ4 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ4, R.id.f31);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = null;
                }
                TextView textView = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
                if (textView != null) {
                    textView.setText(c1141870fiA2.LJJIFFI());
                }
                if (Intrinsics.areEqual(c1141870fiA2.LJJIIJZLJL(), bool) && (viewLIZIZ = LIZIZ()) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ, R.id._2e__res_0x7f0ab8dd)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7.setVisibility(8);
                }
                if (TextUtils.equals(c1141870fiA2.LIZIZ(), "gold")) {
                    string = this.LIZ.getContext().getString(R.string.__res_0x7f113738);
                } else {
                    string = this.LIZ.getContext().getString(R.string.__res_0x7f113754);
                }
                Intrinsics.checkNotNull(string);
                if (c1141870fiA2.LIZ() <= 0) {
                    iLIZ = 3800;
                } else {
                    iLIZ = c1141870fiA2.LIZ();
                }
                String formatPrice = RedPacketModel.getFormatPrice(iLIZ);
                int iDip2Px = (int) UIUtils.dip2Px(this.LIZ.getContext(), 15.5f);
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append((CharSequence) formatPrice);
                SpannableString spannableString = new SpannableString(string);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new AbsoluteSizeSpan(iDip2Px, false), 0, string.length(), 33);
                spannableStringBuilder.append((CharSequence) spannableString);
                View viewLIZIZ5 = LIZIZ();
                if (viewLIZIZ5 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ5, R.id.f3y);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = null;
                }
                TextView textView2 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
                if (textView2 != null) {
                    textView2.setText(spannableStringBuilder);
                }
            } else {
                View viewLIZIZ6 = LIZIZ();
                if (viewLIZIZ6 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ6, R.id.vr__res_0x7f0a8eac)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(4);
                }
                View viewLIZIZ7 = LIZIZ();
                if (viewLIZIZ7 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ7, R.id.vr__res_0x7f0a8eab)) != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(0);
                }
                View viewLIZIZ8 = LIZIZ();
                if (viewLIZIZ8 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ8, R.id.f30);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
                }
                TextView textView3 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                if (textView3 != null) {
                    textView3.setText(c1141870fiA2.LJJIFFI());
                }
                View viewLIZIZ9 = LIZIZ();
                if (viewLIZIZ9 != null) {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ9, R.id.f33);
                } else {
                    viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
                }
                TextView textView4 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                if (textView4 != null) {
                    textView4.setText(c1141870fiA2.LJIIL());
                }
            }
            View viewLIZIZ10 = LIZIZ();
            if (viewLIZIZ10 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewLIZIZ10, R.id.f3x);
            }
            TextView textView5 = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
            if (textView5 != null) {
                String strLJJI = c1141870fiA2.LJJI();
                if (strLJJI == null) {
                    strLJJI = "可提现至支付宝";
                }
                textView5.setText(strLJJI);
            }
        }
    }
}
