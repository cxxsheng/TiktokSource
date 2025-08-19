package com.bytedance.android.livesdk.chatroom.broadcast.v2.path.task;

import X.AbstractC1446930neC;
import X.AbstractC1446950neE;
import X.AbstractC1453310noU;
import X.AbstractC783390UhS;
import X.C1446970neG;
import X.C1448520ngl;
import X.C1453030no2;
import X.InterfaceC1446960neF;
import X.InterfaceC1449930nj2;
import X.InterfaceC638270Oty;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.rxbus.RxBus;
import io.reactivex.android.schedulers.AndroidSchedulers;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class SinglePageRoomEventListenTask extends AbstractC1446950neE {
    public final C1453030no2 LIZJ;
    public boolean LIZLLL;

    @Override // X.InterfaceC1447060neP
    public final AbstractC783390UhS getName() {
        return new AbstractC1453310noU() { // from class: X.0noo
        };
    }

    public SinglePageRoomEventListenTask(C1453030no2 scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZJ = scene;
    }

    @Override // X.AbstractC1446950neE
    public final AbstractC1446930neC LIZ(InterfaceC1446960neF taskContext) {
        InterfaceC638270Oty interfaceC638270OtyLJ;
        Intrinsics.checkNotNullParameter(taskContext, "taskContext");
        ALogger.i("StartLiveAllInOne", "start with no room.");
        C1453030no2 c1453030no2 = this.LIZJ;
        if (c1453030no2 == null) {
            interfaceC638270OtyLJ = null;
        } else {
            interfaceC638270OtyLJ = c1453030no2.LJ(InterfaceC1449930nj2.class, this);
        }
        InterfaceC1449930nj2 interfaceC1449930nj2 = (InterfaceC1449930nj2) interfaceC638270OtyLJ;
        if (interfaceC1449930nj2 != null) {
            interfaceC1449930nj2.jg(true);
        }
        this.LIZJ.c = true;
        this.LIZIZ = RxBus.LIZJ().LIZIZ(C1448520ngl.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, taskContext, 126), 457), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1062), 457));
        return C1446970neG.LIZ;
    }
}
