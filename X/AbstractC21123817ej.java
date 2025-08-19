package X;

import Y.AConsumerS129S0100000_42;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import Y.AObjectS27S1000000_43;
import Y.AObjectS2S2500000_43;
import Y.AObjectS331S0100000_42;
import Y.AObjectS332S0100000_43;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.JsonObject;
import com.xiaomi.camera.sdk.BuildConfig;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.17ej, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public abstract class AbstractC21123817ej implements InterfaceC1610706Cg, InterfaceC21093617Zr, InterfaceC21122117eS {
    public static final List<String> e = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"webcast.revenue.biz.gift.dialog.expansion_controls.ExpansionControlsDataUseCase", "webcast.revenue.biz.gift.dialog.top.GiftTopPanelDataUseCase", "webcast.revenue.biz.gift.dialog.top.GiftDIYCardService", "webcast.revenue.biz.gift.dialog.top.GiftBuffCardService", "webcast.revenue.biz.gift.dialog.top.GiftOperationDataUseCase"});
    public final BehaviorSubject<C21124117em> a;
    public final C21123917ek b;
    public final Map<KClass<?>, Object> c;
    public final List<String> d;

    @Override // X.InterfaceC21122117eS
    public final NotifyServiceCenterStateRequest.State LJIILL() {
        C21124117em value = this.a.getValue();
        Intrinsics.checkNotNull(value);
        return value.LIZIZ;
    }

    @Override // X.InterfaceC21122117eS
    public final void LJIILIIL() {
        this.a.onNext(new C21124117em(0));
        ((ArrayList) this.d).clear();
    }

    public AbstractC21123817ej() {
        BehaviorSubject<C21124117em> behaviorSubjectCreateDefault = BehaviorSubject.createDefault(new C21124117em(0));
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreateDefault, "createDefault(value)");
        this.a = behaviorSubjectCreateDefault;
        this.b = new C21123917ek();
        this.c = new LinkedHashMap();
        this.d = new ArrayList();
    }

    @Override // X.InterfaceC21093617Zr
    public final void LJIIZILJ(InterfaceC21124217en driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        C21123917ek c21123917ek = this.b;
        c21123917ek.getClass();
        if (c21123917ek.LIZ.add(driver)) {
            driver.LIZJ(c21123917ek);
        }
    }

    @Override // X.InterfaceC21122117eS
    public final void LJJII(C21133517gI driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.a.onNext(new C21124117em(driver, NotifyServiceCenterStateRequest.State.PRE_STARTED));
        ((ArrayList) this.d).clear();
    }

    @Override // X.InterfaceC21093617Zr
    public final void LJIIIZ(InterfaceC21124217en driver) {
        Intrinsics.checkNotNullParameter(driver, "driver");
        C21123917ek c21123917ek = this.b;
        c21123917ek.getClass();
        if (c21123917ek.LIZ.remove(driver)) {
            driver.LJII(c21123917ek);
            Set<Map.Entry<String, InterfaceC21124217en>> setEntrySet = c21123917ek.LIZIZ.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            CollectionsKt__MutableCollectionsKt.removeAll(setEntrySet, new AObjectS332S0100000_43(driver, 17));
        }
    }

    @Override // X.InterfaceC21093617Zr
    public final void LIZ(String interfaceId, InterfaceC21124217en driver) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.b.LIZ(interfaceId, driver);
    }

    @Override // X.InterfaceC21122117eS
    public final void LJIILJJIL(List interfaceIds, C21133517gI driver) {
        Intrinsics.checkNotNullParameter(interfaceIds, "interfaceIds");
        Intrinsics.checkNotNullParameter(driver, "driver");
        this.a.onNext(new C21124117em(driver, NotifyServiceCenterStateRequest.State.STARTED));
        ((ArrayList) this.d).clear();
        ((ArrayList) this.d).addAll(interfaceIds);
    }

    @Override // X.InterfaceC21122117eS
    public final void LIZLLL(List interfaceIds, C21133517gI driver) {
        Intrinsics.checkNotNullParameter(interfaceIds, "interfaceIds");
        Intrinsics.checkNotNullParameter(driver, "driver");
        C21124117em value = this.a.getValue();
        Intrinsics.checkNotNull(value);
        if (Intrinsics.areEqual(driver, value.LIZ)) {
            C21124117em value2 = this.a.getValue();
            Intrinsics.checkNotNull(value2);
            if (value2.LIZIZ == NotifyServiceCenterStateRequest.State.STARTED) {
                this.a.onNext(new C21124117em(driver, NotifyServiceCenterStateRequest.State.SCRIPTS_LOADED));
                ((ArrayList) this.d).addAll(interfaceIds);
                return;
            }
        }
        C21223317um.LIZJ(4, "RevenueContainerRpcServiceImpl", "wrong centerDriver state", null);
    }

    @Override // X.InterfaceC21093617Zr
    public final Object LJIJ(String interfaceId, String methodId, JsonObject argument, String url, C1634510sWk callContext) throws Exception {
        C21124017el c21124017elLIZIZ;
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(argument, "argument");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(callContext, "callContext");
        InterfaceC21124217en interfaceC21124217enLIZIZ = this.b.LIZIZ(interfaceId);
        if (interfaceC21124217enLIZIZ == null || (c21124017elLIZIZ = interfaceC21124217enLIZIZ.LIZIZ(new C21130617fp(argument, null, url, "initial_prop", callContext), interfaceId, methodId)) == null) {
            return null;
        }
        Exception exc = c21124017elLIZIZ.LIZJ;
        if (exc == null) {
            return c21124017elLIZIZ.LIZIZ;
        }
        throw exc;
    }

    @Override // X.InterfaceC21122117eS
    public final Observable LJJIIJ(final Set waitForState, final String interfaceId, final String methodId, final C21130017fj arguments, boolean z) {
        C21124117em value;
        NotifyServiceCenterStateRequest.State state;
        Intrinsics.checkNotNullParameter(waitForState, "waitForState");
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        if (z && ((value = this.a.getValue()) == null || (state = value.LIZIZ) == null || !waitForState.contains(state))) {
            Observable observableError = Observable.error(C21129117fa.LIZLLL(interfaceId));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(throwable)");
            return observableError;
        }
        Observable observableCreate = Observable.create(new ObservableOnSubscribe<Object>() { // from class: X.17eo
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<Object> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                emitter.setDisposable(compositeDisposable);
                AbstractC21123817ej abstractC21123817ej = this;
                Set<NotifyServiceCenterStateRequest.State> set = waitForState;
                String str = interfaceId;
                BehaviorSubject<C21124117em> behaviorSubject = abstractC21123817ej.a;
                final AObjectS332S0100000_43 aObjectS332S0100000_43 = new AObjectS332S0100000_43(set, 538);
                Single<R> map = behaviorSubject.filter(new Predicate() { // from class: X.17ep
                    @Override // io.reactivex.functions.Predicate
                    public final boolean test(Object p0) {
                        Function1 function1 = aObjectS332S0100000_43;
                        Intrinsics.checkNotNullParameter(p0, "p0");
                        return ((Boolean) function1.invoke(p0)).booleanValue();
                    }
                }).firstOrError().map(new AFunctionS475S0100000_43((Object) new AObjectS27S1000000_43(str, 15), BuildConfig.VERSION_CODE));
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                DisposableKt.bind(map.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S2500000_43(this, interfaceId, waitForState, methodId, arguments, compositeDisposable, emitter, 1), 908), new AConsumerS129S0100000_42((Object) new AObjectS331S0100000_42(emitter, 17), 120)), compositeDisposable);
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(source)");
        return observableCreate;
    }
}
