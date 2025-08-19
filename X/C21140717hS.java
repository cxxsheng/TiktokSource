package X;

import Y.AActionS418S0200000_43;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS204S0200000_43;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17hS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21140717hS implements C17WA, C07VH {
    public final C21123717ei a;
    public final InterfaceC21122117eS b;
    public final CompositeDisposable c;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C17WA
    public final void helloThrowBizError() {
        throw C21129117fa.LIZIZ("fake biz exception", null);
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerBizError() {
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hT
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                DisposableKt.bind(((InterfaceC21141017hV) c21140717hS.a.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21141017hV.class), CenterServiceType.BUSINESS_SERVICE)).dynamicHelloThrowBizError().subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 130), 296), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 131), 297)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerHello() {
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hX
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                DisposableKt.bind(((InterfaceC21141017hV) c21140717hS.a.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21141017hV.class), CenterServiceType.BUSINESS_SERVICE)).dynamicHello("native").subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 125), 291), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, NitaOptAB.OPEN_ALL), 293)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerHelloStream() {
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hU
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                Ref.IntRef intRef = new Ref.IntRef();
                DisposableKt.bind(((InterfaceC21141017hV) c21140717hS.a.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21141017hV.class), CenterServiceType.BUSINESS_SERVICE)).dynamicHelloStream("native").subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(intRef, emitter, 20), 286), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 123), 287), new AActionS418S0200000_43(intRef, emitter, 13)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerNoSuchMethod() {
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hR
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                InterfaceC21122117eS interfaceC21122117eS = c21140717hS.b;
                InterfaceC21122117eS.LJJLJ.getClass();
                DisposableKt.bind(interfaceC21122117eS.LJJIIJ(C21122217eT.LIZJ, "webcast.revenue.biz.demo.DynamicDemoService", "1919810", new C21130017fj(new JsonObject(), System.currentTimeMillis()), false).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 128), 294), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 129), 295)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerNoSuchService() {
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hQ
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                InterfaceC21122117eS interfaceC21122117eS = c21140717hS.b;
                InterfaceC21122117eS.LJJLJ.getClass();
                DisposableKt.bind(interfaceC21122117eS.LJJIIJ(C21122217eT.LIZJ, "webcast.fake.114514", "1919810", new C21130017fj(new JsonObject(), System.currentTimeMillis()), false).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 132), 298), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 133), 285)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Observable<C21141417hZ> helloStreamActiveClose() {
        Observable map = Observable.interval(5L, TimeUnit.SECONDS).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(68), 58));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.C17WA
    public final Single<Unit> helloThrowInternalError() {
        Single<Unit> singleError = Single.error(C21129117fa.LIZJ("fake framework exception", null));
        Intrinsics.checkNotNullExpressionValue(singleError, "error(...)");
        return singleError;
    }

    @Override // X.C17WA
    public final Observable<C21141417hZ> helloStreamPassiveClose() {
        Observable<C21141417hZ> observableTake = Observable.interval(5L, TimeUnit.SECONDS).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(71), 56)).take(3L);
        Intrinsics.checkNotNullExpressionValue(observableTake, "take(...)");
        return observableTake;
    }

    @Override // X.C17WA
    public final C21141417hZ hello(String myName) {
        Intrinsics.checkNotNullParameter(myName, "myName");
        C21141417hZ c21141417hZ = new C21141417hZ();
        c21141417hZ.LIZ("greeting: myName");
        return c21141417hZ;
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerStreamActiveClose(String myName) {
        Intrinsics.checkNotNullParameter(myName, "myName");
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hY
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                DisposableKt.bind(((InterfaceC21141017hV) c21140717hS.a.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21141017hV.class), CenterServiceType.BUSINESS_SERVICE)).dynamicHelloStreamActiveClose().map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(67), 57)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(69), 290), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 126), 292), new AActionS602S0100000_43(emitter, 21)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Single<Unit> nativeTriggerStreamPassiveClose(String myName) {
        Intrinsics.checkNotNullParameter(myName, "myName");
        Single<Unit> singleCreate = Single.create(new SingleOnSubscribe() { // from class: X.17hW
            @Override // io.reactivex.SingleOnSubscribe
            public final void subscribe(SingleEmitter emitter) {
                C21140717hS c21140717hS = this.LIZ;
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                DisposableKt.bind(((InterfaceC21141017hV) c21140717hS.a.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21141017hV.class), CenterServiceType.BUSINESS_SERVICE)).dynamicHelloStreamPassiveClose().take(4L).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(66), 288), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(emitter, 124), 289), new AActionS602S0100000_43(emitter, 20)), c21140717hS.c);
            }
        });
        Intrinsics.checkNotNullExpressionValue(singleCreate, "create(...)");
        return singleCreate;
    }

    @Override // X.C17WA
    public final Observable<C21141417hZ> helloStream(String myName) {
        Intrinsics.checkNotNullParameter(myName, "myName");
        Observable map = Observable.interval(5L, TimeUnit.SECONDS).map(new AFunctionS475S0100000_43((Object) new AObjectS134S0000000_43(70), 59));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public C21140717hS(C21123717ei rpcService, InterfaceC21122117eS centerService) {
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(centerService, "centerService");
        this.a = rpcService;
        this.b = centerService;
        this.c = new CompositeDisposable();
    }
}
