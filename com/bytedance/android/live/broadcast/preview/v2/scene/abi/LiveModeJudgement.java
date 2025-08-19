package com.bytedance.android.live.broadcast.preview.v2.scene.abi;

import X.AbstractC1443810nZA;
import X.C1444390na6;
import X.InterfaceC1443830nZC;
import X.InterfaceC1444380na5;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveModeJudgement {
    public final C1444390na6 LIZ;
    public final HashMap<AbstractC1443810nZA, InterfaceC1444380na5<? extends InterfaceC1443830nZC>> LIZIZ;
    public final CompositeDisposable LIZJ;

    public LiveModeJudgement(C1444390na6 manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        this.LIZ = manager;
        this.LIZIZ = new HashMap<>();
        this.LIZJ = new CompositeDisposable();
    }

    public final <T extends InterfaceC1443830nZC> void LIZ(InterfaceC1444380na5<T> interfaceC1444380na5) {
        this.LIZIZ.put(interfaceC1444380na5.LIZIZ(), interfaceC1444380na5);
        RxUtilKt.LIZIZ(interfaceC1444380na5.LIZ().subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 244), 134)), this.LIZJ);
    }
}
