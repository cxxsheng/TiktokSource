package X;

import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseCommonService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalBaseLoggerService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.impl.ReplayUIStateService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.service.out.ReplayExternalCommonService;
import com.bytedance.android.livesdk.chatroom.vs_base.player.ReplayPlayerServiceImpl;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18418073d implements ModuleManifest, ServiceFactory {
    public static final C18418073d LIZIZ = new C18418073d();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C18479075m.class, SetsKt__SetsKt.emptySet(), this, 0), new ServiceDescriptor(C18424073j.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(C074A.class, SetsKt__SetsKt.emptySet(), this, 2), new ServiceDescriptor(C074V.class, SetsKt__SetsKt.emptySet(), this, 3), new ServiceDescriptor(C1727706iu.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(C18415073a.class, SetsKt__SetsKt.emptySet(), this, 5), new ServiceDescriptor(C18420073f.class, SetsKt__SetsKt.emptySet(), this, 6), new ServiceDescriptor(C18419073e.class, SetsKt__SetsKt.emptySet(), this, 7), new ServiceDescriptor(C18427073m.class, SetsKt__SetsKt.emptySet(), this, 8), new ServiceDescriptor(ReplayExternalCommonService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1753706n6.class, IReplayExternalBaseCommonService.class}), this, 9), new ServiceDescriptor(C18423073i.class, Collections.singleton(InterfaceC18426073l.class), this, 10), new ServiceDescriptor(C18447074g.class, Collections.singleton(C07KR.class), this, 11), new ServiceDescriptor(C1759106ny.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1894107Ng.class, IReplayExternalBaseLoggerService.class}), this, 12), new ServiceDescriptor(AnonymousClass0755.class, SetsKt__SetsKt.emptySet(), this, 13), new ServiceDescriptor(ReplayPlayerServiceImpl.class, Collections.singleton(InterfaceC1669606Yx.class), this, 14), new ServiceDescriptor(C1819006xd.class, Collections.singleton(InterfaceC1819106xe.class), this, 15), new ServiceDescriptor(ReplayUIStateService.class, Collections.singleton(InterfaceC1711406gH.class), this, 16)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{VSApplicationScope.class, ReplayFragmentScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, VSApplicationScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6], serviceDescriptorArr[7], serviceDescriptorArr[8], serviceDescriptorArr[9], serviceDescriptorArr[10], serviceDescriptorArr[11], serviceDescriptorArr[12], serviceDescriptorArr[13], serviceDescriptorArr[14]});
        }
        if (Intrinsics.areEqual(scopeCls, ReplayFragmentScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[15], serviceDescriptorArr2[16]});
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
                return new C18479075m((InterfaceC18480075n) C17W8.LIZJ(context, InterfaceC18480075n.class, "hostAction"));
            case 1:
                return new C18424073j((InterfaceC18425073k) C17W8.LIZJ(context, InterfaceC18425073k.class, "hybridService"));
            case 2:
                return new C074A((C074B) C17W8.LIZJ(context, C074B.class, "replayImageService"));
            case 3:
                return new C074V((C074W) C17W8.LIZJ(context, C074W.class, "monitorService"));
            case 4:
                return new C1727706iu((InterfaceC1727606it) C17W8.LIZJ(context, InterfaceC1727606it.class, "networkService"));
            case 5:
                return new C18415073a((InterfaceC18417073c) C17W8.LIZJ(context, InterfaceC18417073c.class, "replayPermissionService"));
            case 6:
                return new C18420073f((InterfaceC18422073h) C17W8.LIZJ(context, InterfaceC18422073h.class, "replayRoomService"));
            case 7:
                return new C18419073e((InterfaceC18421073g) C17W8.LIZJ(context, InterfaceC18421073g.class, "liveTraceService"));
            case 8:
                return new C18427073m((InterfaceC18428073n) C17W8.LIZJ(context, InterfaceC18428073n.class, "userService"));
            case 9:
                return new ReplayExternalCommonService();
            case 10:
                return new C18423073i();
            case 11:
                return new C18447074g();
            case 12:
                return new C1759106ny();
            case 13:
                return new AnonymousClass0755((AnonymousClass0756) C17W8.LIZJ(context, AnonymousClass0756.class, "hostMessage"));
            case 14:
                return new ReplayPlayerServiceImpl();
            case 15:
                return new C1819006xd();
            case 16:
                return new ReplayUIStateService();
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
