package com.bytedance.android.live.xplay.basic.engine;

import X.C07VH;
import X.C1477710oRq;
import X.InterfaceC1477790oRy;
import X.InterfaceC1478130oSW;
import Y.AConsumerS117S0100000_30;
import Y.AFunctionS463S0100000_30;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.xplay.basic.XplayMonitorSession;
import com.bytedance.android.live.xplay.basic.XplayTasksDslKt;
import com.bytedance.android.live.xplay.basic.api.XplayBasicState;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayLaunchService implements C07VH, InterfaceC1478130oSW {
    public final C1477710oRq a;
    public final InterfaceC1477790oRy b;
    public final XplayMonitorSession c;
    public final CompositeDisposable d;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
        this.d.clear();
    }

    @Override // X.InterfaceC1478130oSW
    public final void launch() {
        RxUtilKt.LIZIZ(XplayTasksDslKt.LIZ(new ALambdaS914S0100000_30(this, 1025)).LIZ().LIZ().subscribe(new Action() { // from class: X.0oST
            @Override // io.reactivex.functions.Action
            public final void run() {
            }
        }, new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(94), 445)), this.d);
    }

    public final Completable LIZ(XplayBasicState xplayBasicState) {
        PublishSubject publishSubjectLJJLJ = this.b.LJJLJ();
        final ALambdaS899S0100000_15 aLambdaS899S0100000_15 = new ALambdaS899S0100000_15(xplayBasicState, 380);
        Completable completableFlatMapCompletable = Observable.merge(publishSubjectLJJLJ.filter(new Predicate(aLambdaS899S0100000_15) { // from class: X.0oS3
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS899S0100000_15, "function");
                this.a = aLambdaS899S0100000_15;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }), this.b.getOnError().flatMap(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(261), 38))).take(1L).flatMapCompletable(new AFunctionS463S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(262), 38));
        Intrinsics.checkNotNullExpressionValue(completableFlatMapCompletable, "flatMapCompletable(...)");
        return completableFlatMapCompletable;
    }

    public XplayLaunchService(C1477710oRq newEnv, InterfaceC1477790oRy xplayCoreService, XplayMonitorSession monitorSession) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(xplayCoreService, "xplayCoreService");
        Intrinsics.checkNotNullParameter(monitorSession, "monitorSession");
        this.a = newEnv;
        this.b = xplayCoreService;
        this.c = monitorSession;
        this.d = new CompositeDisposable();
    }
}
