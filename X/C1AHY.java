package X;

import Y.AConsumerS50S0400000_46;
import io.reactivex.Observable;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.functions.Consumer;
import io.reactivex.plugins.RxJavaPlugins;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.1AHY, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1AHY {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1AHZ] */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.1AFQ, X.1AHa, java.lang.Object] */
    public static final <T> Observable<T> LIZ(final C1AFJ<T> fluentObservable) {
        Intrinsics.checkNotNullParameter(fluentObservable, "fluentObservable");
        final BehaviorSubject behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create<T>()");
        T tLIZ = fluentObservable.LIZ();
        if (tLIZ != null) {
            behaviorSubjectCreate.onNext(tLIZ);
        }
        final ?? r5 = new C1AFQ() { // from class: X.1AHa
            @Override // X.C1AFQ
            public final void update(Object obj) {
                BehaviorSubject rxObservable = behaviorSubjectCreate;
                Intrinsics.checkNotNullParameter(rxObservable, "$rxObservable");
                if (obj != null) {
                    rxObservable.onNext(obj);
                }
            }
        };
        fluentObservable.LJI(r5);
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        booleanRef.element = true;
        final AConsumerS50S0400000_46 aConsumerS50S0400000_46 = new AConsumerS50S0400000_46(booleanRef, fluentObservable, r5, behaviorSubjectCreate, 1);
        final ?? r1 = new Action() { // from class: X.1AHZ
            @Override // io.reactivex.functions.Action
            public final void run() {
                BehaviorSubject rxObservable = behaviorSubjectCreate;
                Ref.BooleanRef registered = booleanRef;
                C1AFJ fluentObservable2 = fluentObservable;
                C1AFQ observer = r5;
                Intrinsics.checkNotNullParameter(rxObservable, "$rxObservable");
                Intrinsics.checkNotNullParameter(registered, "$registered");
                Intrinsics.checkNotNullParameter(fluentObservable2, "$fluentObservable");
                Intrinsics.checkNotNullParameter(observer, "$observer");
                if (!rxObservable.hasObservers() && registered.element) {
                    fluentObservable2.LJII(observer);
                    registered.element = false;
                }
            }
        };
        AbstractC1629220sOD<T, T> abstractC1629220sOD = new AbstractC1629220sOD<T, T>(behaviorSubjectCreate, aConsumerS50S0400000_46, r1) { // from class: X.0sOC
            public final Consumer<? super Disposable> b;
            public final Action c;

            @Override // io.reactivex.Observable
            public final void subscribeActual(Observer<? super T> observer) {
                Intrinsics.checkNotNullParameter(observer, "observer");
                this.a.subscribe(new C1629200sOB(observer, this.b, this.c));
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(behaviorSubjectCreate);
                Intrinsics.checkNotNullParameter(behaviorSubjectCreate, "upstream");
                Intrinsics.checkNotNullParameter(aConsumerS50S0400000_46, "onSubscribe");
                Intrinsics.checkNotNullParameter(r1, "onDispose");
                this.b = aConsumerS50S0400000_46;
                this.c = r1;
            }
        };
        RxJavaPlugins.onAssembly(abstractC1629220sOD);
        return abstractC1629220sOD;
    }
}
