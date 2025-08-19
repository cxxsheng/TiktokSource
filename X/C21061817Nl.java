package X;

import Y.AConsumerS119S0100000_32;
import Y.AObjectS63S1100000_32;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.profit.privilege.scope.PrivilegeScope;
import com.bytedance.android.live.profit.privilege.service.PrivilegeFuncService;
import com.bytedance.android.live.profit.privilege.service.PrivilegePreloadService;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21061817Nl implements ModuleManifest, ServiceFactory {
    public static final C21061817Nl LIZIZ = new C21061817Nl();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C21206217s1.class, Collections.singleton(InterfaceC1635730sYi.class), this, 0), new ServiceDescriptor(C21061917Nm.class, Collections.singleton(C21061917Nm.class), this, 1), new ServiceDescriptor(C21206317s2.class, Collections.singleton(C21206317s2.class), this, 2), new ServiceDescriptor(C1418180mtp.class, SetsKt__SetsKt.emptySet(), this, 3), new ServiceDescriptor(PrivilegeFuncService.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(C1636460sZt.class, SetsKt__SetsKt.emptySet(), this, 5), new ServiceDescriptor(PrivilegePreloadService.class, SetsKt__SetsKt.emptySet(), this, 6), new ServiceDescriptor(C17ML.class, SetsKt__SetsKt.emptySet(), this, 7)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{PrivilegeScope.class, RevenueInstanceScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, PrivilegeScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            return Collections.singletonList(this.LIZ[7]);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined Scope ");
        sb.append(scopeCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new C21206217s1(((RevenueInstanceScope) C17W8.LIZJ(context, PrivilegeScope.class, "inst")).getRevenueInstance(), (PrivilegeScope) C17W8.LIZJ(context, PrivilegeScope.class, "myScope"), (PrivilegeFuncService) C17W8.LIZJ(context, PrivilegeFuncService.class, "funService"), (C21061917Nm) C17W8.LIZJ(context, C21061917Nm.class, "dataService"), (C21206317s2) C17W8.LIZJ(context, C21206317s2.class, "repository"));
            case 1:
                return new C21061917Nm((C21206317s2) C17W8.LIZJ(context, C21206317s2.class, "repository"));
            case 2:
                return new C21206317s2((InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (InterfaceC21150317j0) C17W8.LIZJ(context, InterfaceC21150317j0.class, "walletService"));
            case 3:
                return new C07VH() { // from class: X.0mtp
                    public final CompositeDisposable a = new CompositeDisposable();

                    @Override // X.C07VH
                    public final void onStop() {
                        this.a.clear();
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        RxUtilKt.LIZIZ(((C17AI) C1486800ogV.LIZ(C17AI.class)).qk(new InterfaceC1417900mtN() { // from class: X.0msy
                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, InterfaceC1418390muA<Object, ?>> LIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417910mtO
                            public final Map<String, BaseStatelessMethod<Object, ?>> LIZIZ(IJSBridgeManager iJSBridgeManager) {
                                return C1417660msz.LIZIZ(iJSBridgeManager);
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatelessMethod<?, ?>> LIZJ(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsKt.emptyMap();
                            }

                            @Override // X.InterfaceC1417900mtN
                            public final Map<String, BaseStatefulMethod.Provider> LIZLLL(IJSBridgeManager manager) {
                                Intrinsics.checkNotNullParameter(manager, "manager");
                                return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("live.update_fansclub_info", new BaseStatefulMethod.Provider() { // from class: X.0mhT
                                    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                    public final BaseStatefulMethod provideMethod() {
                                        return new AbstractC1409610mg0<C1751806mn, Object>() { // from class: X.0mhS
                                            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                            public final void invoke(Object params, CallContext context2) {
                                                Intrinsics.checkNotNullParameter(params, "params");
                                                Intrinsics.checkNotNullParameter(context2, "context");
                                                InterfaceC1614080rzn interfaceC1614080rznLIZJ = C1635900sYz.LIZJ();
                                                if (interfaceC1614080rznLIZJ != null) {
                                                    interfaceC1614080rznLIZJ.VR();
                                                    finishWithSuccess();
                                                } else {
                                                    finishWithFailure();
                                                }
                                            }
                                        };
                                    }
                                }));
                            }
                        }), this.a);
                    }
                };
            case 4:
                return new PrivilegeFuncService((C21206317s2) C17W8.LIZJ(context, C21206317s2.class, "repository"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1641580si9) C17W8.LIZJ(context, InterfaceC1641580si9.class, "roomMessageService"));
            case 5:
                final InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService");
                final InterfaceC1640640sgd interfaceC1640640sgd = (InterfaceC1640640sgd) C17W8.LIZJ(context, InterfaceC1640640sgd.class, "vsService");
                return new C07VH(interfaceC1636450sZs, interfaceC1640640sgd) { // from class: X.0sZt
                    public final InterfaceC1636450sZs a;
                    public final InterfaceC1640640sgd b;
                    public final CompositeDisposable c;

                    @Override // X.C07VH
                    public final void onStop() {
                        this.c.dispose();
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // X.C07VH
                    public final void onStart() {
                        String str;
                        if (!this.b.Fd0() && !this.a.isAnchor()) {
                            HashMap map = (HashMap) C1649380suj.LIZIZ.getValue(null, C1649380suj.LIZ[0]);
                            String currentUserId = ((InterfaceC1486810ogW) C1486800ogV.LIZ(InterfaceC1486810ogW.class)).getCurrentUserId();
                            if (map != null && (str = (String) map.get(currentUserId)) != null && str.length() > 0) {
                                CompositeDisposable compositeDisposable = this.c;
                                Observable<Long> observableTimer = Observable.timer(1000L, TimeUnit.MILLISECONDS);
                                Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                                Intrinsics.checkNotNullExpressionValue(schedulerMainThread, "mainThread()");
                                compositeDisposable.add(observableTimer.observeOn(schedulerMainThread).subscribe(new AConsumerS119S0100000_32((Object) new AObjectS63S1100000_32(currentUserId, map, 0), 51)));
                            }
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1636450sZs, "roomDataService");
                        Intrinsics.checkNotNullParameter(interfaceC1640640sgd, "vsService");
                        this.a = interfaceC1636450sZs;
                        this.b = interfaceC1640640sgd;
                        this.c = new CompositeDisposable();
                    }
                };
            case 6:
                return new PrivilegePreloadService((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"));
            case 7:
                return new C17ML((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
