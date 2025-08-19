package X;

import Y.AUListenerS32S0101000_49;
import Y.AUListenerS8S0102000_49;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.ValueAnimator;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.root.servicelogic.ChatScreenSizeLogic;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1E4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279631E4o extends AbstractC2279621E4n {
    public final ChatScreenSizeLogic LJFF;
    public final String LJI;
    public int LJII;

    @Override // X.AbstractC2279621E4n
    public final String LIZJ() {
        return this.LJI;
    }

    @Override // X.AbstractC2279621E4n
    public final void LIZLLL() {
        int height = this.LIZ.getHeight();
        if (height <= 0) {
            this.LIZ.setVisibility(8);
            InterfaceC2279671E4s interfaceC2279671E4s = this.LJ;
            if (interfaceC2279671E4s != null) {
                interfaceC2279671E4s.onHideDone();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("do hide origHeight:");
        sb.append(height);
        IMLog.LIZ(StringBuilderCache.release(sb));
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        valueAnimatorOfFloat.setDuration(250L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS32S0101000_49(this, height, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1E4p
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                IMLog iMLog = IMLog.LIZ;
                this.a.LIZ.setAlpha(0.0f);
                this.a.LIZ.setVisibility(8);
                InterfaceC2279671E4s interfaceC2279671E4s2 = this.a.LJ;
                if (interfaceC2279671E4s2 != null) {
                    interfaceC2279671E4s2.onHideDone();
                }
            }
        });
        this.LIZLLL = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }

    @Override // X.AbstractC2279621E4n
    public final void LJ() {
        int iLJIJI;
        int height = this.LIZ.getHeight();
        if (this.LIZIZ) {
            int i = this.LIZ.getLayoutParams().height;
            if (i > 0) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("do show use savedLayoutHeight:");
                sb.append(i);
                IMLog.LIZ(StringBuilderCache.release(sb));
                LJFF(height, i);
                return;
            }
            if (this.LJII <= 0) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("do show use savedTargetHeight:");
            sb2.append(this.LJII);
            IMLog.LIZ(StringBuilderCache.release(sb2));
            LJFF(height, this.LJII);
            return;
        }
        Object parent = this.LIZ.getParent();
        Intrinsics.checkNotNull(parent, "null cannot be cast to non-null type android.view.View");
        View view = (View) parent;
        if (view.getWidth() > 0) {
            iLJIJI = view.getWidth();
        } else {
            iLJIJI = this.LJFF.LJIJI();
        }
        this.LIZ.measure(View.MeasureSpec.makeMeasureSpec(iLJIJI, Integer.MIN_VALUE), View.MeasureSpec.makeMeasureSpec(this.LJFF.LJIJ(), Integer.MIN_VALUE));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("do show use measuredHeight:");
        sb3.append(this.LIZ.getMeasuredHeight());
        IMLog.LIZ(StringBuilderCache.release(sb3));
        LJFF(height, this.LIZ.getMeasuredHeight());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2279631E4o(View targetView, ChatScreenSizeLogic chatScreenSizeLogic) {
        super(targetView, false);
        Intrinsics.checkNotNullParameter(targetView, "targetView");
        Intrinsics.checkNotNullParameter(chatScreenSizeLogic, "chatScreenSizeLogic");
        this.LJFF = chatScreenSizeLogic;
        this.LJI = "HeightLayoutAnim";
        this.LJII = Integer.MIN_VALUE;
    }

    public final void LJFF(int i, int i2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("targetHeight is ");
        sb.append(i2);
        IMLog.LIZ(StringBuilderCache.release(sb));
        this.LJII = i2;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setDuration(300L);
        valueAnimatorOfFloat.addUpdateListener(new AUListenerS8S0102000_49(this, i2, i, 1));
        TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new AnimatorListenerAdapter() { // from class: X.1E4r
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation, boolean z) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                IMLog iMLog = IMLog.LIZ;
                InterfaceC2279671E4s interfaceC2279671E4s = this.a.LJ;
                if (interfaceC2279671E4s != null) {
                    interfaceC2279671E4s.onShowDone();
                }
            }
        });
        this.LIZLLL = valueAnimatorOfFloat;
        valueAnimatorOfFloat.start();
    }
}
