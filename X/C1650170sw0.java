package X;

import com.bytedance.android.format.revenue.scope.FormatRevenueGlobalScope;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.livesdk.revenue.message.IRevUplinkClient;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1650170sw0 implements ModuleManifest, ServiceFactory {
    public static final C1650170sw0 LIZIZ = new C1650170sw0();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1485730oem.class, Collections.singleton(C17O1.class), this, 0), new ServiceDescriptor(C1650820sx3.class, Collections.singleton(InterfaceC1648100ssf.class), this, 1), new ServiceDescriptor(C1628230sMc.class, Collections.singleton(InterfaceC1628390sMs.class), this, 2), new ServiceDescriptor(C1634690sX2.class, Collections.singleton(InterfaceC1487320ohL.class), this, 3), new ServiceDescriptor(C1935307bI.class, Collections.singleton(InterfaceC1644080smB.class), this, 4), new ServiceDescriptor(C1644070smA.class, Collections.singleton(InterfaceC1643890sls.class), this, 5)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{FormatRevenueGlobalScope.class, FormatRevenueInstanceScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, FormatRevenueGlobalScope.class)) {
            return Collections.singletonList(this.LIZ[0]);
        }
        if (Intrinsics.areEqual(scopeCls, FormatRevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5]});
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
            return new C1485730oem();
        }
        if (serviceFactoryIndex == 1) {
            return new InterfaceC1648100ssf() { // from class: X.0sx3
                @Override // X.InterfaceC1648100ssf
                public final IRevUplinkClient get() {
                    return null;
                }

                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                }
            };
        }
        if (serviceFactoryIndex == 2) {
            return new C1628230sMc();
        }
        if (serviceFactoryIndex == 3) {
            return new C1634690sX2(((FormatRevenueInstanceScope) C17W8.LIZJ(context, FormatRevenueInstanceScope.class, "instance")).getInstance());
        }
        if (serviceFactoryIndex == 4) {
            return new C1935307bI();
        }
        if (serviceFactoryIndex == 5) {
            return new C1644070smA();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
