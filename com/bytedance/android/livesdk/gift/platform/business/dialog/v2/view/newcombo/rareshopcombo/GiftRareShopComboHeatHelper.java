package com.bytedance.android.livesdk.gift.platform.business.dialog.v2.view.newcombo.rareshopcombo;

import android.animation.Animator;
import android.animation.AnimatorSet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import kotlin.jvm.internal.ALambdaS846S0100000_15;

/* loaded from: classes32.dex */
public final class GiftRareShopComboHeatHelper {
    public final long LIZ;
    public Animator LIZIZ;
    public AnimatorSet LIZJ;
    public final NextLiveData<Boolean> LIZLLL = new NextLiveData<>();
    public final NextLiveData<Boolean> LJ;

    public GiftRareShopComboHeatHelper(long j) {
        this.LIZ = j;
        NextLiveData<Boolean> nextLiveData = new NextLiveData<>();
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS846S0100000_15(nextLiveData, (NextLiveData<Boolean>) 265));
        this.LJ = nextLiveData;
    }
}
