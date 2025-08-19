package com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi;

import X.C0PZD;
import X.C0XNL;
import X.C1621630sBy;
import X.C651960Pax;
import Y.AConsumerS102S0100000_15;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.livesdk.chatroom.utils.LiveImageUtils;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes8.dex */
public final class KtvOpusMicLabelAnim extends C0PZD {
    public LinearLayout i;
    public HSImageView j;
    public View k;
    public final AnimatorSet l;

    /* renamed from: m, reason: collision with root package name */
    public int f6754m;
    public final ObjectAnimator n;

    @Override // X.C0PZD
    public int getLayout() {
        return R.layout.__res_0x7f0d37bc;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0048  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() {
        /*
            r9 = this;
            android.content.Context r1 = r9.getContext()
            int r0 = r9.getLayout()
            android.widget.FrameLayout.inflate(r1, r0, r9)
            r0 = 2131385780(0x7f0a5db4, float:1.8392E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.LinearLayout r0 = (android.widget.LinearLayout) r0
            r9.i = r0
            r0 = 2131385783(0x7f0a5db7, float:1.8392006E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            r9.k = r0
            X.0BUj r0 = r9.getConfig()
            java.lang.String[] r4 = r0.LIZLLL
            r8 = 0
            if (r4 == 0) goto L48
            java.util.ArrayList r3 = new java.util.ArrayList
            int r0 = r4.length
            r3.<init>(r0)
            int r2 = r4.length
            r1 = 0
        L30:
            if (r1 >= r2) goto L42
            r0 = r4[r1]
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r3.add(r0)
            int r1 = r1 + 1
            goto L30
        L42:
            int[] r2 = kotlin.collections.CollectionsKt.toIntArray(r3)
            if (r2 != 0) goto L4a
        L48:
            int[] r2 = new int[r8]
        L4a:
            r7 = 2
            int[] r1 = new int[r7]
            java.lang.String r0 = "#8F83F7"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r1[r8] = r0
            java.lang.String r0 = "#5553F6"
            int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
            r6 = 1
            r1[r6] = r0
            int r0 = r2.length
            r5 = 8
            r4 = 0
            if (r0 <= r6) goto L95
            android.graphics.drawable.GradientDrawable r3 = new android.graphics.drawable.GradientDrawable
            android.graphics.drawable.GradientDrawable$Orientation r0 = android.graphics.drawable.GradientDrawable.Orientation.LEFT_RIGHT
            r3.<init>(r0, r1)
            r3.setShape(r8)
            r0 = 200(0xc8, float:2.8E-43)
            float r2 = X.C1621630sBy.LJJIJ(r0)
            float[] r1 = new float[r5]
            r1[r8] = r4
            r1[r6] = r4
            r1[r7] = r2
            r0 = 3
            r1[r0] = r2
            r0 = 4
            r1[r0] = r4
            r0 = 5
            r1[r0] = r4
            r0 = 6
            r1[r0] = r4
            r0 = 7
            r1[r0] = r4
            r3.setCornerRadii(r1)
            android.view.View r0 = r9.k
            if (r0 == 0) goto L95
            r0.setBackground(r3)
        L95:
            android.widget.LinearLayout r0 = r9.i
            if (r0 == 0) goto L9c
            r0.setVisibility(r5)
        L9c:
            android.view.View r0 = r9.k
            if (r0 == 0) goto La3
            r0.setAlpha(r4)
        La3:
            r0 = 2131385784(0x7f0a5db8, float:1.8392008E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            android.widget.TextView r0 = (android.widget.TextView) r0
            r9.setMicLabelContent(r0)
            r0 = 2131385785(0x7f0a5db9, float:1.839201E38)
            android.view.View r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(r9, r0)
            com.bytedance.android.live.core.widget.HSImageView r0 = (com.bytedance.android.live.core.widget.HSImageView) r0
            r9.j = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvOpusMicLabelAnim.LIZIZ():void");
    }

    public final void setUserAvatar(IImageModel iImageModel) {
        LiveImageUtils.LJJI(this.j, iImageModel);
    }

    @Override // X.C0PZD, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ktv1.v.mid1.KtvOpusMicLabelAnim", "com_bytedance_android_livesdk_ktvimpl_ktvroom_view_midi_KtvOpusMicLabelAnim_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KtvOpusMicLabelAnim(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.l = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(getMicLabelContent(), "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(250L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.0Paz
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                this.a.getClass();
            }
        });
        this.n = objectAnimatorOfFloat;
    }

    @Override // X.C0PZD
    public final void LIZ(int i, String str, String labelTag) {
        Intrinsics.checkNotNullParameter(labelTag, "labelTag");
        super.LIZ(i, str, labelTag);
        LinearLayout linearLayout = this.i;
        if (linearLayout != null) {
            linearLayout.measure(0, 0);
        }
        LinearLayout linearLayout2 = this.i;
        if (linearLayout2 != null) {
            linearLayout2.setVisibility(0);
        }
        View view = this.k;
        if (view != null) {
            view.setAlpha(1.0f);
        }
        int iLIZJ = C1621630sBy.LIZJ(230.0f);
        this.f6754m = iLIZJ;
        View view2 = this.k;
        final C651960Pax c651960Pax = new C651960Pax(view2);
        if (view2 != null) {
            ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
            if (layoutParams != null) {
                layoutParams.width = iLIZJ;
            }
            view2.requestLayout();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(c651960Pax, "width", this.f6754m, (int) C1621630sBy.LIZIZ(30.0f));
        objectAnimatorOfInt.setDuration(500L);
        TimonTransmit.android_animation_Animator_addListener(objectAnimatorOfInt, new AnimatorListenerAdapter() { // from class: X.0Pav
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                ViewGroup.LayoutParams layoutParams2;
                Intrinsics.checkNotNullParameter(animation, "animation");
                TextView micLabelContent = this.a.getMicLabelContent();
                if (micLabelContent != null) {
                    micLabelContent.setAlpha(1.0f);
                }
                LinearLayout linearLayout3 = this.a.i;
                if (linearLayout3 != null) {
                    linearLayout3.setVisibility(8);
                }
                C651960Pax c651960Pax2 = c651960Pax;
                int i2 = this.a.f6754m;
                View view3 = c651960Pax2.LIZ;
                if (view3 != null && (layoutParams2 = view3.getLayoutParams()) != null) {
                    layoutParams2.width = i2;
                }
                View view4 = c651960Pax2.LIZ;
                if (view4 != null) {
                    view4.requestLayout();
                }
                this.a.setAnimShowing(false);
                C0PZF labelAnimCallback = this.a.getLabelAnimCallback();
                if (labelAnimCallback != null) {
                    labelAnimCallback.onAnimEnd();
                }
            }
        });
        this.l.playTogether(objectAnimatorOfInt, this.n);
        setTimerDisposable(Observable.timer(3L, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS899S0100000_15(this, 597), 267)));
    }
}
