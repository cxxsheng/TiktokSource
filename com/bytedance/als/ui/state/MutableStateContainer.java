package com.bytedance.als.ui.state;

import com.bytedance.als.ThreadUtility;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class MutableStateContainer<STATE> extends StateContainer<STATE> {
    public MutableStateContainer(STATE state) {
        super(state);
    }

    @Override // com.bytedance.als.ui.state.StateContainer
    public final void LIZIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        super.LIZIZ(block);
    }

    public final void LIZLLL(Function1<? super STATE, ? extends STATE> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        LIZJ(block);
    }

    public final void LIZJ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (ThreadUtility.LIZIZ() && !this.LIZJ) {
            this.LIZ = (STATE) block.invoke(this.LIZ);
            LIZ(true);
        } else {
            LIZIZ(block);
        }
    }
}
