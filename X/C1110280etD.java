package X;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.android.ug.legacy.api.desktopguide.SceneStrategyData;
import com.bytedance.android.ug.legacy.api.desktopguide.utils.DesktopGuideMonitorModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0etD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1110280etD implements InterfaceC1110690ets {
    public final /* synthetic */ C1110340etJ LIZ;
    public final /* synthetic */ C1110520etb LIZIZ;
    public final /* synthetic */ C1110350etK LIZJ;
    public final /* synthetic */ AbstractC1110410etQ<C1110340etJ> LIZLLL;

    @Override // X.InterfaceC1110690ets
    public final void LIZIZ() {
        HashMap<String, String> mapLIZLLL;
        SceneStrategyData sceneStrategyData;
        C1110030eso c1110030esoLIZ;
        String strLIZLLL = this.LIZ.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLIZIZ = this.LIZ.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZIZ2 = this.LIZIZ.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        DesktopRequestData desktopRequestData = this.LIZJ.LIZLLL;
        String str2 = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        DesktopRequestData desktopRequestData2 = this.LIZJ.LIZLLL;
        C1110260etB c1110260etB = DesktopAppManager.LJI;
        if (c1110260etB != null && (sceneStrategyData = c1110260etB.LJII) != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null) {
            mapLIZLLL = c1110030esoLIZ.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        C1110230et8 c1110230et8 = new C1110230et8(strLIZLLL, strLIZIZ, strLIZIZ2, str, str2, enterFrom, desktopRequestData2.LIZLLL(mapLIZLLL));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGuideDismiss() called,desktopAppStrategyInfo = ");
        sb.append(c1110230et8);
        ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
        DesktopAppManager.INSTANCE.getClass();
        InterfaceC1110430etS interfaceC1110430etSLJ = DesktopAppManager.LJ();
        if (interfaceC1110430etSLJ != null) {
            interfaceC1110430etSLJ.LJIILLIIL(this.LIZJ, c1110230et8);
        }
    }

    @Override // X.InterfaceC1110690ets
    public final void onGuideShow() {
        HashMap<String, String> mapLIZLLL;
        SceneStrategyData sceneStrategyData;
        C1110030eso c1110030esoLIZ;
        String strLIZLLL = this.LIZ.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLIZIZ = this.LIZ.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZIZ2 = this.LIZIZ.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        DesktopRequestData desktopRequestData = this.LIZJ.LIZLLL;
        String str2 = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        DesktopRequestData desktopRequestData2 = this.LIZJ.LIZLLL;
        C1110260etB c1110260etB = DesktopAppManager.LJI;
        if (c1110260etB != null && (sceneStrategyData = c1110260etB.LJII) != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null) {
            mapLIZLLL = c1110030esoLIZ.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        C1110230et8 c1110230et8 = new C1110230et8(strLIZLLL, strLIZIZ, strLIZIZ2, str, str2, enterFrom, desktopRequestData2.LIZLLL(mapLIZLLL));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGuideShow() called,desktopAppStrategyInfo = ");
        sb.append(c1110230et8);
        ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
        DesktopAppManager.INSTANCE.getClass();
        InterfaceC1110430etS interfaceC1110430etSLJ = DesktopAppManager.LJ();
        if (interfaceC1110430etSLJ != null) {
            interfaceC1110430etSLJ.LJII(this.LIZJ, c1110230et8);
        }
        DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
        DesktopGuideMonitorModel.LIZ.LIZLLL(this.LIZJ.LIZLLL, this.LIZIZ, this.LIZ, null, "real_show_guide", false);
    }

    @Override // X.InterfaceC1110690ets
    public final void onFailed(String errorMsg) {
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGuideFailed() called with: errorCode = ");
        sb.append(-1);
        sb.append(", errorMsg = ");
        sb.append(errorMsg);
        ALog.e("DesktopAppManager", StringBuilderCache.release(sb));
        DesktopGuideMonitorModel desktopGuideMonitorModel = DesktopGuideMonitorModel.LIZ;
        DesktopGuideMonitorModel.LIZ.LIZLLL(this.LIZJ.LIZLLL, this.LIZIZ, this.LIZ, "guide_show_failed", null, true);
        DesktopAppManager.INSTANCE.getClass();
        InterfaceC1110430etS interfaceC1110430etSLJ = DesktopAppManager.LJ();
        if (interfaceC1110430etSLJ != null) {
            interfaceC1110430etSLJ.LIZIZ(this.LIZJ, "install_on_failed");
        }
    }

    @Override // X.InterfaceC1110690ets
    public final void LIZ(String type) {
        boolean zLJFF;
        HashMap<String, String> mapLIZLLL;
        SceneStrategyData sceneStrategyData;
        C1110030eso c1110030esoLIZ;
        Intrinsics.checkNotNullParameter(type, "type");
        DesktopAppManager.INSTANCE.getClass();
        InterfaceC1110450etU interfaceC1110450etULJFF = DesktopAppManager.LJFF();
        boolean zLJFF2 = false;
        if (interfaceC1110450etULJFF != null) {
            zLJFF = interfaceC1110450etULJFF.LJFF(this.LIZJ.LIZLLL, this.LIZ);
        } else {
            zLJFF = false;
        }
        InterfaceC1110450etU interfaceC1110450etULJIIJJI = DesktopAppManager.LJIIJJI(this.LIZJ.LIZLLL.LIZ);
        if (interfaceC1110450etULJIIJJI != null) {
            zLJFF2 = interfaceC1110450etULJIIJJI.LJFF(this.LIZJ.LIZLLL, this.LIZ);
        }
        if (Intrinsics.areEqual(type, "install") && (zLJFF || zLJFF2)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onGuideClick() called onDesktopAppGuideInstallRepeat,globalHasInstalled = ");
            sb.append(zLJFF);
            sb.append(",sceneHasInstalled = ");
            sb.append(zLJFF2);
            ALog.i("DesktopAppManager", StringBuilderCache.release(sb));
            InterfaceC1110430etS interfaceC1110430etSLJ = DesktopAppManager.LJ();
            if (interfaceC1110430etSLJ != null) {
                interfaceC1110430etSLJ.LJIILIIL(this.LIZJ);
                return;
            }
            return;
        }
        String strLIZLLL = this.LIZ.LIZLLL();
        String str = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        String strLIZIZ = this.LIZ.LIZIZ();
        if (strLIZIZ == null) {
            strLIZIZ = "";
        }
        String strLIZIZ2 = this.LIZIZ.LIZIZ();
        if (strLIZIZ2 == null) {
            strLIZIZ2 = "";
        }
        String strLIZJ = this.LIZ.LIZJ();
        if (strLIZJ != null) {
            str = strLIZJ;
        }
        DesktopRequestData desktopRequestData = this.LIZJ.LIZLLL;
        String str2 = desktopRequestData.LIZ;
        String enterFrom = desktopRequestData.getEnterFrom();
        DesktopRequestData desktopRequestData2 = this.LIZJ.LIZLLL;
        C1110260etB c1110260etB = DesktopAppManager.LJI;
        if (c1110260etB != null && (sceneStrategyData = c1110260etB.LJII) != null && (c1110030esoLIZ = sceneStrategyData.LIZ()) != null) {
            mapLIZLLL = c1110030esoLIZ.LIZLLL();
        } else {
            mapLIZLLL = null;
        }
        C1110250etA c1110250etA = new C1110250etA(strLIZLLL, strLIZIZ, type, strLIZIZ2, str, str2, enterFrom, desktopRequestData2.LIZLLL(mapLIZLLL));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onGuideClick() called with: desktopAppGuideClickInfo = ");
        sb2.append(c1110250etA);
        ALog.i("DesktopAppManager", StringBuilderCache.release(sb2));
        InterfaceC1110430etS interfaceC1110430etSLJ2 = DesktopAppManager.LJ();
        if (interfaceC1110430etSLJ2 != null) {
            interfaceC1110430etSLJ2.LJIILJJIL(this.LIZJ, c1110250etA);
        }
        if (Intrinsics.areEqual(type, "install")) {
            TransmitHandler transmitHandler = DesktopAppManager.LJIIJ;
            final C1110350etK c1110350etK = this.LIZJ;
            final C1110520etb c1110520etb = this.LIZIZ;
            final AbstractC1110410etQ<C1110340etJ> abstractC1110410etQ = this.LIZLLL;
            final C1110340etJ c1110340etJ = this.LIZ;
            transmitHandler.post(new Runnable() { // from class: X.0etM
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
                    C1110350etK c1110350etK2 = c1110350etK;
                    String strLIZIZ3 = c1110520etb.LIZIZ();
                    if (strLIZIZ3 == null) {
                        strLIZIZ3 = "";
                    }
                    AbstractC1110410etQ<C1110340etJ> abstractC1110410etQ2 = abstractC1110410etQ;
                    C1110340etJ c1110340etJ2 = c1110340etJ;
                    desktopAppManager.getClass();
                    DesktopAppManager.LJIILJJIL(c1110350etK2, strLIZIZ3, abstractC1110410etQ2, c1110340etJ2);
                }
            });
            return;
        }
        DesktopGuideMonitorModel.LIZ.LIZLLL(this.LIZJ.LIZLLL, this.LIZIZ, this.LIZ, "success", "real_show_guide", true);
    }

    public C1110280etD(C1110350etK c1110350etK, C1110520etb c1110520etb, AbstractC1110410etQ abstractC1110410etQ, C1110340etJ c1110340etJ) {
        this.LIZ = c1110340etJ;
        this.LIZIZ = c1110520etb;
        this.LIZJ = c1110350etK;
        this.LIZLLL = abstractC1110410etQ;
    }
}
