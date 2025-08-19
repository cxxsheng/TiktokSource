package com.bytedance.android.livesdk.interactivity.enteranim.utils;

import X.AbstractC1599830rco;
import X.AbstractC1604340rk5;
import X.C1604350rk6;
import com.bytedance.android.livesdk.utils.AnAnimator;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class EmergeComboEnterAnimHelper extends AbstractC1604340rk5 {
    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZ() {
        return AFLambdaS390S0000000_32.get$arr$(266);
    }

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZIZ() {
        return AFLambdaS390S0000000_32.get$arr$(267);
    }

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZJ() {
        return AFLambdaS390S0000000_32.get$arr$(268);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmergeComboEnterAnimHelper(AbstractC1599830rco animView, AbstractC1599830rco comboView, C1604350rk6 comboAnimBridge) {
        super(animView, comboView, comboAnimBridge);
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(comboView, "comboView");
        Intrinsics.checkNotNullParameter(comboAnimBridge, "comboAnimBridge");
    }
}
