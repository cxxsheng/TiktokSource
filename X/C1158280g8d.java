package X;

import com.bytedance.ies.xbridge.XBridgeMethod;
import com.bytedance.ies.xbridge.model.context.XContextProviderFactory;
import com.bytedance.ug.sdk.luckycat.api.lynx.ILuckyCatLynxService;
import com.bytedance.ug.sdk.luckycat.container.inject.InjectDataManager;
import com.bytedance.ug.sdk.luckycat.impl.manager.LuckyCatConfigManager;
import com.bytedance.ug.sdk.luckycat.keep.impl.LuckyCatLynxServiceImpl;
import com.bytedance.ug.sdk.luckycat.service.flower.IFlowerService;
import com.bytedance.ug.sdk.luckycat.url_replace.LuckyCatUrlManager;
import com.bytedance.ug.sdk.service.UgServiceMgr;
import com.lynx.tasm.LynxEnv;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0g8d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1158280g8d {
    public static volatile boolean LIZ;
    public static final C1158280g8d LIZIZ = new C1158280g8d();

    @JvmStatic
    public static final void LIZIZ() {
        C1158310g8g c1158310g8g = new C1158310g8g();
        Intrinsics.checkExpressionValueIsNotNull(LuckyCatConfigManager.getInstance(), "LuckyCatConfigManager.getInstance()");
        c1158310g8g.LIZ = r0.getLuckyCatVersionCode();
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        c1158310g8g.LIZIZ = luckyCatConfigManager.getLuckyCatVersionName();
        c1158310g8g.LIZLLL = "8.87.0-rc.5";
        c1158310g8g.LIZJ = 890100;
        LynxEnv lynxEnvInst = LynxEnv.inst();
        Intrinsics.checkExpressionValueIsNotNull(lynxEnvInst, "LynxEnv.inst()");
        c1158310g8g.LJ = lynxEnvInst.getLynxVersion();
        InterfaceC1154330g2G interfaceC1154330g2G = (InterfaceC1154330g2G) UgServiceMgr.get(InterfaceC1154330g2G.class);
        if (interfaceC1154330g2G != null) {
            interfaceC1154330g2G.LJIIIZ(c1158310g8g);
        }
    }

    public final synchronized void LIZ() {
        if (LIZ) {
            return;
        }
        LIZIZ();
        C1158500g8z.c.getClass();
        C1158500g8z.LIZIZ();
        LuckyCatUrlManager.INSTANCE.init();
        UgServiceMgr.set(ILuckyCatLynxService.class, new LuckyCatLynxServiceImpl());
        UgServiceMgr.set(InterfaceC1157170g6q.class, new InjectDataManager());
        C1158260g8b c1158260g8b = new C1158260g8b();
        c1158260g8b.LIZ();
        UgServiceMgr.set(InterfaceC1157240g6x.class, c1158260g8b);
        LuckyCatConfigManager luckyCatConfigManager = LuckyCatConfigManager.getInstance();
        Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager, "LuckyCatConfigManager.getInstance()");
        if (!luckyCatConfigManager.isForbidLoadXBridge()) {
            LuckyCatConfigManager luckyCatConfigManager2 = LuckyCatConfigManager.getInstance();
            Intrinsics.checkExpressionValueIsNotNull(luckyCatConfigManager2, "LuckyCatConfigManager.getInstance()");
            luckyCatConfigManager2.getAppContext();
            C436220Gwr.LIZ.submit(new Runnable() { // from class: X.0g5z
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1160410gC4.LIZJ("PerformanceOptimizer", "optLoadXBridge");
                    List<Class<? extends XBridgeMethod>> listLIZJ = C1155940g4r.LIZJ(false);
                    Class<? extends XBridgeMethod> fetchXBridge = C1156000g4x.b.getFetchXBridge();
                    if (fetchXBridge != null) {
                        listLIZJ.add(fetchXBridge);
                    }
                    IFlowerService iFlowerService = (IFlowerService) UgServiceMgr.get(IFlowerService.class);
                    if (iFlowerService != null) {
                        new XContextProviderFactory();
                        new C1511870pKw();
                        iFlowerService.LJJ();
                    }
                    C1160410gC4.LIZJ("PerformanceOptimizer", "optLoadXBridge finish");
                }
            });
        }
        LIZ = true;
    }
}
