package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core;

import X.AbstractC1446550nda;
import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C1445620nc5;
import X.C1446840ne3;
import X.C1446970neG;
import X.InterfaceC1446960neF;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class PreRoomCreateInfoRequestHandleTask extends AbstractC1446950neE {
    public final C1445620nc5 LIZJ;
    public final AbstractC1446550nda LIZLLL;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return C1446840ne3.LIZ;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        this.LIZLLL.bl1(this.LIZJ.LIZ.LJ().LJIIL);
        this.LIZLLL.el1(new ALambdaS503S0200000_30(this, taskContext, 27), "preRoomCreateInfo", new ALambdaS555S0200000_30(taskContext, this, 6));
        return C1446970neG.LIZ;
    }

    public PreRoomCreateInfoRequestHandleTask(C1445620nc5 roomCoreDataCenter, AbstractC1446550nda preInitFragmentContext) {
        Intrinsics.checkNotNullParameter(roomCoreDataCenter, "roomCoreDataCenter");
        Intrinsics.checkNotNullParameter(preInitFragmentContext, "preInitFragmentContext");
        this.LIZJ = roomCoreDataCenter;
        this.LIZLLL = preInitFragmentContext;
    }
}
