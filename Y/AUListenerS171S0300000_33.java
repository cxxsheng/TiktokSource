package Y;

import X.C1681960tlH;
import X.C1682590tmI;
import android.animation.ArgbEvaluator;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import com.ss.android.ugc.aweme.o.oseekbar.model.BackgroundConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.OSeekbarConfigHolder;
import com.ss.android.ugc.aweme.o.oseekbar.model.ProgressConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.SeekbarConfig;
import com.ss.android.ugc.aweme.o.oseekbar.model.ThumbConfig;
import com.ss.android.ugc.aweme.o.oseekbar.view.OSeekBar;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class AUListenerS171S0300000_33 implements ValueAnimator.AnimatorUpdateListener {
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

    /* JADX WARN: Removed duplicated region for block: B:62:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0346  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void onAnimationUpdate$0(Y.AUListenerS171S0300000_33 r56, android.animation.ValueAnimator r57) {
        /*
            Method dump skipped, instructions count: 850
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS171S0300000_33.onAnimationUpdate$0(Y.AUListenerS171S0300000_33, android.animation.ValueAnimator):void");
    }

    public static final void onAnimationUpdate$1(AUListenerS171S0300000_33 aUListenerS171S0300000_33, ValueAnimator it) {
        boolean z;
        int iFloor;
        int iFloor2;
        int i;
        float fFloor;
        int iIntValue;
        int iIntValue2;
        int iIntValue3;
        int iIntValue4;
        int iFloor3;
        int iFloor4;
        int i2;
        float fFloor2;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = OSeekbarConfigHolder.LIZ;
        SeekbarConfig start = (SeekbarConfig) aUListenerS171S0300000_33.l0;
        SeekbarConfig end = (SeekbarConfig) aUListenerS171S0300000_33.l1;
        Object animatedValue = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        OSeekbarConfigHolder.LIZ(start);
        OSeekbarConfigHolder.LIZ(end);
        if (fFloatValue >= 1.0f) {
            z = end.getBackgroundConfig().LIZJ;
        } else if (!start.getBackgroundConfig().LIZJ && !end.getBackgroundConfig().LIZJ) {
            z = false;
        } else {
            z = true;
        }
        long j = end.LJ.LIZ;
        if (OSeekbarConfigHolder.LIZIZ) {
            iFloor = start.LJFF + ((int) Math.floor((end.LJFF - r11) * fFloatValue));
            iFloor2 = start.LJIIIIZZ + ((int) Math.floor((end.LJIIIIZZ - r10) * fFloatValue));
            i = start.LJIIIZ;
            fFloor = (float) Math.floor((end.LJIIIZ - i) * fFloatValue);
        } else {
            iFloor = start.LJFF + ((int) ((end.LJFF - r11) * fFloatValue));
            iFloor2 = start.LJIIIIZZ + ((int) ((end.LJIIIIZZ - r10) * fFloatValue));
            i = start.LJIIIZ;
            fFloor = (end.LJIIIZ - i) * fFloatValue;
        }
        int i3 = i + ((int) fFloor);
        int i4 = start.LJI + ((int) ((end.LJI - r12) * fFloatValue));
        int i5 = start.LJII + ((int) ((end.LJII - r5) * fFloatValue));
        int i6 = start.getBackgroundConfig().LIZ + ((int) ((end.getBackgroundConfig().LIZ - start.getBackgroundConfig().LIZ) * fFloatValue));
        Lazy lazy2 = OSeekbarConfigHolder.LIZJ;
        Object objEvaluate = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.getBackgroundConfig().LIZIZ), Integer.valueOf(end.getBackgroundConfig().LIZIZ));
        if ((objEvaluate instanceof Integer) && (num4 = (Integer) objEvaluate) != null) {
            iIntValue = num4.intValue();
        } else {
            iIntValue = 0;
        }
        Drawable drawable = end.getBackgroundConfig().LIZLLL;
        int i7 = start.getProgressConfig().LIZ + ((int) ((end.getProgressConfig().LIZ - start.getProgressConfig().LIZ) * fFloatValue));
        Object objEvaluate2 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.getProgressConfig().LIZIZ), Integer.valueOf(end.getProgressConfig().LIZIZ));
        if ((objEvaluate2 instanceof Integer) && (num3 = (Integer) objEvaluate2) != null) {
            iIntValue2 = num3.intValue();
        } else {
            iIntValue2 = 0;
        }
        Drawable drawable2 = end.getProgressConfig().LIZJ;
        int i8 = start.LIZJ.LIZ + ((int) ((end.LIZJ.LIZ - r4) * fFloatValue));
        Object objEvaluate3 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.LIZJ.LIZIZ), Integer.valueOf(end.LIZJ.LIZIZ));
        if ((objEvaluate3 instanceof Integer) && (num2 = (Integer) objEvaluate3) != null) {
            iIntValue3 = num2.intValue();
        } else {
            iIntValue3 = 0;
        }
        Drawable drawable3 = end.LIZJ.LIZJ;
        int i9 = start.getThumbConfig().LIZLLL + ((int) ((end.getThumbConfig().LIZLLL - start.getThumbConfig().LIZLLL) * fFloatValue));
        Object objEvaluate4 = ((ArgbEvaluator) lazy2.getValue()).evaluate(fFloatValue, Integer.valueOf(start.getThumbConfig().LJ), Integer.valueOf(end.getThumbConfig().LJ));
        if ((objEvaluate4 instanceof Integer) && (num = (Integer) objEvaluate4) != null) {
            iIntValue4 = num.intValue();
        } else {
            iIntValue4 = 0;
        }
        if (OSeekbarConfigHolder.LIZIZ) {
            iFloor3 = start.getThumbConfig().LIZ + ((int) Math.floor((end.getThumbConfig().LIZ - start.getThumbConfig().LIZ) * fFloatValue));
            iFloor4 = start.getThumbConfig().LIZIZ + ((int) Math.floor((end.getThumbConfig().LIZIZ - start.getThumbConfig().LIZIZ) * fFloatValue));
            i2 = start.getThumbConfig().LIZJ;
            fFloor2 = (float) Math.floor((end.getThumbConfig().LIZJ - start.getThumbConfig().LIZJ) * fFloatValue);
        } else {
            iFloor3 = ((int) ((end.getThumbConfig().LIZ - start.getThumbConfig().LIZ) * fFloatValue)) + start.getThumbConfig().LIZ;
            iFloor4 = start.getThumbConfig().LIZIZ + ((int) ((end.getThumbConfig().LIZIZ - start.getThumbConfig().LIZIZ) * fFloatValue));
            i2 = start.getThumbConfig().LIZJ;
            fFloor2 = (end.getThumbConfig().LIZJ - start.getThumbConfig().LIZJ) * fFloatValue;
        }
        int i10 = i2 + ((int) fFloor2);
        Drawable drawable4 = end.getThumbConfig().LJFF;
        SeekbarConfig seekbarConfig = new SeekbarConfig();
        seekbarConfig.LJFF = iFloor;
        seekbarConfig.LJIIIIZZ = iFloor2;
        seekbarConfig.LJIIIZ = i3;
        seekbarConfig.LJI = i4;
        seekbarConfig.LJII = i5;
        C1681960tlH c1681960tlH = new C1681960tlH();
        c1681960tlH.LIZ = j;
        seekbarConfig.LJ = c1681960tlH;
        BackgroundConfig backgroundConfig = new BackgroundConfig();
        backgroundConfig.setColor(iIntValue);
        backgroundConfig.setAlpha(i6);
        backgroundConfig.LIZJ = z;
        backgroundConfig.LIZLLL = drawable;
        seekbarConfig.LIZ = backgroundConfig;
        ProgressConfig progressConfig = new ProgressConfig();
        progressConfig.setColor(iIntValue2);
        progressConfig.setAlpha(i7);
        progressConfig.LIZJ = drawable2;
        seekbarConfig.LIZIZ = progressConfig;
        C1682590tmI c1682590tmI = new C1682590tmI();
        c1682590tmI.LIZIZ = iIntValue3;
        c1682590tmI.LIZ = i8;
        c1682590tmI.LIZJ = drawable3;
        seekbarConfig.LIZJ = c1682590tmI;
        ThumbConfig thumbConfig = new ThumbConfig();
        thumbConfig.LIZ = iFloor3;
        thumbConfig.LIZIZ = iFloor4;
        thumbConfig.LIZJ = i10;
        thumbConfig.setAlpha(i9);
        thumbConfig.setColor(iIntValue4);
        thumbConfig.LJFF = drawable4;
        seekbarConfig.LIZLLL = thumbConfig;
        seekbarConfig.LJ.LIZJ = fFloatValue;
        OSeekBar oSeekBar = (OSeekBar) aUListenerS171S0300000_33.l2;
        SeekbarConfig seekbarConfig2 = (SeekbarConfig) aUListenerS171S0300000_33.l1;
        oSeekBar.LIZLLL(seekbarConfig);
        Object animatedValue2 = it.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue2, "null cannot be cast to non-null type kotlin.Float");
        if (((Float) animatedValue2).floatValue() >= 1.0f) {
            seekbarConfig = seekbarConfig2;
        }
        oSeekBar.L = seekbarConfig;
    }

    public AUListenerS171S0300000_33(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
