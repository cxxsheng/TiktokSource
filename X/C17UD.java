package X;

import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.kmp.gamecp.base.GameCpGlobalScope;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17UD, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17UD implements ModuleManifest, ServiceFactory {
    public static final C17UD LIZIZ = new C17UD();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C17UE.class, Collections.singleton(C17UH.class), this, 0), new ServiceDescriptor(C17UF.class, Collections.singleton(C17UI.class), this, 1), new ServiceDescriptor(C17UG.class, Collections.singleton(C17UJ.class), this, 2)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return Collections.singletonList(GameCpGlobalScope.class);
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, GameCpGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2]});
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
            return new C17UH() { // from class: X.17UE
                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                }
            };
        }
        if (serviceFactoryIndex == 1) {
            return new C17UI() { // from class: X.17UF
                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                }
            };
        }
        if (serviceFactoryIndex == 2) {
            return new C17UJ() { // from class: X.17UG
                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
