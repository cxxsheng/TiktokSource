package X;

import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.kmp.gamecp.base.GameCpGlobalScope;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1759206nz implements ModuleManifest, ServiceFactory {
    public static final C1759206nz LIZIZ = new C1759206nz();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1759306o0.class, SetsKt__SetsKt.emptySet(), this, 0)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return Collections.singletonList(GameCpGlobalScope.class);
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, GameCpGlobalScope.class)) {
            return Collections.singletonList(this.LIZ[0]);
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
            return new C07VH() { // from class: X.06o0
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
