package X;

import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.multilink.external.api.core.scope.MultiLinkRoomScope;
import com.bytedance.android.live.multilink.external.api.core.service.IMultiLinkExternalService;
import com.bytedance.android.live.multilink.internal.api.core.service.IMultiLinkInternalService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ogx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1487080ogx implements ModuleManifest, ServiceFactory {
    public static final C1487080ogx LIZIZ = new C1487080ogx();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1487120oh1.class, SetsKt__SetsKt.emptySet(), this, 0), new ServiceDescriptor(C1487090ogy.class, Collections.singleton(C0CDL.class), this, 1), new ServiceDescriptor(C313720CBj.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{IMultiLinkInternalService.class, IMultiLinkExternalService.class}), this, 2)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{LiveRoomScope.class, MultiLinkRoomScope.class, RevenueGlobalScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        ServiceDescriptor serviceDescriptor;
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, LiveRoomScope.class)) {
            serviceDescriptor = this.LIZ[0];
        } else if (Intrinsics.areEqual(scopeCls, MultiLinkRoomScope.class)) {
            serviceDescriptor = this.LIZ[1];
        } else {
            if (!Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined Scope ");
                sb.append(scopeCls);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
            serviceDescriptor = this.LIZ[2];
        }
        return Collections.singletonList(serviceDescriptor);
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        if (serviceFactoryIndex == 0) {
            return new C1487120oh1((LiveRoomScope) C17W8.LIZJ(context, LiveRoomScope.class, "instScope"));
        }
        if (serviceFactoryIndex == 1) {
            return new C1487090ogy((MultiLinkRoomScope) C17W8.LIZJ(context, MultiLinkRoomScope.class, "myScope"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (C0C8G) C17W8.LIZJ(context, C0C8G.class, "multiLinkComponentService"));
        }
        if (serviceFactoryIndex == 2) {
            return new C313720CBj();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
