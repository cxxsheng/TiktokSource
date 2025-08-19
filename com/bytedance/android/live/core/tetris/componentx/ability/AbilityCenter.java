package com.bytedance.android.live.core.tetris.componentx.ability;

import X.InterfaceC1445020nb7;
import X.InterfaceC1572905z2;
import Y.AFunctionS440S0100000_6;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AbilityCenter implements InterfaceC1572905z2 {
    public final ConcurrentHashMap<Class<? extends InterfaceC1445020nb7>, InterfaceC1445020nb7> LIZ = new ConcurrentHashMap<>();
    public final PublishSubject<Pair<Class<? extends InterfaceC1445020nb7>, InterfaceC1445020nb7>> LIZIZ;

    public AbilityCenter() {
        PublishSubject<Pair<Class<? extends InterfaceC1445020nb7>, InterfaceC1445020nb7>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
    }

    @Override // X.InterfaceC1572905z2
    public <T extends InterfaceC1445020nb7> void LIZIZ(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ.remove(clazz);
    }

    @Override // X.InterfaceC1572905z2
    public <T extends InterfaceC1445020nb7> T getAbility(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1445020nb7 interfaceC1445020nb7 = this.LIZ.get(clazz);
        if (interfaceC1445020nb7 instanceof InterfaceC1445020nb7) {
            return (T) interfaceC1445020nb7;
        }
        return null;
    }

    public final <T extends InterfaceC1445020nb7> Observable<T> LIZLLL(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC1445020nb7 interfaceC1445020nb7 = this.LIZ.get(clazz);
        if ((interfaceC1445020nb7 instanceof InterfaceC1445020nb7) && interfaceC1445020nb7 != null) {
            Observable<T> observable = Single.just(interfaceC1445020nb7).toObservable();
            Intrinsics.checkNotNull(observable);
            return observable;
        }
        PublishSubject<Pair<Class<? extends InterfaceC1445020nb7>, InterfaceC1445020nb7>> publishSubject = this.LIZIZ;
        final ALambdaS887S0100000_3 aLambdaS887S0100000_3 = new ALambdaS887S0100000_3(clazz, 70);
        Observable<T> observable2 = (Observable<T>) publishSubject.filter(new Predicate(aLambdaS887S0100000_3) { // from class: X.0AvN
            public final /* synthetic */ Function1 a;

            {
                Intrinsics.checkNotNullParameter(aLambdaS887S0100000_3, "function");
                this.a = aLambdaS887S0100000_3;
            }

            @Override // io.reactivex.functions.Predicate
            public final /* synthetic */ boolean test(Object obj) {
                return ((Boolean) this.a.invoke(obj)).booleanValue();
            }
        }).map(new AFunctionS440S0100000_6(AFLambdaS358S0000000_6.get$arr$(32), 0));
        Intrinsics.checkNotNull(observable2);
        return observable2;
    }

    @Override // X.InterfaceC1572905z2
    public <T extends InterfaceC1445020nb7> void LIZ(Class<T> clazz, T ability) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(ability, "ability");
        this.LIZ.put(clazz, ability);
        this.LIZIZ.onNext(TuplesKt.to(clazz, ability));
    }

    public final <T extends InterfaceC1445020nb7> void LIZJ(Class<T> clazz, Function1<? super T, Unit> func) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(func, "func");
        InterfaceC1445020nb7 interfaceC1445020nb7 = this.LIZ.get(clazz);
        if ((interfaceC1445020nb7 instanceof InterfaceC1445020nb7) && interfaceC1445020nb7 != null) {
            func.invoke(interfaceC1445020nb7);
        }
    }
}
