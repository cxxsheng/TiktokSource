package com.bytedance.android.live.broadcast.preview.v2.corepath.task.tasks.core.v2;

import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC783390UhS;
import X.C1444860nar;
import X.C1445620nc5;
import X.C1446910neA;
import X.C1446970neG;
import X.InterfaceC1446960neF;
import com.bytedance.android.livesdk.config.setting.StartPageAbConfig;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class QuickStartP0ComponentsLoadTask extends AbstractC1446950neE {
    public final C1445620nc5 LIZJ;
    public final C1444860nar LIZLLL;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return C1446910neA.LIZ;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        if (!StartPageAbConfig.LIZLLL()) {
            this.LIZJ.LIZ();
        }
        this.LIZLLL.LIZJ(new ALambdaS555S0200000_30(taskContext, this, 12));
        return C1446970neG.LIZ;
    }

    public QuickStartP0ComponentsLoadTask(C1445620nc5 roomCoreDataCenter, C1444860nar componentSystem) {
        Intrinsics.checkNotNullParameter(roomCoreDataCenter, "roomCoreDataCenter");
        Intrinsics.checkNotNullParameter(componentSystem, "componentSystem");
        this.LIZJ = roomCoreDataCenter;
        this.LIZLLL = componentSystem;
    }
}
