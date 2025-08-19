package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.IXplayMainService;
import com.bytedance.android.live.broadcastgame.xplay.XplayControlService;
import com.bytedance.android.live.broadcastgame.xplay.XplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayMainService;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.live.broadcastgame.xplay.XplayPanelService;
import com.bytedance.android.live.broadcastgame.xplay.XplayScope;
import com.bytedance.android.live.broadcastgame.xplay.floatwindow.XplayFloatWindowService;
import com.bytedance.android.live.broadcastgame.xplay.littlewindow.XplayLittleWindowService;
import com.bytedance.android.live.broadcastgame.xplay.servermergecast.XplayRTCManager;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.IXplayGameCastService;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplayGameCastAbility;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplayGameCastService;
import com.bytedance.android.live.broadcastgame.xplay.singlecast.XplaySingleCastScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467030oAc implements ModuleManifest, ServiceFactory {
    public static final C1467030oAc LIZIZ = new C1467030oAc();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(XplayControlService.class, Collections.singleton(InterfaceC1466500o9l.class), this, 0), new ServiceDescriptor(XplayCoreService.class, Collections.singleton(IXplayCoreService.class), this, 1), new ServiceDescriptor(C1464420o6P.class, Collections.singleton(InterfaceC1464430o6Q.class), this, 2), new ServiceDescriptor(XplayMainService.class, Collections.singleton(IXplayMainService.class), this, 3), new ServiceDescriptor(XplayMonitorSession.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(XplayPanelService.class, Collections.singleton(InterfaceC1467090oAi.class), this, 5), new ServiceDescriptor(C914570ZnY.class, Collections.singleton(InterfaceC914590Zna.class), this, 6), new ServiceDescriptor(C1462000o2V.class, Collections.singleton(InterfaceC1461990o2U.class), this, 7), new ServiceDescriptor(C1461970o2S.class, Collections.singleton(InterfaceC1467050oAe.class), this, 8), new ServiceDescriptor(C1467040oAd.class, Collections.singleton(InterfaceC644810PAu.class), this, 9), new ServiceDescriptor(C1464440o6R.class, Collections.singleton(InterfaceC1467010oAa.class), this, 10), new ServiceDescriptor(C1465390o7y.class, Collections.singleton(InterfaceC1467020oAb.class), this, 11), new ServiceDescriptor(XplayFloatWindowService.class, SetsKt__SetsKt.emptySet(), this, 12), new ServiceDescriptor(C639300Ovd.class, Collections.singleton(InterfaceC1467450oBI.class), this, 13), new ServiceDescriptor(XplayLittleWindowService.class, Collections.singleton(InterfaceC639360Ovj.class), this, 14), new ServiceDescriptor(C1477550oRa.class, Collections.singleton(InterfaceC1467410oBE.class), this, 15), new ServiceDescriptor(C639330Ovg.class, Collections.singleton(InterfaceC639380Ovl.class), this, 16), new ServiceDescriptor(XplayRTCManager.class, Collections.singleton(C0PA0.class), this, 17), new ServiceDescriptor(XplayGameCastAbility.class, SetsKt__SetsKt.emptySet(), this, 18), new ServiceDescriptor(XplayGameCastService.class, Collections.singleton(IXplayGameCastService.class), this, 19)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{XplayScope.class, XplaySingleCastScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, XplayScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6], serviceDescriptorArr[7], serviceDescriptorArr[8], serviceDescriptorArr[9], serviceDescriptorArr[10], serviceDescriptorArr[11], serviceDescriptorArr[12], serviceDescriptorArr[13], serviceDescriptorArr[14], serviceDescriptorArr[15]});
        }
        if (Intrinsics.areEqual(scopeCls, XplaySingleCastScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19]});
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
                return new XplayControlService(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv(), (C1465390o7y) C17W8.LIZJ(context, C1465390o7y.class, "xplayTerminateService"));
            case 1:
                XplayScope xplayScope = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new XplayCoreService(xplayScope.getNewEnv(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"), (C1464420o6P) C17W8.LIZJ(context, C1464420o6P.class, "xplayLogService"), xplayScope.getXplayInternalContext(), (C1465390o7y) C17W8.LIZJ(context, C1465390o7y.class, "xplayTerminateService"), (C1477550oRa) C17W8.LIZJ(context, C1477550oRa.class, "xplayMessageService"));
            case 2:
                return new C1464420o6P(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv());
            case 3:
                XplayScope xplayScope2 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new XplayMainService((XplayScope) C17W8.LIZJ(context, XplayScope.class, "xplayScope"), xplayScope2.getNewEnv(), (InterfaceC1467090oAi) C17W8.LIZJ(context, InterfaceC1467090oAi.class, "xplayPanelService"), xplayScope2.getXplayInternalContext(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"));
            case 4:
                return new XplayMonitorSession(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv());
            case 5:
                XplayScope xplayScope3 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new XplayPanelService(xplayScope3.getNewEnv(), xplayScope3.getXplayInternalContext(), (IXplayCoreService) C17W8.LIZJ(context, IXplayCoreService.class, "xplayCoreService"), (InterfaceC1467050oAe) C17W8.LIZJ(context, InterfaceC1467050oAe.class, "interactPlayContainerService"), (C1464420o6P) C17W8.LIZJ(context, C1464420o6P.class, "xplayLogService"), (C1465390o7y) C17W8.LIZJ(context, C1465390o7y.class, "xplayTerminateService"), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "xplayMonitorSession"));
            case 6:
                return new C914570ZnY((C1477550oRa) C17W8.LIZJ(context, C1477550oRa.class, "xplayMessageService"));
            case 7:
                XplayScope xplayScope4 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new C1462000o2V(xplayScope4.getNewEnv(), xplayScope4.getXplayInternalContext());
            case 8:
                XplayScope xplayScope5 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new C1461970o2S(xplayScope5.getNewEnv(), (InterfaceC1461990o2U) C17W8.LIZJ(context, InterfaceC1461990o2U.class, "xplayToolbarService"), xplayScope5.getXplayInternalContext(), (C1464420o6P) C17W8.LIZJ(context, C1464420o6P.class, "xplayLogService"));
            case 9:
                return new C1467040oAd((InterfaceC1467050oAe) C17W8.LIZJ(context, InterfaceC1467050oAe.class, "containerImpl"), (IXplayCoreService) C17W8.LIZJ(context, IXplayCoreService.class, "xplayCoreService"), (InterfaceC639360Ovj) C17W8.LIZJ(context, InterfaceC639360Ovj.class, "littleWindowService"), ((XplayScope) C17W8.LIZJ(context, XplayScope.class, "xplayInternalContext")).getXplayInternalContext(), (InterfaceC1467410oBE) C17W8.LIZJ(context, InterfaceC1467410oBE.class, "xplayMessageService"));
            case 10:
                XplayScope xplayScope6 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new C1464440o6R(xplayScope6.getNewEnv(), xplayScope6.getXplayInternalContext(), (XplayMainService) C17W8.LIZJ(context, XplayMainService.class, "xplayMainService"), (XplayLittleWindowService) C17W8.LIZJ(context, XplayLittleWindowService.class, "xplayLittleWindowService"), (C1461970o2S) C17W8.LIZJ(context, C1461970o2S.class, "xplayContainerService"));
            case 11:
                XplayScope xplayScope7 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new C1465390o7y(xplayScope7.getNewEnv(), xplayScope7.getXplayInternalContext(), xplayScope7.getInstance(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "xplayMonitorSession"), (C1464420o6P) C17W8.LIZJ(context, C1464420o6P.class, "xplayLogService"));
            case 12:
                XplayScope xplayScope8 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "env");
                return new XplayFloatWindowService(xplayScope8.getNewEnv(), (InterfaceC1467050oAe) C17W8.LIZJ(context, InterfaceC1467050oAe.class, "xplayContainerService"), (InterfaceC639360Ovj) C17W8.LIZJ(context, InterfaceC639360Ovj.class, "xplayLittleWindowService"), xplayScope8.getXplayInternalContext());
            case 13:
                return new C639300Ovd();
            case 14:
                XplayScope xplayScope9 = (XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv");
                return new XplayLittleWindowService(xplayScope9.getNewEnv(), xplayScope9.getXplayInternalContext(), xplayScope9.getInstance(), (C1464420o6P) C17W8.LIZJ(context, C1464420o6P.class, "xplayLogService"), (InterfaceC1467450oBI) C17W8.LIZJ(context, InterfaceC1467450oBI.class, "xplayCaptureService"), (InterfaceC1467050oAe) C17W8.LIZJ(context, InterfaceC1467050oAe.class, "xplayContainerService"));
            case 15:
                return new C1477550oRa(((XplayScope) C17W8.LIZJ(context, XplayScope.class, "newEnv")).getNewEnv(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"));
            case 16:
                return new C639330Ovg((InterfaceC639360Ovj) C17W8.LIZJ(context, InterfaceC639360Ovj.class, "littleWindowService"));
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new XplayRTCManager(((XplayScope) C17W8.LIZJ(context, XplaySingleCastScope.class, "newEnv")).getNewEnv(), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"), (InterfaceC639360Ovj) C17W8.LIZJ(context, InterfaceC639360Ovj.class, "littleWindowService"), (InterfaceC639380Ovl) C17W8.LIZJ(context, InterfaceC639380Ovl.class, "xplayLittleWindowCastManager"));
            case 18:
                return new XplayGameCastAbility(((XplayScope) C17W8.LIZJ(context, XplaySingleCastScope.class, "newEnv")).getNewEnv(), (IXplayCoreService) C17W8.LIZJ(context, IXplayCoreService.class, "xplayCoreService"), (InterfaceC1467090oAi) C17W8.LIZJ(context, InterfaceC1467090oAi.class, "xplayPanelService"), (IXplayGameCastService) C17W8.LIZJ(context, IXplayGameCastService.class, "xplayGameCastService"), (InterfaceC1467020oAb) C17W8.LIZJ(context, InterfaceC1467020oAb.class, "xplayTerminateService"), (XplayRTCManager) C17W8.LIZJ(context, XplayRTCManager.class, "xplayRTCManager"), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"));
            case 19:
                return new XplayGameCastService(((XplayScope) C17W8.LIZJ(context, XplaySingleCastScope.class, "newEnv")).getNewEnv(), (IXplayCoreService) C17W8.LIZJ(context, IXplayCoreService.class, "xplayCoreService"), (C1465390o7y) C17W8.LIZJ(context, C1465390o7y.class, "xplayTerminateService"), (XplayMonitorSession) C17W8.LIZJ(context, XplayMonitorSession.class, "monitorSession"), (InterfaceC639360Ovj) C17W8.LIZJ(context, InterfaceC639360Ovj.class, "littleWindowService"), (InterfaceC639380Ovl) C17W8.LIZJ(context, InterfaceC639380Ovl.class, "xplayLittleWindowCastManager"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
