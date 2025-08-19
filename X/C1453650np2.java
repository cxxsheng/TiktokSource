package X;

import com.bytedance.android.live.broadcast.api.scope.BroadcastInteractionScope;
import com.bytedance.android.live.broadcast.api.scope.BroadcastOnlyGlobalScope;
import com.bytedance.android.live.broadcast.live.streampage.scope.BroadcastStreamScope;
import com.bytedance.android.live.broadcast.scope.service.GlobalStartLiveInitService;
import com.bytedance.android.live.broadcast.scope.service.report.AnchorReportInteractionDataService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0np2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1453650np2 implements ModuleManifest, ServiceFactory {
    public static final C1453650np2 LIZIZ = new C1453650np2();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(AnchorReportInteractionDataService.class, Collections.singleton(InterfaceC15853062m.class), this, 0), new ServiceDescriptor(C1454830nqw.class, Collections.singleton(InterfaceC1447900nfl.class), this, 1), new ServiceDescriptor(C1451140nkz.class, Collections.singleton(InterfaceC1450970nki.class), this, 2), new ServiceDescriptor(GlobalStartLiveInitService.class, Collections.singleton(InterfaceC1450020njB.class), this, 3), new ServiceDescriptor(C1453710np8.class, Collections.singleton(InterfaceC672660QJx.class), this, 4), new ServiceDescriptor(C1453100no9.class, SetsKt__SetsKt.emptySet(), this, 5)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{BroadcastInteractionScope.class, BroadcastOnlyGlobalScope.class, BroadcastStreamScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, BroadcastInteractionScope.class)) {
            return Collections.singletonList(this.LIZ[0]);
        }
        if (Intrinsics.areEqual(scopeCls, BroadcastOnlyGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3]});
        }
        if (Intrinsics.areEqual(scopeCls, BroadcastStreamScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[4], serviceDescriptorArr2[5]});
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
            return new AnchorReportInteractionDataService((InterfaceC1449930nj2) C17W8.LIZJ(context, InterfaceC1449930nj2.class, "roomStatusService"));
        }
        if (serviceFactoryIndex == 1) {
            return new C1454830nqw();
        }
        if (serviceFactoryIndex == 2) {
            return new C1451140nkz();
        }
        if (serviceFactoryIndex == 3) {
            return new GlobalStartLiveInitService();
        }
        if (serviceFactoryIndex == 4) {
            return new C1453710np8(((BroadcastStreamScope) C17W8.LIZJ(context, BroadcastStreamScope.class, "streamInstance")).getStreamInstance(), (InterfaceC1449930nj2) C17W8.LIZJ(context, InterfaceC1449930nj2.class, "roomStatusService"), (InterfaceC1454080npj) C17W8.LIZJ(context, InterfaceC1454080npj.class, "streamService"), (InterfaceC1453990npa) C17W8.LIZJ(context, InterfaceC1453990npa.class, "corePushFragmentService"), (InterfaceC1454100npl) C17W8.LIZJ(context, InterfaceC1454100npl.class, "interactionFragment"), (InterfaceC1454090npk) C17W8.LIZJ(context, InterfaceC1454090npk.class, "keyNodeObserver"));
        }
        if (serviceFactoryIndex == 5) {
            final InterfaceC1453140noD streamInstance = ((BroadcastStreamScope) C17W8.LIZJ(context, BroadcastStreamScope.class, "streamInstance")).getStreamInstance();
            return new C07VH(streamInstance) { // from class: X.0no9
                public final InterfaceC1453140noD a;

                @Override // X.C07VH
                public final void onStop() {
                }

                @Override // X.C07VH
                public final void onStart() {
                    Intrinsics.checkNotNull(this.a.getScene().LIZJ(), "null cannot be cast to non-null type com.bytedance.android.live.broadcast.live.streampage.BroadcastStreamInitData");
                    ALogger.i("StreamEnvInitService", "start");
                }

                {
                    Intrinsics.checkNotNullParameter(streamInstance, "streamInstance");
                    this.a = streamInstance;
                    new C0QJO(null);
                }
            };
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined service index ");
        sb.append(serviceFactoryIndex);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }
}
