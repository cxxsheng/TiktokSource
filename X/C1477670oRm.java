package X;

import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.live.xplay.basic.XplayMonitorSession;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oRm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477670oRm implements InterfaceC1478140oSX, C07VH {
    public final C1477710oRq a;
    public final InterfaceC651700PaX b;
    public final XplayMonitorSession c;
    public final C1477810oS0 d;
    public boolean e;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1478140oSX
    public final void LIZ(String stopReason) {
        InterfaceC311650C3k linkMicXplayBasicTraceUtils;
        Intrinsics.checkNotNullParameter(stopReason, "stopReason");
        if (!this.e) {
            this.e = true;
            this.d.getClass();
            this.d.getClass();
            this.c.getClass();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager != null) {
                iPerformanceManager.onModuleStop("open_platform_xplay");
            }
            this.b.stop();
            this.e = false;
            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
            if (iInteractService != null && (linkMicXplayBasicTraceUtils = iInteractService.getLinkMicXplayBasicTraceUtils()) != null) {
                boolean z = this.a.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("stopReason: ");
                sb.append(stopReason);
                ((C0C43) linkMicXplayBasicTraceUtils).LIZ(0, "xplayTerminate", StringBuilderCache.release(sb), z);
            }
        }
    }

    public C1477670oRm(C1477710oRq newEnv, InterfaceC651700PaX instance, XplayMonitorSession xplayMonitorSession, C1477810oS0 xplayLogService) {
        Intrinsics.checkNotNullParameter(newEnv, "newEnv");
        Intrinsics.checkNotNullParameter(instance, "instance");
        Intrinsics.checkNotNullParameter(xplayMonitorSession, "xplayMonitorSession");
        Intrinsics.checkNotNullParameter(xplayLogService, "xplayLogService");
        this.a = newEnv;
        this.b = instance;
        this.c = xplayMonitorSession;
        this.d = xplayLogService;
    }
}
