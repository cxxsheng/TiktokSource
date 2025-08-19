package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core;

import X.AbstractC1446550nda;
import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C1444870nas;
import X.C1445620nc5;
import X.C1446920neB;
import X.C1446970neG;
import X.InterfaceC1446960neF;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RoomCreateInfoRequestHandleTask extends AbstractC1446950neE {
    public final C1444870nas LIZJ;
    public final C1445620nc5 LIZLLL;
    public final AbstractC1446550nda LJ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return C1446920neB.LIZ;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        AbstractC1446550nda abstractC1446550nda = this.LJ;
        abstractC1446550nda.d = this.LIZJ.LIZIZ;
        abstractC1446550nda.cl1();
        this.LJ.el1(new ALambdaS503S0200000_30(this, taskContext, 28), "roomCreateInfo", new ALambdaS555S0200000_30(taskContext, this, 7));
        return C1446970neG.LIZ;
    }

    public RoomCreateInfoRequestHandleTask(C1444870nas initData, C1445620nc5 roomCoreDataCenter, AbstractC1446550nda preInitFragmentContext) {
        Intrinsics.checkNotNullParameter(initData, "initData");
        Intrinsics.checkNotNullParameter(roomCoreDataCenter, "roomCoreDataCenter");
        Intrinsics.checkNotNullParameter(preInitFragmentContext, "preInitFragmentContext");
        this.LIZJ = initData;
        this.LIZLLL = roomCoreDataCenter;
        this.LJ = preInitFragmentContext;
    }
}
