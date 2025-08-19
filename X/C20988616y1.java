package X;

import com.bytedance.android.live.layer.api.ILiveRevLinkLayerService;
import com.bytedance.android.live.layer.livelink.LiveRevLinkLayerService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16y1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20988616y1 implements ModuleManifest, ServiceFactory {
    public static final C20988616y1 LIZIZ = new C20988616y1();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(LiveRevLinkLayerService.class, Collections.singleton(ILiveRevLinkLayerService.class), this, 0), new ServiceDescriptor(C20952716sE.class, Collections.singleton(InterfaceC20900816jr.class), this, 1)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{RevenueGlobalScope.class, RevenueInstanceScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        ServiceDescriptor serviceDescriptor;
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            serviceDescriptor = this.LIZ[0];
        } else {
            if (!Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined Scope ");
                sb.append(scopeCls);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            serviceDescriptor = this.LIZ[1];
        }
        return Collections.singletonList(serviceDescriptor);
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        if (serviceFactoryIndex == 0) {
            return new LiveRevLinkLayerService();
        }
        if (serviceFactoryIndex == 1) {
            return new C20952716sE();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
