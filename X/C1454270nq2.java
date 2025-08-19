package X;

import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nq2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1454270nq2 implements ModuleManifest, ServiceFactory {
    public static final C1454270nq2 LIZIZ = new C1454270nq2();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1469180oE5.class, SetsKt__SetsKt.emptySet(), this, 0), new ServiceDescriptor(C1454280nq3.class, SetsKt__SetsKt.emptySet(), this, 1)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return Collections.singletonList(MiniAppChooseScope.class);
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, MiniAppChooseScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1]});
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
            return new C1469180oE5((MiniAppChooseScope) C17W8.LIZJ(context, MiniAppChooseScope.class, "scope"));
        }
        if (serviceFactoryIndex == 1) {
            final MiniAppChooseScope miniAppChooseScope = (MiniAppChooseScope) C17W8.LIZJ(context, MiniAppChooseScope.class, "scope");
            return new C07VH(miniAppChooseScope) { // from class: X.0nq3
                public final MiniAppChooseScope a;
                public final List<InterfaceC1454290nq4> b;

                @Override // X.C07VH
                public final void onStart() {
                }

                @Override // X.C07VH
                public final void onStop() {
                    Iterator it = ((ArrayList) this.b).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1454290nq4) it.next()).onStop();
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(miniAppChooseScope, "scope");
                    this.a = miniAppChooseScope;
                    this.b = new ArrayList();
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
