package com.bytedance.android.livesdk.gamesticker.hok.machine;

import X.AbstractC2361581HPt;
import X.C1HQ8;
import X.C1HQA;
import X.C2361471HPi;
import X.C909600ZfX;
import com.bytedance.android.live.core.utils.StateMachine;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.ALambdaS935S0100000_51;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes48.dex */
public final class BattleMachine {
    public final C2361471HPi LIZ;
    public final StateMachine<C1HQA, AbstractC2361581HPt, C1HQ8> LIZIZ;

    public BattleMachine(C2361471HPi stickerView) {
        Intrinsics.checkNotNullParameter(stickerView, "stickerView");
        this.LIZ = stickerView;
        this.LIZIZ = C909600ZfX.LIZ(new ALambdaS935S0100000_51(this, 31));
    }

    public final void LIZ(AbstractC2361581HPt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendEvent ");
        sb.append(event);
        StringBuilderCache.release(sb);
        this.LIZIZ.transition(event, null);
    }
}
