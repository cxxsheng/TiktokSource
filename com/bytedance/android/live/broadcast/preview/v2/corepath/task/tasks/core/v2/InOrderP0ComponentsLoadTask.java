package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2;

import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C1444860nar;
import X.C1446790ndy;
import X.C1446970neG;
import X.InterfaceC1446960neF;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class InOrderP0ComponentsLoadTask extends AbstractC1446950neE {
    public final C1444860nar LIZJ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return C1446790ndy.LIZ;
    }

    public InOrderP0ComponentsLoadTask(C1444860nar componentSystem) {
        Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
        this.LIZJ = componentSystem;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        this.LIZJ.LIZJ(new ALambdaS555S0200000_30(taskContext, this, 10));
        return C1446970neG.LIZ;
    }
}
