package com.bytedance.android.livesdk.interactivity.enteranim.utils;

import X.AbstractC1599830rco;
import X.AbstractC1604340rk5;
import X.C1604350rk6;
import X.C1621630sBy;
import com.bytedance.android.livesdk.utils.AnAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class NormalComboEnterAnimHelper extends AbstractC1604340rk5 {
    public static final float LJIILL = C1621630sBy.LIZJ(20.0f);
    public final float LJIIJJI;
    public final float LJIIL;
    public final boolean LJIILIIL;
    public final float LJIILJJIL;

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZ() {
        return new ALambdaS916S0100000_32(this, 726);
    }

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZIZ() {
        return new ALambdaS916S0100000_32(this, 727);
    }

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZJ() {
        return new ALambdaS916S0100000_32(this, 728);
    }

    static {
        C1621630sBy.LIZJ(14.0f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NormalComboEnterAnimHelper(AbstractC1599830rco animView, AbstractC1599830rco comboView, C1604350rk6 comboAnimBridge, float f, boolean z) {
        super(animView, comboView, comboAnimBridge);
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(comboView, "comboView");
        Intrinsics.checkNotNullParameter(comboAnimBridge, "comboAnimBridge");
        this.LJIIJJI = 40.0f;
        this.LJIIL = f;
        this.LJIILIIL = z;
        this.LJIILJJIL = animView.getX();
    }
}
