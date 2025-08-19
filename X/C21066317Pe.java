package X;

import Y.AConsumerS130S0100000_43;
import Y.AConsumerS193S0000000_42;
import Y.AFunctionS448S0100000_15;
import Y.AFunctionS460S0100000_27;
import Y.AFunctionS475S0100000_43;
import Y.AOSubscribeS780S0100000_42;
import Y.AObjectS109S0000000_15;
import Y.AObjectS204S0200000_43;
import Y.AObjectS27S1000000_43;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import io.reactivex.Observable;
import io.reactivex.functions.Predicate;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Pe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21066317Pe implements C07VH, InterfaceC21066517Pg, C17W3 {
    public final InterfaceC1642330sjM a;
    public final InterfaceC926160a6F b;
    public final InterfaceC1487320ohL c;
    public final PublishSubject d;
    public final PublishSubject e;
    public final Observable<JsonObject> f;
    public InterfaceC1759020vlZ g;

    @Override // X.C17W3
    public final void LIZ() {
    }

    @Override // X.C17W3
    public final void onP0WidgetLoaded() {
    }

    @Override // X.C17W3
    public final void onWidgetLoaded() {
    }

    @Override // X.InterfaceC21066517Pg
    public final InterfaceC1759020vlZ nq() {
        InterfaceC1759020vlZ interfaceC1759020vlZ = this.g;
        if (interfaceC1759020vlZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_seiWriter");
            return null;
        }
        return interfaceC1759020vlZ;
    }

    @Override // X.C07VH
    public final void onStop() {
        this.e.onComplete();
        this.g = new C1789550wYo();
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC1759020vlZ c1789550wYo;
        if (this.a.isAnchor()) {
            c1789550wYo = new C1775910wCo();
        } else {
            c1789550wYo = new C1789550wYo();
        }
        this.g = c1789550wYo;
    }

    @Override // X.C17W3
    public final void LJIILL() {
        this.d.onComplete();
        InterfaceC1759020vlZ interfaceC1759020vlZ = this.g;
        if (interfaceC1759020vlZ == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_seiWriter");
            interfaceC1759020vlZ = null;
        }
        if (interfaceC1759020vlZ instanceof C1775910wCo) {
            RxUtilKt.asObservable(this.a.getDataCenter(), "cmd_anchor_broadcast_start", true).take(1L).doOnNext(new AConsumerS193S0000000_42(2)).flatMapMaybe(new AFunctionS475S0100000_43(this, 53)).takeUntil(this.e).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS204S0200000_43(interfaceC1759020vlZ, this, 13), 226));
        }
    }

    @Override // X.InterfaceC21066517Pg
    public final Observable<JsonElement> Ox(final String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        Observable<JsonObject> observable = this.f;
        final AObjectS27S1000000_43 aObjectS27S1000000_43 = new AObjectS27S1000000_43(key, 2);
        Observable map = observable.filter(new Predicate() { // from class: X.17Pf
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object p0) {
                Function1 function1 = aObjectS27S1000000_43;
                Intrinsics.checkNotNullParameter(p0, "p0");
                return ((Boolean) function1.invoke(p0)).booleanValue();
            }
        }).map(new AFunctionS460S0100000_27((Object) new Function1() { // from class: X.0i6Q
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                String str = key;
                JsonObject it = (JsonObject) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                return it.get(str);
            }
        }, 3));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    public C21066317Pe(InterfaceC1642330sjM roomDataService, InterfaceC926160a6F roomPlayer, InterfaceC1487320ohL roomService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(roomPlayer, "roomPlayer");
        Intrinsics.checkNotNullParameter(roomService, "roomService");
        this.a = roomDataService;
        this.b = roomPlayer;
        this.c = roomService;
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.d = publishSubjectCreate;
        PublishSubject publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.e = publishSubjectCreate2;
        Observable observableCreate = Observable.create(new AOSubscribeS780S0100000_42(this, 4));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableConcat = Observable.concat(publishSubjectCreate, observableCreate);
        Intrinsics.checkNotNullExpressionValue(observableConcat, "concat(...)");
        Observable map = observableConcat.observeOn(Schedulers.computation()).map(new AFunctionS448S0100000_15(new AObjectS109S0000000_15(1), 18));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        this.f = RxUtilKt.LJ(map).takeUntil(RxUtilKt.LJ(publishSubjectCreate2)).share();
    }
}
