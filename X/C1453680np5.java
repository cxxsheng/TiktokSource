package X;

import com.bytedance.android.live.broadcast.api.scope.BroadcastGlobalScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0np5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453680np5 implements ModuleManifest, ServiceFactory {
    public static final C1453680np5 LIZIZ = new C1453680np5();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1455300nrh.class, Collections.singleton(C0QCN.class), this, 0), new ServiceDescriptor(C1445450nbo.class, Collections.singleton(InterfaceC1409230mfO.class), this, 1), new ServiceDescriptor(C1435440nLf.class, Collections.singleton(InterfaceC638660Oub.class), this, 2), new ServiceDescriptor(C1748706mI.class, Collections.singleton(InterfaceC1430650nDw.class), this, 3), new ServiceDescriptor(C1455310nri.class, Collections.singleton(InterfaceC1095000eUZ.class), this, 4)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return Collections.singletonList(BroadcastGlobalScope.class);
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, BroadcastGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4]});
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
            return new C1455300nrh((InterfaceC638660Oub) C17W8.LIZJ(context, InterfaceC638660Oub.class, "commerceEffectService"));
        }
        if (serviceFactoryIndex == 1) {
            return new C1445450nbo();
        }
        if (serviceFactoryIndex == 2) {
            return new C1435440nLf();
        }
        if (serviceFactoryIndex == 3) {
            return new C1748706mI();
        }
        if (serviceFactoryIndex == 4) {
            return new C1455310nri();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
