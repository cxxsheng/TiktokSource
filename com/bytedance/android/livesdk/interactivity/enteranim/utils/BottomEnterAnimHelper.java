package com.bytedance.android.livesdk.interactivity.enteranim.utils;

import X.AbstractC1599830rco;
import X.AbstractC1604340rk5;
import X.C1604350rk6;
import com.bytedance.android.livesdk.utils.AnAnimator;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BottomEnterAnimHelper extends AbstractC1604340rk5 {
    public final float LJIIJJI;

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZ() {
        return new ALambdaS916S0100000_32(this, OpenOptimizeTakePhotoMaxW.OPTION_W);
    }

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZIZ() {
        return AFLambdaS390S0000000_32.get$arr$(264);
    }

    @Override // X.AbstractC1604340rk5
    public final Function1<AnAnimator, Unit> LIZJ() {
        return AFLambdaS390S0000000_32.get$arr$(265);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomEnterAnimHelper(AbstractC1599830rco animView, AbstractC1599830rco comboView, C1604350rk6 comboAnimBridge) {
        super(animView, comboView, comboAnimBridge);
        Intrinsics.checkNotNullParameter(animView, "animView");
        Intrinsics.checkNotNullParameter(comboView, "comboView");
        Intrinsics.checkNotNullParameter(comboAnimBridge, "comboAnimBridge");
        this.LJIIJJI = animView.getY();
        animView.getHeight();
    }
}
