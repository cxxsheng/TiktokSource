package X;

import Y.AContinuationS659S0100000_4;
import Y.AUListenerS192S0100000_4;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09Eb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2379809Eb extends View {
    public final Paint a;
    public final Rect b;
    public boolean c;
    public boolean d;
    public Animator e;

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.c) {
            canvas.drawRect(this.b, this.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2379809Eb(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060117));
        paint.setAlpha(230);
        this.a = paint;
        this.b = new Rect();
        this.c = true;
        this.d = true;
    }

    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        this.b.set(0, 0, view.getWidth(), view.getHeight());
        C2145108Lu c2145108Lu = new C2145108Lu(view.getWidth(), view.getHeight());
        c2145108Lu.LIZ = iArr[0];
        c2145108Lu.LIZIZ = iArr[1];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, c2145108Lu);
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.highlight.MaskView", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_highlight_MaskView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setShowMask(boolean z) {
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        if (z) {
            this.c = true;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.a.getAlpha(), 230);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 217));
            valueAnimatorOfInt.setDuration(250L);
            this.e = valueAnimatorOfInt;
            C421510GXy.LIZ(valueAnimatorOfInt).continueWith(new AContinuationS659S0100000_4(this, 4));
            return;
        }
        if (this.d) {
            this.c = false;
            invalidate();
        } else {
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.a.getAlpha(), 0);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(this, 218));
            valueAnimatorOfInt2.setDuration(250L);
            this.e = valueAnimatorOfInt2;
            C421510GXy.LIZ(valueAnimatorOfInt2).continueWith(new AContinuationS659S0100000_4(this, 5));
        }
        this.d = false;
    }
}
