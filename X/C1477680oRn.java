package X;

import com.bytedance.android.live.xplay.basic.XplayCoreService;
import com.bytedance.android.live.xplay.basic.XplayMonitorSession;
import com.bytedance.android.live.xplay.basic.XplayScope;
import com.bytedance.android.live.xplay.basic.engine.XplayLaunchService;
import com.bytedance.android.live.xplay.basic.message.XplayBasicMessageService;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477680oRn implements ModuleManifest, ServiceFactory {
    public static final C1477680oRn LIZIZ = new C1477680oRn();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(XplayCoreService.class, Collections.singleton(InterfaceC1477790oRy.class), this, 0), new ServiceDescriptor(XplayMonitorSession.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(C1477780oRx.class, Collections.singleton(InterfaceC647870PMo.class), this, 2), new ServiceDescriptor(XplayLaunchService.class, Collections.singleton(InterfaceC1478130oSW.class), this, 3), new ServiceDescriptor(C1477670oRm.class, Collections.singleton(InterfaceC1478140oSX.class), this, 4), new ServiceDescriptor(C1477810oS0.class, Collections.singleton(InterfaceC1478150oSY.class), this, 5), new ServiceDescriptor(XplayBasicMessageService.class, Collections.singleton(C0PNL.class), this, 6)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return Collections.singletonList(XplayScope.class);
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, XplayScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6]});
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
        switch (serviceFactoryIndex) {
            case 0:
                return new XplayCoreService(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"), (C1477810oS0) C17W8.LIZJ(context, C1477810oS0.class, "xplayLogService"));
            case 1:
                return new XplayMonitorSession(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv());
            case 2:
                return new C1477780oRx((InterfaceC1477790oRy) C17W8.LIZJ(context, InterfaceC1477790oRy.class, "xplayCoreService"));
            case 3:
                return new XplayLaunchService(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv(), (InterfaceC1477790oRy) C17W8.LIZJ(context, InterfaceC1477790oRy.class, "xplayCoreService"), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"));
            case 4:
                XplayScope xplayScope = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new C1477670oRm(xplayScope.getNewEnv(), xplayScope.getInstance(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "xplayMonitorSession"), (C1477810oS0) C17W8.LIZJ(context, C1477810oS0.class, "xplayLogService"));
            case 5:
                return new C1477810oS0(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv());
            case 6:
                return new XplayBasicMessageService((InterfaceC1477790oRy) C17W8.LIZJ(context, InterfaceC1477790oRy.class, "coreService"), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
