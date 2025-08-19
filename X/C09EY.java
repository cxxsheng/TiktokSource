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
import com.common.utils.UExKt;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09EY, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C09EY extends C2145408Lx {
    public static final int f = (int) Math.rint(UExKt.dp(6));
    public final Paint b;
    public final Rect c;
    public boolean d;
    public Animator e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C09EY(Context context) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        if (C1865790yXm.LJIILJJIL()) {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060f37);
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060f2f);
        }
        paint.setColor(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2);
        paint.setAlpha(0);
        this.b = paint;
        this.c = new Rect();
    }

    @Override // X.C2145408Lx
    public final void LIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.LIZ(view);
        this.c.set(0, 0, view.getWidth(), view.getHeight());
        Rect rect = this.c;
        int i = f;
        int i2 = -i;
        rect.inset(i2, i2);
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        C2145108Lu c2145108Lu = new C2145108Lu(view.getWidth(), view.getHeight());
        c2145108Lu.LIZ = iArr[0] - i;
        c2145108Lu.LIZIZ = iArr[1] - i;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, c2145108Lu);
    }

    @Override // X.C2145408Lx
    public final void LIZIZ(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.d) {
            float fCenterX = this.c.centerX();
            int i = f;
            canvas.drawCircle(fCenterX + i, this.c.centerY() + i, this.c.width() / 2, this.b);
        }
        int iSave = canvas.save();
        int i2 = f;
        canvas.translate(i2, i2);
        super.LIZIZ(canvas);
        canvas.restoreToCount(iSave);
    }

    @Override // X.C2145408Lx, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.sky3.highlight.HeaderCloneView", "com_ss_android_ugc_aweme_im_sdk_chat_skylightinteractive_highlight_HeaderCloneView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setShowBorder(boolean z) {
        Animator animator = this.e;
        if (animator != null) {
            animator.cancel();
        }
        if (z) {
            this.d = true;
            ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt(this.b.getAlpha(), 31);
            valueAnimatorOfInt.setDuration(250L);
            valueAnimatorOfInt.addUpdateListener(new AUListenerS192S0100000_4(this, 215));
            this.e = valueAnimatorOfInt;
            C421510GXy.LIZ(valueAnimatorOfInt).continueWith(new AContinuationS659S0100000_4(this, 2));
            return;
        }
        ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt(this.b.getAlpha(), 0);
        valueAnimatorOfInt2.setDuration(250L);
        valueAnimatorOfInt2.addUpdateListener(new AUListenerS192S0100000_4(this, 216));
        this.e = valueAnimatorOfInt2;
        C421510GXy.LIZ(valueAnimatorOfInt2).continueWith(new AContinuationS659S0100000_4(this, 3));
    }

    @Override // X.C2145408Lx, android.view.View
    public final void onMeasure(int i, int i2) {
        View view;
        WeakReference<View> cloneRef = getCloneRef();
        if (cloneRef != null && (view = cloneRef.get()) != null) {
            int measuredWidth = view.getMeasuredWidth();
            int i3 = f;
            setMeasuredDimension(measuredWidth + (i3 * 2), view.getMeasuredHeight() + (i3 * 2));
            return;
        }
        setMeasuredDimension(0, 0);
    }
}
