package X;

import com.byted.mgl.merge.service.api.liveplayer.IGameLivePlayerDns;
import com.bytedance.minigame.merge.app.miniapp.business.appstatus.contextservice.MiniAppStatusService;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.AppBrandLogger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CAd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2230121CAd {
    public static final C2230141CAf LIZIZ = new C2230141CAf();
    public static volatile C2230121CAd LIZJ;
    public IGameLivePlayerDns LIZ;

    public final void LIZ(C484670Iso appContext, IGameLivePlayerDns dnsOptimizer) {
        C486620Ivx foreBackgroundManager;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(dnsOptimizer, "dnsOptimizer");
        synchronized (this) {
            if (this.LIZ != null) {
                return;
            }
            this.LIZ = dnsOptimizer;
            dnsOptimizer.startOptimize();
            if (ProcessUtils.isBdpProcess() && (foreBackgroundManager = ((MiniAppStatusService) appContext.getService(MiniAppStatusService.class)).getForeBackgroundManager()) != null) {
                foreBackgroundManager.LIZIZ(new InterfaceC486690Iw4() { // from class: X.1CAe
                    @Override // X.InterfaceC486690Iw4
                    public final void onBackground() {
                        IGameLivePlayerDns iGameLivePlayerDns = this.LIZ.LIZ;
                        if (iGameLivePlayerDns != null) {
                            iGameLivePlayerDns.stopOptimize();
                        }
                    }

                    @Override // X.InterfaceC486690Iw4
                    public final void onBackgroundOverLimitTime() {
                        AppBrandLogger.i("LivePlayerDnsManager", "onBackgroundOverLimitTime");
                    }

                    @Override // X.InterfaceC486690Iw4
                    public final void onForeground() {
                        IGameLivePlayerDns iGameLivePlayerDns = this.LIZ.LIZ;
                        if (iGameLivePlayerDns != null) {
                            iGameLivePlayerDns.startOptimize();
                        }
                    }
                });
            }
        }
    }
}
