package X;

import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.profit.dress.IDressModel;
import com.bytedance.android.live.profit.dress.IDressService;
import com.bytedance.android.livedress.impl.DressResourceManager;
import com.bytedance.android.livedress.impl.DressScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.disposables.CompositeDisposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.17Np, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21062217Np implements C07VH, InterfaceC21062317Nq {
    public final DressScope a;
    public final InterfaceC1605870rmY b;
    public final InterfaceC1636450sZs c;
    public final IDressService d;
    public final InterfaceC210086172z e;
    public final CompositeDisposable f;

    @Override // X.C07VH
    public final void onStop() {
        this.f.clear();
        C21096817aN c21096817aN = C21096817aN.LIZ;
        C21096817aN.LIZIZ.clear();
    }

    @Override // X.InterfaceC21062317Nq
    public final InterfaceC953550aoQ jo() {
        DressScope dressScope = this.a;
        ScopeManager.LIZ.getClass();
        return (InterfaceC953550aoQ) ((C07VH) ScopeManager.LJFF(dressScope, DressResourceManager.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0mtQ] */
    @Override // X.C07VH
    public final void onStart() {
        this.b.LJ(Reflection.getOrCreateKotlinClass(InterfaceC21062317Nq.class), this.a);
        DisposableKt.bind(this.e.tx(new InterfaceC1417910mtO() { // from class: X.0mtQ
            @Override // X.InterfaceC1417910mtO
            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                return MapsKt__MapsKt.emptyMap();
            }

            @Override // X.InterfaceC1417910mtO
            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager manager) {
                Intrinsics.checkNotNullParameter(manager, "manager");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                final C21062217Np c21062217Np = this.a;
                linkedHashMap.put("getDressInfo", new InterfaceC1418390muA() { // from class: X.0muB
                    @Override // X.InterfaceC1418390muA
                    public final C21100117au provideMethod() {
                        return new C21100117au(c21062217Np.d);
                    }
                });
                return linkedHashMap;
            }
        }), this.f);
        this.d.onRoomChanged(this.c.k6().getIdStr());
    }

    @Override // X.InterfaceC21062317Nq
    public final IDressModel getDressModel(String dressId, int i, String function) {
        Intrinsics.checkNotNullParameter(dressId, "dressId");
        Intrinsics.checkNotNullParameter(function, "function");
        return this.d.getDressModel(dressId, 0, function);
    }

    public C21062217Np(DressScope myScope, InterfaceC1605870rmY inst, InterfaceC1636450sZs roomDataService, IDressService dressGlobalService, InterfaceC210086172z hybridService) {
        Intrinsics.checkNotNullParameter(myScope, "myScope");
        Intrinsics.checkNotNullParameter(inst, "inst");
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        Intrinsics.checkNotNullParameter(dressGlobalService, "dressGlobalService");
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.a = myScope;
        this.b = inst;
        this.c = roomDataService;
        this.d = dressGlobalService;
        this.e = hybridService;
        this.f = new CompositeDisposable();
    }
}
