package com.bytedance.android.live.profit.taskcenter.panel.strategy;

import X.C1774606qT;
import X.C21230517vw;
import X.InterfaceC21231317w4;
import Y.AConsumerS130S0100000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.taskcenter.panel.model.PanelInfo;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class DialogAndTipMutex implements InterfaceC21231317w4 {
    public static final DialogAndTipMutex LIZ = new DialogAndTipMutex();
    public static final CompositeDisposable LIZIZ = new CompositeDisposable();

    @Override // X.InterfaceC21231317w4
    public final void LIZIZ(C21230517vw manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        LIZIZ.clear();
    }

    @Override // X.InterfaceC21231317w4
    public final boolean LIZJ(PanelInfo panelInfo) {
        Intrinsics.checkNotNullParameter(panelInfo, "panelInfo");
        if (panelInfo.LJFF) {
            C1774606qT.LIZIZ().getClass();
            if (C1774606qT.LIZJ()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // X.InterfaceC21231317w4
    public final void LIZ(C21230517vw manager) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        Observable<Boolean> observable = C1774606qT.LIZIZ().LIZIZ;
        final AFLambdaS356S0000000_4 aFLambdaS356S0000000_4 = AFLambdaS356S0000000_4.get$arr$(75);
        RxUtilKt.LIZIZ(observable.filter(new Predicate(aFLambdaS356S0000000_4) { // from class: X.17w5
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS356S0000000_4, "function");
                this.a = aFLambdaS356S0000000_4;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(manager, 256), 142)), LIZIZ);
    }
}
