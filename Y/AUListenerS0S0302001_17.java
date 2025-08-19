package Y;

import X.C0S4R;
import X.C731310Sfe;
import android.animation.ValueAnimator;
import android.view.View;
import com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public class AUListenerS0S0302001_17 implements ValueAnimator.AnimatorUpdateListener {
    public final int $t;
    public float f5;
    public int i3;
    public int i4;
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

    public static final void onAnimationUpdate$0(AUListenerS0S0302001_17 aUListenerS0S0302001_17, ValueAnimator animation) {
        Intrinsics.checkNotNullParameter(animation, "animation");
        InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = (InfiniEditStickerAdaptComponent) aUListenerS0S0302001_17.l0;
        int i = aUListenerS0S0302001_17.i3;
        int i2 = aUListenerS0S0302001_17.i4;
        float f = ((C731310Sfe) aUListenerS0S0302001_17.l1).LIZLLL;
        infiniEditStickerAdaptComponent.getClass();
        float fP0 = InfiniEditStickerAdaptComponent.P0(1.0f, f, i, i2);
        float f2 = aUListenerS0S0302001_17.f5;
        float f3 = ((C731310Sfe) aUListenerS0S0302001_17.l1).LJIIIIZZ - f2;
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = f2 + (f3 * ((Float) animatedValue).floatValue());
        ((InfiniEditStickerAdaptComponent) aUListenerS0S0302001_17.l0).Aq0((View) aUListenerS0S0302001_17.l2, ((C731310Sfe) aUListenerS0S0302001_17.l1).LIZLLL, fP0, fFloatValue);
    }

    public static final void onAnimationUpdate$1(AUListenerS0S0302001_17 aUListenerS0S0302001_17, ValueAnimator animation) {
        float fP0;
        float animatedFraction;
        float animatedFraction2;
        Intrinsics.checkNotNullParameter(animation, "animation");
        Object animatedValue = animation.getAnimatedValue();
        Intrinsics.checkNotNull(animatedValue, "null cannot be cast to non-null type kotlin.Float");
        float fFloatValue = ((Float) animatedValue).floatValue();
        if (((C731310Sfe) aUListenerS0S0302001_17.l0).LIZIZ) {
            InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent = (InfiniEditStickerAdaptComponent) aUListenerS0S0302001_17.l1;
            int i = aUListenerS0S0302001_17.i3;
            int i2 = aUListenerS0S0302001_17.i4;
            float animatedFraction3 = animation.getAnimatedFraction();
            float f = ((C731310Sfe) aUListenerS0S0302001_17.l0).LIZJ;
            infiniEditStickerAdaptComponent.getClass();
            if (!C0S4R.LIZ()) {
                i = i2;
            }
            float f2 = 1;
            fP0 = (((f2 - f) * i) / 2.0f) * (f2 - animatedFraction3);
        } else {
            InfiniEditStickerAdaptComponent infiniEditStickerAdaptComponent2 = (InfiniEditStickerAdaptComponent) aUListenerS0S0302001_17.l1;
            int i3 = aUListenerS0S0302001_17.i3;
            int i4 = aUListenerS0S0302001_17.i4;
            float animatedFraction4 = animation.getAnimatedFraction();
            float f3 = ((C731310Sfe) aUListenerS0S0302001_17.l0).LIZLLL;
            infiniEditStickerAdaptComponent2.getClass();
            fP0 = InfiniEditStickerAdaptComponent.P0(animatedFraction4, f3, i3, i4);
        }
        C731310Sfe c731310Sfe = (C731310Sfe) aUListenerS0S0302001_17.l0;
        if (c731310Sfe.LIZIZ) {
            animatedFraction = 1 - animation.getAnimatedFraction();
            animatedFraction2 = aUListenerS0S0302001_17.f5;
        } else {
            animatedFraction = c731310Sfe.LJIIIIZZ;
            animatedFraction2 = animation.getAnimatedFraction();
        }
        ((InfiniEditStickerAdaptComponent) aUListenerS0S0302001_17.l1).Aq0((View) aUListenerS0S0302001_17.l2, fFloatValue, fP0, animatedFraction * animatedFraction2);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AUListenerS0S0302001_17(float r2, int r3, int r4, android.view.View r5, X.C731310Sfe r6, com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent r7, int r8) {
        /*
            r1 = this;
            r1.$t = r8
            if (r8 == 0) goto L15
            r0 = r1
            r0.l0 = r6
            r0.l1 = r7
            r0.i3 = r3
            r0.i4 = r4
            r0.f5 = r2
            r0.l2 = r5
        L11:
            r0.<init>()
            return
        L15:
            r0 = r1
            r0.l0 = r7
            r0.i3 = r3
            r0.i4 = r4
            r0.l1 = r6
            r0.f5 = r2
            r0.l2 = r5
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AUListenerS0S0302001_17.<init>(float, int, int, android.view.View, X.0Sfe, com.ss.android.ugc.aweme.tools.infini.sticker.InfiniEditStickerAdaptComponent, int):void");
    }
}
