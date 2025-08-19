package com.bytedance.android.livesdk.chatroom.broadcast.v2.path.task;

import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC1453310noU;
import X.AbstractC783390UhS;
import X.C1446970neG;
import X.C1453030no2;
import X.InterfaceC1446960neF;
import Y.AConsumerS102S0100000_15;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.utility.ServiceManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS488S0200000_15;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class RebuildLiveTask extends AbstractC1446950neE {
    public final C1453030no2 LIZJ;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return new AbstractC1453310noU() { // from class: X.0nog
        };
    }

    public RebuildLiveTask(C1453030no2 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = scene;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        this.LIZIZ = ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).fetchContinueRoomWithPb().observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new ALambdaS503S0200000_30(this, taskContext, 125), 165), new AConsumerS102S0100000_15((Function1) new ALambdaS488S0200000_15(taskContext, this, 60), 165));
        return C1446970neG.LIZ;
    }
}
