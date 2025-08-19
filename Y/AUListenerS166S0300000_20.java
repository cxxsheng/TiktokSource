package Y;

import X.C842180Wu5;
import X.C842270WuE;
import X.C843220Wvl;
import X.C843240Wvn;
import X.C843270Wvq;
import X.C843280Wvr;
import X.C843300Wvt;
import X.C843310Wvu;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.model.EPSeekbarConfigHolder;
import com.bytedance.ies.ugc.aweme.classroom.player.seekbar.view.EPSeekBar;
import com.bytedance.ies.ugc.aweme.classroom.utils.hostutil.PadUtils;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes14.dex */
public class AUListenerS166S0300000_20 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public final void onAnimationUpdate(ValueAnimator valueAnimator) {
        switch (this.$t) {
            case 0:
                onAnimationUpdate$0(this, valueAnimator);
                break;
            case 1:
                onAnimationUpdate$1(this, valueAnimator);
                break;
        }
    }

    public static final void onAnimationUpdate$0(AUListenerS166S0300000_20 aUListenerS166S0300000_20, ValueAnimator valueAnim) {
        int iRoundToInt;
        float f;
        DisplayMetrics displayMetrics;
        Intrinsics.checkNotNullParameter(valueAnim, "valueAnim");
        View view = (View) aUListenerS166S0300000_20.l0;
        C842270WuE c842270WuE = (C842270WuE) aUListenerS166S0300000_20.l1;
        Integer num = (Integer) aUListenerS166S0300000_20.l2;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            Object animatedValue = valueAnim.getAnimatedValue();
            Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Int");
            marginLayoutParams.bottomMargin = ((Integer) animatedValue).intValue();
            if (C842180Wu5.LJIIIZ(c842270WuE, num)) {
                if (PadUtils.LIZJ()) {
                    f = 16;
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                } else {
                    f = 50;
                    displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
                }
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics));
            } else {
                iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            marginLayoutParams.setMarginStart(iRoundToInt);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
    }

    public static final void onAnimationUpdate$1(AUListenerS166S0300000_20 aUListenerS166S0300000_20, ValueAnimator it) {
        boolean z;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = EPSeekbarConfigHolder.LIZ;
        C843240Wvn start = (C843240Wvn) aUListenerS166S0300000_20.l0;
        C843240Wvn end = (C843240Wvn) aUListenerS166S0300000_20.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        EPSeekbarConfigHolder.LIZ(start);
        EPSeekbarConfigHolder.LIZ(end);
        if (fFloatValue >= 1.0f) {
            z = end.LIZ.LIZJ;
        } else if (!start.LIZ.LIZJ && !end.LIZ.LIZJ) {
            z = false;
        } else {
            z = true;
        }
        long j = end.LJ.LIZ;
        int i = start.LJFF + ((int) ((end.LJFF - r0) * fFloatValue));
        int i2 = start.LJIIIIZZ + ((int) ((end.LJIIIIZZ - r15) * fFloatValue));
        int i3 = start.LJIIIZ + ((int) ((end.LJIIIZ - r14) * fFloatValue));
        int i4 = start.LJI + ((int) ((end.LJI - r13) * fFloatValue));
        int i5 = start.LJII + ((int) ((end.LJII - r1) * fFloatValue));
        int i6 = start.LIZ.LIZ + ((int) ((end.LIZ.LIZ - r12) * fFloatValue));
        Lazy lazy2 = EPSeekbarConfigHolder.LIZIZ;
        Object objEvaluate = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZ.LIZIZ), Integer.valueOf(end.LIZ.LIZIZ));
        if ((objEvaluate instanceof Integer) && (num4 = (Integer) objEvaluate) != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 0;
        }
        Drawable drawable = end.LIZ.LIZLLL;
        int i7 = start.LIZIZ.LIZ + ((int) ((end.LIZIZ.LIZ - r11) * fFloatValue));
        Object objEvaluate2 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZIZ.LIZIZ), Integer.valueOf(end.LIZIZ.LIZIZ));
        if ((objEvaluate2 instanceof Integer) && (num3 = (Integer) objEvaluate2) != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        Drawable drawable2 = end.LIZIZ.LIZJ;
        int i8 = start.LIZJ.LIZ + ((int) ((end.LIZJ.LIZ - r10) * fFloatValue));
        Object objEvaluate3 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZJ.LIZIZ), Integer.valueOf(end.LIZJ.LIZIZ));
        if ((objEvaluate3 instanceof Integer) && (num2 = (Integer) objEvaluate3) != null) {
            iIntValue3 = num2.intValue();
        } else {
            iIntValue3 = 0;
        }
        Drawable drawable3 = end.LIZJ.LIZJ;
        int i9 = start.LIZLLL.LIZLLL + ((int) ((end.LIZLLL.LIZLLL - r7) * fFloatValue));
        Object objEvaluate4 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZLLL.LJ), Integer.valueOf(end.LIZLLL.LJ));
        if ((objEvaluate4 instanceof Integer) && (num = (Integer) objEvaluate4) != null) {
            iIntValue4 = num.intValue();
        } else {
            iIntValue4 = 0;
        }
        C843220Wvl c843220Wvl = start.LIZLLL;
        int i10 = c843220Wvl.LIZ;
        C843220Wvl c843220Wvl2 = end.LIZLLL;
        int i11 = i10 + ((int) ((c843220Wvl2.LIZ - i10) * fFloatValue));
        int i12 = c843220Wvl.LIZIZ + ((int) ((c843220Wvl2.LIZIZ - r5) * fFloatValue));
        int i13 = c843220Wvl.LIZJ + ((int) ((c843220Wvl2.LIZJ - r4) * fFloatValue));
        Drawable drawable4 = c843220Wvl2.LJFF;
        C843240Wvn c843240Wvn = new C843240Wvn();
        c843240Wvn.LJFF = i;
        c843240Wvn.LJIIIIZZ = i2;
        c843240Wvn.LJIIIZ = i3;
        c843240Wvn.LJI = i4;
        c843240Wvn.LJII = i5;
        C843280Wvr c843280Wvr = new C843280Wvr();
        c843280Wvr.LIZ = j;
        c843240Wvn.LJ = c843280Wvr;
        C843270Wvq c843270Wvq = new C843270Wvq();
        c843270Wvq.LIZIZ = iIntValue;
        c843270Wvq.LIZ = i6;
        c843270Wvq.LIZJ = z;
        c843270Wvq.LIZLLL = drawable;
        c843240Wvn.LIZ = c843270Wvq;
        C843300Wvt c843300Wvt = new C843300Wvt();
        c843300Wvt.LIZIZ = iIntValue2;
        c843300Wvt.LIZ = i7;
        c843300Wvt.LIZJ = drawable2;
        c843240Wvn.LIZIZ = c843300Wvt;
        C843310Wvu c843310Wvu = new C843310Wvu();
        c843310Wvu.LIZIZ = iIntValue3;
        c843310Wvu.LIZ = i8;
        c843310Wvu.LIZJ = drawable3;
        c843240Wvn.LIZJ = c843310Wvu;
        C843220Wvl c843220Wvl3 = new C843220Wvl();
        c843220Wvl3.LIZ = i11;
        c843220Wvl3.LIZIZ = i12;
        c843220Wvl3.LIZJ = i13;
        c843220Wvl3.LIZLLL = i9;
        c843220Wvl3.LJ = iIntValue4;
        c843220Wvl3.LJFF = drawable4;
        c843240Wvn.LIZLLL = c843220Wvl3;
        EPSeekBar ePSeekBar = (EPSeekBar) aUListenerS166S0300000_20.l2;
        C843240Wvn c843240Wvn2 = (C843240Wvn) aUListenerS166S0300000_20.l1;
        ePSeekBar.LIZIZ(c843240Wvn);
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() >= 1.0f) {
            c843240Wvn = c843240Wvn2;
        }
        ePSeekBar.B = c843240Wvn;
    }

    public AUListenerS166S0300000_20(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
