package X;

import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.kmp.gamecp.base.GameCpGlobalScope;
import com.bytedance.kmp.gamecp.live.api.GameCpInstanceScope;
import com.bytedance.kmp.gamecp.live.api.instantplay.TeamPlayScope;
import com.bytedance.kmp.gamecp.live.impl.teamplay.TeamPlayMessageService;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17V8, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17V8 implements ModuleManifest, ServiceFactory {
    public static final C17V8 LIZIZ = new C17V8();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C12JV.class, Collections.singleton(InterfaceC19599011fN.class), this, 0), new ServiceDescriptor(C17VK.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(TeamPlayMessageService.class, Collections.singleton(C17VH.class), this, 2), new ServiceDescriptor(C17VA.class, Collections.singleton(C17VC.class), this, 3), new ServiceDescriptor(C17V9.class, Collections.singleton(C17PZ.class), this, 4)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{GameCpGlobalScope.class, GameCpInstanceScope.class, TeamPlayScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        ServiceDescriptor serviceDescriptor;
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, GameCpGlobalScope.class)) {
            serviceDescriptor = this.LIZ[0];
        } else {
            if (!Intrinsics.areEqual(scopeCls, GameCpInstanceScope.class)) {
                if (Intrinsics.areEqual(scopeCls, TeamPlayScope.class)) {
                    ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4]});
                }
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
            return new C12JV();
        }
        if (serviceFactoryIndex == 1) {
            final GameCpInstanceScope gameCpInstanceScope = (GameCpInstanceScope) C17W8.LIZJ(context, GameCpInstanceScope.class, "scope");
            return new C07VH(gameCpInstanceScope) { // from class: X.17VK
                public final GameCpInstanceScope a;

                @Override // X.C07VH
                public final void onStop() {
                }

                @Override // X.C07VH
                public final void onStart() {
                    C17VL c17vl = C17VN.LIZ;
                    InterfaceC912890Zkq interfaceC912890Zkq = C17VL.LJ;
                    if (interfaceC912890Zkq == null) {
                        c17vl.getClass();
                        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                        ScopeManager.LIZ.getClass();
                        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC912890Zkq.class);
                        if (objLJFF != null) {
                            interfaceC912890Zkq = (InterfaceC912890Zkq) objLJFF;
                            C17VL.LJ = interfaceC912890Zkq;
                        } else {
                            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.settings.api.IUltraSettingsService");
                        }
                    }
                    if (((Boolean) interfaceC912890Zkq.LIZ(c17vl.LIZ, c17vl.LIZIZ, c17vl.LIZLLL, c17vl.LIZJ)).booleanValue()) {
                        TeamPlayScope.__ScopeImpl __scopeimpl = new TeamPlayScope.__ScopeImpl(this.a);
                        __scopeimpl.__buildScope();
                        C21234017wV.LIZ(__scopeimpl);
                    }
                }

                {
                    Intrinsics.checkNotNullParameter(gameCpInstanceScope, "scope");
                    this.a = gameCpInstanceScope;
                }
            };
        }
        if (serviceFactoryIndex == 2) {
            return new TeamPlayMessageService((C17VC) C17W8.LIZJ(context, C17VC.class, "repository"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "commonMessageService"));
        }
        if (serviceFactoryIndex == 3) {
            return new C17VA((GameCpInstanceScope) C17W8.LIZJ(context, GameCpInstanceScope.class, "scope"), ((GameCpInstanceScope) C17W8.LIZJ(context, TeamPlayScope.class, "inst")).getGameCpInstance());
        }
        if (serviceFactoryIndex == 4) {
            return new C17V9((C17VC) C17W8.LIZJ(context, C17VC.class, "dataRepository"));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
