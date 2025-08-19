package X;

import com.bytedance.android.live.profit.dress.IDressService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.livedress.impl.DressResourceManager;
import com.bytedance.android.livedress.impl.DressScope;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Nn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21062017Nn implements ModuleManifest, ServiceFactory {
    public static final C21062017Nn LIZIZ = new C21062017Nn();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C21071017Qz.class, Collections.singleton(IBackendHandler.class), this, 0), new ServiceDescriptor(C21096617aL.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{IDressService.class, InterfaceC670420QBh.class}), this, 1), new ServiceDescriptor(C17MN.class, SetsKt__SetsKt.emptySet(), this, 2), new ServiceDescriptor(DressResourceManager.class, Collections.singleton(InterfaceC953550aoQ.class), this, 3), new ServiceDescriptor(C21062217Np.class, Collections.singleton(InterfaceC21062317Nq.class), this, 4)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{RevenueGlobalScope.class, RevenueInstanceScope.class, DressScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            return Collections.singletonList(this.LIZ[2]);
        }
        if (Intrinsics.areEqual(scopeCls, DressScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[3], serviceDescriptorArr2[4]});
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
        if (serviceFactoryIndex == 0) {
            return new C21071017Qz();
        }
        if (serviceFactoryIndex == 1) {
            return new C21096617aL();
        }
        if (serviceFactoryIndex == 2) {
            return new C17MN((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instScope"));
        }
        if (serviceFactoryIndex == 3) {
            return new DressResourceManager((C21062217Np) C17W8.LIZJ(context, C21062217Np.class, "dressRoomService"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "roomMessageService"));
        }
        if (serviceFactoryIndex == 4) {
            return new C21062217Np((DressScope) C17W8.LIZJ(context, DressScope.class, "myScope"), ((RevenueInstanceScope) C17W8.LIZJ(context, DressScope.class, "inst")).getRevenueInstance(), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (IDressService) C17W8.LIZJ(context, IDressService.class, "dressGlobalService"), (InterfaceC210086172z) C17W8.LIZJ(context, InterfaceC210086172z.class, "hybridService"));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
