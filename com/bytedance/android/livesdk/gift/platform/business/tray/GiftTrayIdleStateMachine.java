package com.bytedance.android.livesdk.gift.platform.business.tray;

import X.AbstractC1638310scs;
import X.AbstractC1638330scu;
import X.AbstractC1638340scv;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.StateMachine;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftTrayIdleStateMachine {
    public final GiftTrayWidget LIZ;
    public final StateMachine<AbstractC1638340scv, AbstractC1638310scs, AbstractC1638330scu> LIZIZ;

    public GiftTrayIdleStateMachine(GiftTrayWidget widget) {
        Intrinsics.checkNotNullParameter(widget, "widget");
        this.LIZ = widget;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS916S0100000_32(this, 402));
    }
}
