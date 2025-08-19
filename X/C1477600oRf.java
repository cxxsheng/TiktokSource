package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.XplayMonitorSession;
import com.bytedance.android.live.xplay.basic.XplayScope;
import com.bytedance.android.live.xplay.basic.log.XplayLog;
import com.bytedance.android.livehostapi.business.depend.openplatform.IHostOpenPlatformGameService;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477600oRf implements C0PNI {
    public static final C1477600oRf LIZ = new C1477600oRf();
    public static final LinkedHashSet<InterfaceC651700PaX> LIZIZ = new LinkedHashSet<>();
    public static C1477800oRz LIZJ;

    @Override // X.C0PNI
    public final void LIZIZ() {
        IHostOpenPlatformGameService openPlatformGameService;
        IXplayApi xplayApiV2;
        IHostApp iHostAppLJ = C1606010rmm.LIZIZ.LJ();
        if (iHostAppLJ != null && (openPlatformGameService = iHostAppLJ.getOpenPlatformGameService()) != null && (xplayApiV2 = openPlatformGameService.getXplayApiV2()) != null) {
            XplayLog.LIZJ("LiveXplayBasicGlobalService", "preloading Xplay plugin");
            xplayApiV2.initializeAsync(new IXplayApi.IXplayInitCallback() { // from class: X.0oRt
                @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                public final void onSuccess() {
                    XplayLog.LIZJ("LiveXplayBasicGlobalService", "preload success");
                }

                @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayApi.IXplayInitCallback
                public final void onFailure(int i) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("preload failure: ");
                    sb.append(i);
                    XplayLog.LIZIZ("LiveXplayBasicGlobalService", StringBuilderCache.release(sb));
                }
            }, true);
        }
    }

    @Override // X.C0PNI
    public final void LIZJ(C0PN6 extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Set<C0PB3> set = C1477880oS7.LIZ;
        C1477880oS7.LIZ.add(extension);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("add extension: ");
        sb.append(extension);
        XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0PNI
    public final void LJ(String stopReason) {
        Object objLJFF;
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        C1477800oRz c1477800oRz = LIZJ;
        if (c1477800oRz != null) {
            XplayScope xplayScope = c1477800oRz.LIZIZ.LIZIZ;
            if (xplayScope != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(xplayScope, InterfaceC1478140oSX.class);
            } else {
                objLJFF = null;
            }
            InterfaceC1478140oSX interfaceC1478140oSX = (InterfaceC1478140oSX) objLJFF;
            if (interfaceC1478140oSX != null) {
                interfaceC1478140oSX.LIZ(stopReason);
            }
        }
        LIZJ = null;
    }

    @Override // X.C0PNI
    public final void LJFF(C0PN6 extension) {
        Intrinsics.checkNotNullParameter(extension, "extension");
        Set<C0PB3> set = C1477880oS7.LIZ;
        C1477880oS7.LIZ.remove(extension);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("remove extension: ");
        sb.append(extension);
        XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb));
    }

    @Override // X.C0PNI
    public final void LIZ(boolean z) {
        C1477800oRz c1477800oRz;
        Object objLJFF = null;
        if (((Boolean) C0Q6W.O3.getValue(null, C0Q6W.LIZ[479])).booleanValue() && (c1477800oRz = LIZJ) != null) {
            if (z) {
                XplayScope xplayScope = c1477800oRz.LIZIZ.LIZIZ;
                if (xplayScope != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(xplayScope, InterfaceC1477790oRy.class);
                }
                InterfaceC1477790oRy interfaceC1477790oRy = (InterfaceC1477790oRy) objLJFF;
                if (interfaceC1477790oRy != null) {
                    interfaceC1477790oRy.pauseGame();
                    return;
                }
                return;
            }
            XplayScope xplayScope2 = c1477800oRz.LIZIZ.LIZIZ;
            if (xplayScope2 != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(xplayScope2, InterfaceC1477790oRy.class);
            }
            InterfaceC1477790oRy interfaceC1477790oRy2 = (InterfaceC1477790oRy) objLJFF;
            if (interfaceC1477790oRy2 == null) {
                return;
            }
            interfaceC1477790oRy2.resumeGame();
        }
    }

    @Override // X.C0PNI
    public final void LIZLLL(C1477710oRq newEnv, boolean z, boolean z2) {
        InterfaceC651700PaX xplayScope;
        IInteractService iInteractService;
        InterfaceC311640C3j linkMicXplayBasicFullLinkMonitor;
        InterfaceC1466950oAU interfaceC1466950oAU;
        InterfaceC311640C3j linkMicXplayBasicFullLinkMonitor2;
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null && (linkMicXplayBasicFullLinkMonitor2 = iInteractService2.getLinkMicXplayBasicFullLinkMonitor()) != null) {
            C1477650oRk.LIZ(linkMicXplayBasicFullLinkMonitor2, LinkMonitorData.StartXPlayBasic, newEnv.LJFF.LIZ, 0, null, null, Boolean.valueOf(z), null, 92);
        }
        if (LIZJ != null && z2) {
            LJ("start xplay plugin");
        }
        C1477800oRz c1477800oRz = new C1477800oRz(newEnv);
        LIZJ = c1477800oRz;
        C1477630oRi c1477630oRi = c1477800oRz.LIZIZ;
        C1477710oRq xplayNewEnv = c1477800oRz.LIZ;
        c1477630oRi.getClass();
        Intrinsics.checkNotNullParameter(xplayNewEnv, "xplayNewEnv");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xplayInitialize, xplayScope=");
        sb.append(c1477630oRi.LIZIZ);
        XplayLog.LIZJ("XplayInstance", StringBuilderCache.release(sb));
        Object objLJFF = null;
        if (c1477630oRi.LIZIZ == null) {
            ScopeManager.LIZ.getClass();
            XplayScope.__ScopeImpl __scopeimpl = new XplayScope.__ScopeImpl(ScopeManager.LJ);
            __scopeimpl.setNewEnv(xplayNewEnv);
            __scopeimpl.setInstance(c1477630oRi);
            __scopeimpl.__buildScope();
            c1477630oRi.LIZIZ = __scopeimpl;
            C21234017wV.LIZ(__scopeimpl);
            LIZIZ.add(c1477630oRi);
            Set<C0PB3> set = C1477880oS7.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("dispatch instance create: ");
            sb2.append(c1477630oRi);
            XplayLog.LIZ("XplayExtensionManager", StringBuilderCache.release(sb2));
            for (C0PB3 c0pb3 : C1477880oS7.LIZ) {
                if ((c0pb3 instanceof InterfaceC1466950oAU) && (interfaceC1466950oAU = (InterfaceC1466950oAU) c0pb3) != null) {
                    interfaceC1466950oAU.LIZLLL(c1477630oRi);
                }
            }
            XplayScope xplayScope2 = c1477630oRi.LIZIZ;
            if (xplayScope2 != null && (xplayScope = xplayScope2.getInstance()) != null && xplayScope.getService(XplayMonitorSession.class) != null && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicXplayBasicFullLinkMonitor = iInteractService.getLinkMicXplayBasicFullLinkMonitor()) != null) {
                C1477650oRk.LIZ(linkMicXplayBasicFullLinkMonitor, LinkMonitorData.XPlayBasicInstanceCreate, null, 0, null, null, null, null, 126);
            }
        }
        XplayScope xplayScope3 = c1477800oRz.LIZIZ.LIZIZ;
        if (xplayScope3 != null) {
            ScopeManager.LIZ.getClass();
            objLJFF = ScopeManager.LJFF(xplayScope3, InterfaceC1478130oSW.class);
        }
        InterfaceC1478130oSW interfaceC1478130oSW = (InterfaceC1478130oSW) objLJFF;
        if (interfaceC1478130oSW != null) {
            interfaceC1478130oSW.launch();
        }
    }
}
