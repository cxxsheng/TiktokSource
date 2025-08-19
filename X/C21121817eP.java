package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS134S0000000_43;
import Y.AObjectS332S0100000_43;
import android.content.Context;
import android.net.Uri;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyRoomStateRequestState;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.revenue.platform.api.core.List_jvmAndroidSharedKt;
import com.bytedance.revenue.platform.api.core.Uris;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.bytedance.revenue.platform.api.serialize.Json;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.schedulers.Schedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21121817eP implements InterfaceC21092017Zb {
    public static final long LJIIJJI = ((Number) C0QIW.LIZIZ.getValue(null, C0QIW.LIZ[0])).longValue();
    public static final /* synthetic */ int LJIIL = 0;
    public final InterfaceC20969616ux LIZ;
    public final InterfaceC21093617Zr LIZIZ;
    public final InterfaceC21122117eS LIZJ;
    public final Context LIZLLL;
    public final RevenueInstanceScope LJ;
    public C17MI LJFF;
    public String LJI;
    public final BehaviorSubject<String> LJII;
    public C21133517gI LJIIIIZZ;
    public final CompositeDisposable LJIIIZ;
    public boolean LJIIJ;

    @Override // X.InterfaceC21092017Zb
    public final BehaviorSubject LIZ() {
        return this.LJII;
    }

    @Override // X.InterfaceC21092017Zb
    public final C21133517gI LIZJ() {
        return this.LJIIIIZZ;
    }

    @Override // X.InterfaceC21092017Zb
    public final C17MI getServiceCenter() {
        return this.LJFF;
    }

    @Override // X.InterfaceC21092017Zb
    public final String getServiceVersion() {
        return this.LJI;
    }

    public final void LJ() {
        C21223317um.LIZLLL("DynamicCenterServiceManager", "stop Lynx service Center");
        ((AbstractC21092417Zf) C1486800ogV.LIZ(C21092317Ze.class)).LJIIIZ(this, this.LJ);
        C17MI c17mi = this.LJFF;
        if (c17mi != null) {
            c17mi.dispose();
        }
        this.LJIIIZ.dispose();
    }

    @Override // X.InterfaceC21092017Zb
    public final void onStart() {
        if (this.LJFF != null) {
            return;
        }
        ((C21092317Ze) C1486800ogV.LIZ(C21092317Ze.class)).LJIILIIL(this, this.LJ);
        InterfaceC20969616ux interfaceC20969616ux = this.LIZ;
        Context context = this.LIZLLL;
        AbstractC20969316uu<C20969516uw> abstractC20969316uu = new AbstractC20969316uu<C20969516uw>() { // from class: X.16uv
            {
                new C20969516uw("revenue_service_center");
            }
        };
        Uris uris = Uris.INSTANCE;
        ReadOnlyProperty readOnlyProperty = C0QIW.LIZJ;
        KProperty<?>[] kPropertyArr = C0QIW.LIZ;
        Uri.Builder builderBuildUpon = uris.parse((String) readOnlyProperty.getValue(null, kPropertyArr[1])).buildUpon();
        String json = GsonProtectorUtils.toJson(Json.getGson(), C0QIW.LIZLLL.getValue(null, kPropertyArr[2]));
        Intrinsics.checkNotNullExpressionValue(json, "gson.toJson(obj)");
        C17MI card = interfaceC20969616ux.Pm0(context, abstractC20969316uu, builderBuildUpon.appendQueryParameter("revenue_service_urls", json).build(), new AObjectS332S0100000_43(this, 548));
        Intrinsics.checkNotNull(card);
        Intrinsics.checkNotNullParameter(card, "card");
        C21092917Zk c21092917Zk = (C21092917Zk) card;
        this.LJIIIIZZ = c21092917Zk.b;
        c21092917Zk.e.load(null, null);
        this.LJFF = card;
    }

    @Override // X.InterfaceC21092017Zb
    public final void onWidgetLoaded() {
        if (!this.LJIIJ) {
            this.LJIIJ = true;
            DisposableKt.bind(((InterfaceC21122017eR) this.LIZIZ.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21122017eR.class), CenterServiceType.CENTER_SERVICE)).notifyRoomState(NotifyRoomStateRequestState.ENTERED.getTag()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(271), 920), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(272), 921)), this.LJIIIZ);
        }
    }

    @Override // X.InterfaceC21092017Zb
    public final void LIZLLL() {
        if (this.LIZJ.LJIILL() == NotifyServiceCenterStateRequest.State.STOPPED) {
            LJ();
            return;
        }
        DisposableKt.bind(((InterfaceC21122017eR) this.LIZIZ.LJIIJ(Reflection.getOrCreateKotlinClass(InterfaceC21122017eR.class), CenterServiceType.CENTER_SERVICE)).notifyRoomState(NotifyRoomStateRequestState.LEFT.getTag()).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(273), 923), new AConsumerS130S0100000_43((Object) new AObjectS134S0000000_43(275), 925)), this.LJIIIZ);
        if (this.LJIIIIZZ != null) {
            this.LIZJ.LJIILIIL();
        }
        this.LJIIIIZZ = null;
        long j = LJIIJJI;
        Scheduler schedulerComputation = Schedulers.computation();
        Intrinsics.checkNotNullExpressionValue(schedulerComputation, "computation()");
        Observable<Long> observableTimer = Observable.timer(j, TimeUnit.MILLISECONDS, schedulerComputation);
        Intrinsics.checkNotNullExpressionValue(observableTimer, "timer(delay, TimeUnit.MILLISECONDS, scheduler)");
        DisposableKt.bind(observableTimer.subscribe(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(this, 546), 932)), this.LJIIIZ);
    }

    @Override // X.InterfaceC21092017Zb
    public final void LIZIZ(NotifyServiceCenterStateRequest request) {
        List<InterfaceC21123317ee> listEmptyList;
        Intrinsics.checkNotNullParameter(request, "request");
        int state = request.getState();
        if (state == NotifyServiceCenterStateRequest.State.STARTED.getTag()) {
            C21223317um.LIZLLL("DynamicCenterServiceManager", "center started");
            String value = request.getServiceVersion();
            if (value == null) {
                value = this.LJI;
            }
            Intrinsics.checkNotNullParameter(value, "value");
            this.LJI = value;
            this.LJII.onNext(value);
            C21133517gI c21133517gI = this.LJIIIIZZ;
            if (c21133517gI != null) {
                this.LIZJ.LJIILJJIL(List_jvmAndroidSharedKt.kmpListOf("core.service.DynamicHostService"), c21133517gI);
                return;
            }
            throw C21129117fa.LIZJ("update dynamic service before jsb ready, initialize failed", null);
        }
        if (state == NotifyServiceCenterStateRequest.State.SCRIPTS_LOADED.getTag()) {
            InterfaceC21122617eX stateLoaded = request.getStateLoaded();
            if (stateLoaded == null || (listEmptyList = stateLoaded.getServices()) == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listEmptyList, 10));
            Iterator<T> it = listEmptyList.iterator();
            while (it.hasNext()) {
                arrayList.add(((InterfaceC21123317ee) it.next()).getInterfaceId());
            }
            String value2 = request.getServiceVersion();
            if (value2 == null) {
                value2 = this.LJI;
            }
            Intrinsics.checkNotNullParameter(value2, "value");
            this.LJI = value2;
            this.LJII.onNext(value2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("updateDynamicServices: ");
            sb.append(arrayList);
            C21223317um.LIZLLL("DynamicCenterServiceManager", StringBuilderCache.release(sb));
            C21133517gI c21133517gI2 = this.LJIIIIZZ;
            if (c21133517gI2 != null) {
                this.LIZJ.LIZLLL(arrayList, c21133517gI2);
                return;
            }
            throw C21129117fa.LIZJ("update dynamic service before jsb ready, initialize failed", null);
        }
        if (state == NotifyServiceCenterStateRequest.State.STOPPED.getTag()) {
            LJ();
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("receive unknown state: ");
        sb2.append(request.getState());
        C21223317um.LIZJ(4, "DynamicCenterServiceManager", StringBuilderCache.release(sb2), null);
    }

    public C21121817eP(InterfaceC20969616ux lynxCardService, InterfaceC21093617Zr rpcService, InterfaceC21122117eS centerService, Context context, RevenueInstanceScope scope) {
        Intrinsics.checkNotNullParameter(lynxCardService, "lynxCardService");
        Intrinsics.checkNotNullParameter(rpcService, "rpcService");
        Intrinsics.checkNotNullParameter(centerService, "centerService");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.LIZ = lynxCardService;
        this.LIZIZ = rpcService;
        this.LIZJ = centerService;
        this.LIZLLL = context;
        this.LJ = scope;
        this.LJI = "0.0.0.0";
        BehaviorSubject<String> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create()");
        this.LJII = behaviorSubjectCreate;
        this.LJIIIZ = new CompositeDisposable();
    }
}
