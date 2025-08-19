package Y;

import X.C1752906my;
import android.app.Activity;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.ChallengeTaskDuetListViewPager;
import com.ss.android.ugc.aweme.commerce_challenge_impl.duet.CommerceChallengeTaskDuetView;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes12.dex */
public class ATListenerS612S0100000_1 implements View.OnTouchListener {
    public final int $t;
    public Object l0;

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        switch (this.$t) {
            case 0:
                return onTouch$0(this, view, motionEvent);
            case 1:
                return onTouch$1(this, view, motionEvent);
            case 2:
                return onTouch$2(this, view, motionEvent);
            case 3:
                return onTouch$3(this, view, motionEvent);
            case 4:
                return onTouch$4(this, view, motionEvent);
            case 5:
                return onTouch$5(this, view, motionEvent);
            case 6:
                return onTouch$6(this, view, motionEvent);
            default:
                return false;
        }
    }

    public ATListenerS612S0100000_1(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final boolean onTouch$3(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        Context context = (Context) aTListenerS612S0100000_1.l0;
        if (context instanceof Activity) {
            ((Activity) context).finish();
            return false;
        }
        return false;
    }

    public static final boolean onTouch$6(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        ChallengeTaskDuetListViewPager challengeTaskDuetListViewPager = ((CommerceChallengeTaskDuetView) aTListenerS612S0100000_1.l0).f9123m;
        if (challengeTaskDuetListViewPager != null) {
            Intrinsics.checkNotNull(motionEvent);
            return challengeTaskDuetListViewPager.dispatchTouchEvent(motionEvent);
        }
        return false;
    }

    public static final boolean onTouch$1(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null) {
            numValueOf = Integer.valueOf(motionEvent.getAction());
        } else {
            numValueOf = null;
        }
        if (numValueOf != null && (numValueOf.intValue() == 0 || numValueOf.intValue() == 2)) {
            ((View) aTListenerS612S0100000_1.l0).setVisibility(0);
            return false;
        }
        ((View) aTListenerS612S0100000_1.l0).setVisibility(8);
        return false;
    }

    public static final boolean onTouch$4(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                ((View) aTListenerS612S0100000_1.l0).setAlpha(0.5f);
                return false;
            }
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                return false;
            }
            ((View) aTListenerS612S0100000_1.l0).setAlpha(1.0f);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$5(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        Integer numValueOf;
        if (motionEvent != null && (numValueOf = Integer.valueOf(motionEvent.getAction())) != null) {
            if (numValueOf.intValue() == 0) {
                ((View) aTListenerS612S0100000_1.l0).setAlpha(0.5f);
                return false;
            }
            if (numValueOf.intValue() != 1 && numValueOf.intValue() != 3) {
                return false;
            }
            ((View) aTListenerS612S0100000_1.l0).setAlpha(1.0f);
            return false;
        }
        return false;
    }

    public static final boolean onTouch$0(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        ViewParent parent;
        Drawable colorDrawable;
        View view2 = null;
        if (view != null) {
            parent = view.getParent();
        } else {
            parent = null;
        }
        if (parent instanceof View) {
            view2 = (View) parent;
        }
        if (view2 == null) {
            return false;
        }
        if (motionEvent != null && (motionEvent.getAction() == 1 || motionEvent.getAction() == 3)) {
            colorDrawable = new ColorDrawable(0);
        } else {
            GradientDrawable gradientDrawable = new GradientDrawable();
            Context context = (Context) aTListenerS612S0100000_1.l0;
            gradientDrawable.setCornerRadius(C1752906my.LIZ(context, 6.0f));
            gradientDrawable.setStroke((int) C1752906my.LIZ(context, 1.5f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#FE2C55"));
            colorDrawable = gradientDrawable;
        }
        view2.setBackground(colorDrawable);
        return false;
    }

    public static final boolean onTouch$2(ATListenerS612S0100000_1 aTListenerS612S0100000_1, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float f = 5;
            ((ImageView) aTListenerS612S0100000_1.l0).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            return false;
        }
        float f2 = 4;
        ((ImageView) aTListenerS612S0100000_1.l0).setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        return false;
    }
}
