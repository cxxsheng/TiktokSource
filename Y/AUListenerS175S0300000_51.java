package Y;

import X.C1HU0;
import X.C2362621HTt;
import X.C2362641HTv;
import X.C2362651HTw;
import X.C2362671HTy;
import X.C2362681HTz;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.bytedance.locallife.poi.newdetail.widget.seekbar.PoiSeekBar;
import com.bytedance.locallife.poi.newdetail.widget.seekbar.PoiSeekbarConfigHolder;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public class AUListenerS175S0300000_51 implements ValueAnimator.AnimatorUpdateListener {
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
            case 2:
                onAnimationUpdate$2(this, valueAnimator);
                break;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:62:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01da  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$1(Y.AUListenerS175S0300000_51 r40, android.animation.ValueAnimator r41) {
        /*
            Method dump skipped, instructions count: 479
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS175S0300000_51.onAnimationUpdate$1(Y.AUListenerS175S0300000_51, android.animation.ValueAnimator):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x016b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$2(Y.AUListenerS175S0300000_51 r36, android.animation.ValueAnimator r37) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS175S0300000_51.onAnimationUpdate$2(Y.AUListenerS175S0300000_51, android.animation.ValueAnimator):void");
    }

    public static final void onAnimationUpdate$0(AUListenerS175S0300000_51 aUListenerS175S0300000_51, ValueAnimator it) {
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
        Lazy lazy = PoiSeekbarConfigHolder.LIZ;
        C2362621HTt start = (C2362621HTt) aUListenerS175S0300000_51.l0;
        C2362621HTt end = (C2362621HTt) aUListenerS175S0300000_51.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        PoiSeekbarConfigHolder.LIZ(start);
        PoiSeekbarConfigHolder.LIZ(end);
        if (fFloatValue >= 1.0f) {
            z = end.LIZIZ.LIZJ;
        } else if (!start.LIZIZ.LIZJ && !end.LIZIZ.LIZJ) {
            z = false;
        } else {
            z = true;
        }
        long j = end.LJFF.LIZ;
        int i = start.LJI + ((int) ((end.LJI - r0) * fFloatValue));
        int i2 = start.LJIIIZ + ((int) ((end.LJIIIZ - r15) * fFloatValue));
        int i3 = start.LJIIJ + ((int) ((end.LJIIJ - r14) * fFloatValue));
        int i4 = start.LJII + ((int) ((end.LJII - r13) * fFloatValue));
        int i5 = start.LJIIIIZZ + ((int) ((end.LJIIIIZZ - r1) * fFloatValue));
        int i6 = start.LIZIZ.LIZ + ((int) ((end.LIZIZ.LIZ - r12) * fFloatValue));
        Lazy lazy2 = PoiSeekbarConfigHolder.LIZIZ;
        Object objEvaluate = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZIZ.LIZIZ), Integer.valueOf(end.LIZIZ.LIZIZ));
        if ((objEvaluate instanceof Integer) && (num4 = (Integer) objEvaluate) != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 0;
        }
        Drawable drawable = end.LIZIZ.LIZLLL;
        int i7 = start.LIZJ.LIZ + ((int) ((end.LIZJ.LIZ - r11) * fFloatValue));
        Object objEvaluate2 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZJ.LIZIZ), Integer.valueOf(end.LIZJ.LIZIZ));
        if ((objEvaluate2 instanceof Integer) && (num3 = (Integer) objEvaluate2) != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        Drawable drawable2 = end.LIZJ.LIZJ;
        int i8 = start.LIZLLL.LIZ + ((int) ((end.LIZLLL.LIZ - r10) * fFloatValue));
        Object objEvaluate3 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZLLL.LIZIZ), Integer.valueOf(end.LIZLLL.LIZIZ));
        if ((objEvaluate3 instanceof Integer) && (num2 = (Integer) objEvaluate3) != null) {
            iIntValue3 = num2.intValue();
        } else {
            iIntValue3 = 0;
        }
        Drawable drawable3 = end.LIZLLL.LIZJ;
        int i9 = start.LJ.LIZLLL + ((int) ((end.LJ.LIZLLL - r7) * fFloatValue));
        Object objEvaluate4 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LJ.LJ), Integer.valueOf(end.LJ.LJ));
        if ((objEvaluate4 instanceof Integer) && (num = (Integer) objEvaluate4) != null) {
            iIntValue4 = num.intValue();
        } else {
            iIntValue4 = 0;
        }
        C2362641HTv c2362641HTv = start.LJ;
        int i10 = c2362641HTv.LIZ;
        C2362641HTv c2362641HTv2 = end.LJ;
        int i11 = i10 + ((int) ((c2362641HTv2.LIZ - i10) * fFloatValue));
        int i12 = c2362641HTv.LIZIZ + ((int) ((c2362641HTv2.LIZIZ - r5) * fFloatValue));
        int i13 = c2362641HTv.LIZJ + ((int) ((c2362641HTv2.LIZJ - r4) * fFloatValue));
        Drawable drawable4 = c2362641HTv2.LJFF;
        C2362621HTt c2362621HTt = new C2362621HTt();
        c2362621HTt.LJI = i;
        c2362621HTt.LJIIIZ = i2;
        c2362621HTt.LJIIJ = i3;
        c2362621HTt.LJII = i4;
        c2362621HTt.LJIIIIZZ = i5;
        C1HU0 c1hu0 = new C1HU0();
        c1hu0.LIZ = j;
        c2362621HTt.LJFF = c1hu0;
        C2362651HTw c2362651HTw = new C2362651HTw();
        c2362651HTw.LIZIZ = iIntValue;
        c2362651HTw.LIZ = i6;
        c2362651HTw.LIZJ = z;
        c2362651HTw.LIZLLL = drawable;
        c2362621HTt.LIZIZ = c2362651HTw;
        C2362671HTy c2362671HTy = new C2362671HTy();
        c2362671HTy.LIZIZ = iIntValue2;
        c2362671HTy.LIZ = i7;
        c2362671HTy.LIZJ = drawable2;
        c2362621HTt.LIZJ = c2362671HTy;
        C2362681HTz c2362681HTz = new C2362681HTz();
        c2362681HTz.LIZIZ = iIntValue3;
        c2362681HTz.LIZ = i8;
        c2362681HTz.LIZJ = drawable3;
        c2362621HTt.LIZLLL = c2362681HTz;
        C2362641HTv c2362641HTv3 = new C2362641HTv();
        c2362641HTv3.LIZ = i11;
        c2362641HTv3.LIZIZ = i12;
        c2362641HTv3.LIZJ = i13;
        c2362641HTv3.LIZLLL = i9;
        c2362641HTv3.LJ = iIntValue4;
        c2362641HTv3.LJFF = drawable4;
        c2362621HTt.LJ = c2362641HTv3;
        c2362621HTt.LJFF.getClass();
        PoiSeekBar poiSeekBar = (PoiSeekBar) aUListenerS175S0300000_51.l2;
        C2362621HTt c2362621HTt2 = (C2362621HTt) aUListenerS175S0300000_51.l1;
        poiSeekBar.LIZJ(c2362621HTt);
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() >= 1.0f) {
            c2362621HTt = c2362621HTt2;
        }
        poiSeekBar.F = c2362621HTt;
    }

    public AUListenerS175S0300000_51(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
