package Y;

import X.C0SE6;
import X.C0SEB;
import X.C0SVY;
import X.C0SVZ;
import X.C715310Ruw;
import X.C718760S1f;
import X.C726550SVe;
import X.C726590SVi;
import android.animation.ValueAnimator;

/* loaded from: classes10.dex */
public class AUListenerS0S0200008_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f2;
    public float f3;
    public float f4;
    public float f5 = 1.0f;
    public float f6;
    public float f7;
    public float f8;
    public float f9;
    public Object l0;
    public Object l1;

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

    public static final void onAnimationUpdate$0(AUListenerS0S0200008_17 aUListenerS0S0200008_17, ValueAnimator valueAnimator) {
        float f = -((Float) valueAnimator.getAnimatedValue()).floatValue();
        float f2 = aUListenerS0S0200008_17.f6;
        float f3 = f * f2;
        float f4 = (aUListenerS0S0200008_17.f7 * f3) / f2;
        ((C726550SVe) aUListenerS0S0200008_17.l1).LIZ.c.i.LIZLLL((C0SVY) aUListenerS0S0200008_17.l0, f3 - aUListenerS0S0200008_17.f2, f4 - aUListenerS0S0200008_17.f3);
        aUListenerS0S0200008_17.f2 = f3;
        aUListenerS0S0200008_17.f3 = f4;
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0200008_17.f8;
        ((C726550SVe) aUListenerS0S0200008_17.l1).LIZ.c.i.LJ((C0SVY) aUListenerS0S0200008_17.l0, fFloatValue - aUListenerS0S0200008_17.f4);
        aUListenerS0S0200008_17.f4 = fFloatValue;
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0200008_17.f9;
        if (fFloatValue2 != 0.0f) {
            C718760S1f c718760S1f = ((C726550SVe) aUListenerS0S0200008_17.l1).LIZ.c.i;
            C0SVY c0svy = (C0SVY) aUListenerS0S0200008_17.l0;
            float f5 = fFloatValue2 / aUListenerS0S0200008_17.f5;
            c718760S1f.getClass();
            float f6 = c0svy.c.scale * f5;
            C715310Ruw.LIZLLL("infosep#onStickerScaleNoLimit", c718760S1f.LJ, new AObjectS12S0100001_17(c0svy, f5, 2));
            c0svy.c.scale = f6;
            c0svy.LJIJJ(f5);
            aUListenerS0S0200008_17.f5 = fFloatValue2;
        }
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0200008_17 aUListenerS0S0200008_17, ValueAnimator valueAnimator) {
        if (aUListenerS0S0200008_17.f6 != 0.0f) {
            float f = -((Float) valueAnimator.getAnimatedValue()).floatValue();
            float f2 = aUListenerS0S0200008_17.f6;
            float f3 = f * f2;
            float f4 = (aUListenerS0S0200008_17.f7 * f3) / f2;
            ((C726590SVi) aUListenerS0S0200008_17.l1).LIZ.b.i.LIZLLL((C0SVZ) aUListenerS0S0200008_17.l0, f3 - aUListenerS0S0200008_17.f2, f4 - aUListenerS0S0200008_17.f3);
            aUListenerS0S0200008_17.f2 = f3;
            aUListenerS0S0200008_17.f3 = f4;
        }
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0200008_17.f8;
        ((C726590SVi) aUListenerS0S0200008_17.l1).LIZ.b.i.LJ((C0SVZ) aUListenerS0S0200008_17.l0, fFloatValue - aUListenerS0S0200008_17.f4);
        aUListenerS0S0200008_17.f4 = fFloatValue;
        float fFloatValue2 = ((Float) valueAnimator.getAnimatedValue()).floatValue() * aUListenerS0S0200008_17.f9;
        if (fFloatValue2 != 0.0f) {
            C0SE6 c0se6 = ((C726590SVi) aUListenerS0S0200008_17.l1).LIZ.b.i;
            C0SVZ c0svz = (C0SVZ) aUListenerS0S0200008_17.l0;
            float f5 = fFloatValue2 / aUListenerS0S0200008_17.f5;
            c0se6.getClass();
            float f6 = c0svz.c.scale * f5;
            C0SEB.LIZ("infosep#onStickerScaleNoLimit", c0se6.LJ, new AObjectS12S0100001_17(c0svz, f5, 5));
            c0svz.c.scale = f6;
            c0svz.LJIILL(f5);
            aUListenerS0S0200008_17.f5 = fFloatValue2;
        }
    }

    public AUListenerS0S0200008_17(C726590SVi c726590SVi, float f, float f2, C0SVZ c0svz, float f3, float f4, int i) {
        this.$t = i;
        this.l1 = c726590SVi;
        this.f6 = f;
        this.f7 = f2;
        this.l0 = c0svz;
        this.f8 = f3;
        this.f9 = f4;
    }

    public AUListenerS0S0200008_17(C726550SVe c726550SVe, float f, float f2, C0SVY c0svy, float f3, float f4, int i) {
        this.$t = i;
        this.l1 = c726550SVe;
        this.f6 = f;
        this.f7 = f2;
        this.l0 = c0svy;
        this.f8 = f3;
        this.f9 = f4;
    }
}
