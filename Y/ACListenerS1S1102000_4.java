package Y;

import X.C0XNL;
import X.InterfaceC2050207tp;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceCollapsingTextView;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.sticker.prop.view.CollapsingTextView;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import t.TimonTransmit;

/* loaded from: classes45.dex */
public class ACListenerS1S1102000_4 implements View.OnClickListener {
    public final int $t;
    public int i2;
    public int i3;
    public Object l1;
    public String s0;

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        switch (this.$t) {
            case 0:
                onClick$0(this, view);
                break;
            case 1:
                onClick$1(this, view);
                break;
        }
    }

    public static final void onClick$1(ACListenerS1S1102000_4 aCListenerS1S1102000_4, View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ$0(aCListenerS1S1102000_4, view);
        } else {
            OperateMonitor.onClick(view, ACListenerS1S1102000_4.class.getName());
            LIZ$0(aCListenerS1S1102000_4, view);
        }
    }

    public static final void onClick$0(ACListenerS1S1102000_4 aCListenerS1S1102000_4, View view) {
        ValueAnimator valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2;
        final CommerceCollapsingTextView commerceCollapsingTextView = (CommerceCollapsingTextView) aCListenerS1S1102000_4.l1;
        int i = aCListenerS1S1102000_4.i2;
        int i2 = aCListenerS1S1102000_4.i3;
        final String str = aCListenerS1S1102000_4.s0;
        boolean z = !commerceCollapsingTextView.d;
        commerceCollapsingTextView.d = z;
        if (commerceCollapsingTextView.f) {
            int i3 = -commerceCollapsingTextView.e;
            if (!z) {
                valueAnimatorOfInt = ValueAnimator.ofInt(i3, 0);
            } else {
                valueAnimatorOfInt = ValueAnimator.ofInt(0, i3);
            }
            if (!commerceCollapsingTextView.d) {
                valueAnimatorOfInt2 = ValueAnimator.ofInt(i, i2);
            } else {
                valueAnimatorOfInt2 = ValueAnimator.ofInt(i2, i);
            }
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(commerceCollapsingTextView, 64));
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(commerceCollapsingTextView, 65));
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07to
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    CommerceCollapsingTextView commerceCollapsingTextView2 = commerceCollapsingTextView;
                    if (commerceCollapsingTextView2.d) {
                        commerceCollapsingTextView2.h.setText(str);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    CommerceCollapsingTextView commerceCollapsingTextView2 = commerceCollapsingTextView;
                    if (!commerceCollapsingTextView2.d) {
                        commerceCollapsingTextView2.h.setText(commerceCollapsingTextView2.c);
                    }
                }
            });
            animatorSet.play(valueAnimatorOfInt2).with(valueAnimatorOfInt);
            animatorSet.setDuration(400L);
            animatorSet.start();
        } else {
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) commerceCollapsingTextView.j.getLayoutParams();
            if (commerceCollapsingTextView.d) {
                layoutParams.topMargin = -commerceCollapsingTextView.e;
                commerceCollapsingTextView.h.setText(str);
            } else {
                layoutParams.topMargin = 0;
                commerceCollapsingTextView.h.setText(commerceCollapsingTextView.c);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(commerceCollapsingTextView.j, layoutParams);
            InterfaceC2050207tp interfaceC2050207tp = commerceCollapsingTextView.l;
            if (interfaceC2050207tp != null) {
                interfaceC2050207tp.LIZ(commerceCollapsingTextView.f9124m);
            }
        }
        commerceCollapsingTextView.i.setText(commerceCollapsingTextView.a);
        if (!commerceCollapsingTextView.d) {
            commerceCollapsingTextView.j.setVisibility(8);
        }
    }

    public static void LIZ$0(ACListenerS1S1102000_4 aCListenerS1S1102000_4, View view) {
        String str;
        String simpleName;
        int i;
        ValueAnimator valueAnimatorOfInt;
        ValueAnimator valueAnimatorOfInt2;
        final CollapsingTextView collapsingTextView = (CollapsingTextView) aCListenerS1S1102000_4.l1;
        boolean z = !collapsingTextView.e;
        collapsingTextView.e = z;
        if (collapsingTextView.g) {
            int i2 = aCListenerS1S1102000_4.i2;
            int i3 = aCListenerS1S1102000_4.i3;
            final String str2 = aCListenerS1S1102000_4.s0;
            int i4 = -collapsingTextView.f;
            int i5 = 180;
            if (!z) {
                i = 0;
            } else {
                i = 180;
                i5 = 0;
            }
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(collapsingTextView.k, "rotation", i, i5);
            if (!collapsingTextView.e) {
                valueAnimatorOfInt = ValueAnimator.ofInt(i4, 0);
            } else {
                valueAnimatorOfInt = ValueAnimator.ofInt(0, i4);
            }
            if (!collapsingTextView.e) {
                valueAnimatorOfInt2 = ValueAnimator.ofInt(i2, i3);
            } else {
                valueAnimatorOfInt2 = ValueAnimator.ofInt(i3, i2);
            }
            valueAnimatorOfInt.setInterpolator(new AccelerateDecelerateInterpolator());
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(collapsingTextView, 205));
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(collapsingTextView, 206));
            AnimatorSet animatorSet = new AnimatorSet();
            TimonTransmit.android_animation_Animator_addListener(animatorSet, new AnimatorListenerAdapter() { // from class: X.07tq
                public DelegateAnimatorListener _d_p;

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationEnd(Animator animator) {
                    super.onAnimationEnd(animator);
                    CollapsingTextView collapsingTextView2 = collapsingTextView;
                    if (collapsingTextView2.e) {
                        collapsingTextView2.i.setText(str2);
                    }
                }

                @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
                public final void onAnimationStart(Animator animator) {
                    super.onAnimationStart(animator);
                    CollapsingTextView collapsingTextView2 = collapsingTextView;
                    if (!collapsingTextView2.e) {
                        collapsingTextView2.i.setText(collapsingTextView2.d);
                    }
                }
            });
            animatorSet.play(valueAnimatorOfInt2).with(valueAnimatorOfInt).with(objectAnimatorOfFloat);
            animatorSet.setDuration(400L);
            animatorSet.start();
        } else {
            String str3 = aCListenerS1S1102000_4.s0;
            RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) collapsingTextView.l.getLayoutParams();
            if (collapsingTextView.e) {
                layoutParams.topMargin = -collapsingTextView.f;
                collapsingTextView.i.setText(str3);
                collapsingTextView.k.setRotation(0.0f);
            } else {
                layoutParams.topMargin = 0;
                collapsingTextView.i.setText(collapsingTextView.d);
                collapsingTextView.k.setRotation(180.0f);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(collapsingTextView.l, layoutParams);
        }
        CollapsingTextView collapsingTextView2 = (CollapsingTextView) aCListenerS1S1102000_4.l1;
        TextView textView = collapsingTextView2.j;
        if (collapsingTextView2.e) {
            str = collapsingTextView2.a;
        } else {
            str = collapsingTextView2.b;
        }
        textView.setText(str);
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                String strLIZ = v2.LIZ();
                StringBuilder sb = new StringBuilder();
                sb.append(System.currentTimeMillis());
                sb.append(",2,");
                sb.append(aCListenerS1S1102000_4.toString());
                sb.append(',');
                if (view == null) {
                    simpleName = null;
                } else {
                    simpleName = view.getClass().getSimpleName();
                }
                sb.append(simpleName);
                sb.append(',');
                sb.append(strLIZ);
                C0XNL.LIZJ.LIZ(sb.toString());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.st.pro10.v.CollapsingTextView$1", "com_ss_android_ugc_aweme_sticker_prop_view_CollapsingTextView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public ACListenerS1S1102000_4(Object obj, int i, int i2, String str, int i3) {
        this.$t = i3;
        this.l1 = obj;
        this.i2 = i;
        this.i3 = i2;
        this.s0 = str;
    }
}
