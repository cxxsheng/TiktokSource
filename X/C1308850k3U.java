package X;

import Y.ACListenerS65S0100000_28;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.teen.commonfeed.abtest.TeenEnableAutoPlayExperiment;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenNotifyLastAwemeInListEvent;
import com.ss.android.ugc.aweme.teen.commonfeed.api.events.TeenUpdateAutoPlayButtonEvent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import t.TimonTransmit;

/* renamed from: X.0k3U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1308850k3U extends AbstractC1309630k4k implements Observer<C09BC> {
    public DuxImageView j;
    public DuxImageView k;
    public DuxTextView l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f3147m;
    public boolean n;

    @Override // X.AbstractC1309630k4k
    public final void LJIIJ() {
        EventBusWrapper.unregister(this);
        C1318760kJT c1318760kJT = this.a;
        if (c1318760kJT != null) {
            c1318760kJT.dl1(this);
        }
    }

    public static boolean LJIILIIL() {
        boolean zLIZ = ((C1308930k3c) TeenEnableAutoPlayExperiment.LIZIZ.getValue()).LIZ();
        Boolean value = C1308860k3V.LIZ.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return zLIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1308850k3U(View view) {
        super(view);
        Intrinsics.checkNotNullParameter(view, "view");
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIZ(C1318760kJT c1318760kJT) {
        c1318760kJT.al1("on_play_progress_change", this, false);
        c1318760kJT.al1("on_play_completed", this, false);
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void handelLastAwemeInListEvent(TeenNotifyLastAwemeInListEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.n = event.isLast();
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void updateAutoPlayButtonEvent(TeenUpdateAutoPlayButtonEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        LJIILJJIL(event.LIZ);
    }

    @Override // X.AbstractC1309630k4k
    public final void LJIIIIZZ(View view) {
        EventBusWrapper.register(this);
        if ((view instanceof ConstraintLayout) && view != null) {
            this.j = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6__res_0x7f0aaa54);
            this.k = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z7a);
            this.l = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.z6_);
            LJIILJJIL(Boolean.valueOf(LJIILIIL()));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS65S0100000_28(this, 79));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(java.lang.Boolean r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L3
            return
        L3:
            boolean r0 = r3.f3147m
            if (r0 != 0) goto L4d
            com.bytedance.dux.image.DuxImageView r0 = r3.j
            r2 = 0
            if (r0 == 0) goto L70
            float r0 = r0.getAlpha()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L14:
            r1 = 1065353216(0x3f800000, float:1.0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L40
            com.bytedance.dux.image.DuxImageView r0 = r3.j
            if (r0 == 0) goto L6e
            float r0 = r0.getScaleX()
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
        L28:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L40
            com.bytedance.dux.image.DuxImageView r0 = r3.j
            if (r0 == 0) goto L3a
            float r0 = r0.getScaleY()
            java.lang.Float r2 = java.lang.Float.valueOf(r0)
        L3a:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r1)
            if (r0 != 0) goto L4d
        L40:
            com.bytedance.dux.image.DuxImageView r0 = r3.j
            if (r0 == 0) goto L4d
            r0.setAlpha(r1)
            r0.setScaleX(r1)
            r0.setScaleY(r1)
        L4d:
            com.bytedance.dux.image.DuxImageView r1 = r3.j
            if (r1 == 0) goto L58
            boolean r0 = r4.booleanValue()
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r1, r0)
        L58:
            com.bytedance.dux.image.DuxImageView r1 = r3.k
            if (r1 == 0) goto L65
            boolean r0 = r4.booleanValue()
            r0 = r0 ^ 1
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r1, r0)
        L65:
            com.bytedance.dux.text.DuxTextView r1 = r3.l
            if (r1 == 0) goto L6d
            r0 = 0
            com.bytedance.dux.tools.ViewExtensionsKt.LJIIJJI(r1, r0)
        L6d:
            return
        L6e:
            r0 = r2
            goto L28
        L70:
            r0 = r2
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1308850k3U.LJIILJJIL(java.lang.Boolean):void");
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        Integer num;
        DuxImageView duxImageView;
        C09BC c09bc = (C09BC) obj;
        if (c09bc != null) {
            String str = c09bc.LIZ;
            int iHashCode = str.hashCode();
            if (iHashCode != -1121670825) {
                if (iHashCode == 1293554016 && str.equals("on_play_completed")) {
                    LJIILJJIL(Boolean.valueOf(LJIILIIL()));
                    return;
                }
                return;
            }
            if (!str.equals("on_play_progress_change")) {
                return;
            }
            Object obj2 = c09bc.LIZIZ;
            if (obj2 == null) {
                obj2 = null;
            }
            Long l = (Long) obj2;
            if (l == null) {
                return;
            }
            long jLongValue = l.longValue();
            Boolean value = C1308860k3V.LIZ.getValue();
            Boolean bool = Boolean.FALSE;
            if (Intrinsics.areEqual(value, bool)) {
                LJIILJJIL(bool);
                return;
            }
            Aweme aweme = this.d;
            if (aweme == null || (num = aweme.duration) == null || num.intValue() < 5000 || this.n) {
                return;
            }
            int iIntValue = num.intValue() - 5000;
            int i = iIntValue + 600;
            if (0 <= jLongValue && jLongValue < iIntValue) {
                LJIILJJIL(Boolean.valueOf(LJIILIIL()));
                return;
            }
            if (iIntValue <= jLongValue && jLongValue < i) {
                if (this.f3147m || (duxImageView = this.j) == null || this.l == null) {
                    return;
                }
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(duxImageView, "alpha", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.j, "scaleX", 1.0f, 0.0f);
                ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.j, "scaleY", 1.0f, 0.0f);
                objectAnimatorOfFloat.setDuration(300L);
                objectAnimatorOfFloat2.setDuration(300L);
                objectAnimatorOfFloat3.setDuration(300L);
                ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.l, "alpha", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(this.l, "scaleX", 0.0f, 1.0f);
                ObjectAnimator objectAnimatorOfFloat6 = ObjectAnimator.ofFloat(this.l, "scaleY", 0.0f, 1.0f);
                objectAnimatorOfFloat4.setDuration(300L);
                objectAnimatorOfFloat5.setDuration(300L);
                objectAnimatorOfFloat6.setDuration(300L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3);
                AnimatorSet animatorSet2 = new AnimatorSet();
                animatorSet2.playTogether(objectAnimatorOfFloat4, objectAnimatorOfFloat5, objectAnimatorOfFloat6);
                AnimatorSet animatorSet3 = new AnimatorSet();
                animatorSet3.playSequentially(animatorSet, animatorSet2);
                TimonTransmit.android_animation_Animator_addListener(animatorSet3, new Animator.AnimatorListener() { // from class: X.0k3a
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.f3147m = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.f3147m = false;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        this.a.f3147m = true;
                    }
                });
                animatorSet3.start();
                return;
            }
            String strValueOf = String.valueOf(((num.intValue() - (jLongValue % num.intValue())) / 1000) + 1);
            DuxImageView duxImageView2 = this.j;
            if (duxImageView2 != null) {
                duxImageView2.setVisibility(8);
            }
            DuxImageView duxImageView3 = this.k;
            if (duxImageView3 != null) {
                duxImageView3.setVisibility(8);
            }
            DuxTextView duxTextView = this.l;
            if (duxTextView != null) {
                duxTextView.setVisibility(0);
            }
            DuxTextView duxTextView2 = this.l;
            if (duxTextView2 == null) {
                return;
            }
            duxTextView2.setText(strValueOf);
        }
    }
}
