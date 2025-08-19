package X;

import android.util.AndroidRuntimeException;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.lynx.hybrid.HybridEnvironment;
import com.bytedance.lynx.hybrid.base.BaseInfoConfig;
import com.bytedance.lynx.hybrid.service.IResourceService;
import com.bytedance.lynx.hybrid.service.impl.HybridService;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0qee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562530qee {
    public static C1562870qfC LIZ;
    public static final C1562530qee LIZLLL = new C1562530qee();
    public static final AtomicBoolean LIZIZ = new AtomicBoolean(false);
    public static final AtomicBoolean LIZJ = new AtomicBoolean(false);

    public final synchronized void LIZIZ() {
        if (!LIZIZ.compareAndSet(false, true)) {
        }
    }

    public final synchronized void LIZ() {
        C0NEI c0nei;
        BaseInfoConfig baseInfoConfig;
        InterfaceC1562250qeC interfaceC1562250qeC;
        InterfaceC1563530qgG interfaceC1563530qgG;
        if (!LIZJ.compareAndSet(false, true)) {
            C1562430qeU.LIZIZ(null, null);
            return;
        }
        C1562870qfC c1562870qfC = LIZ;
        if (c1562870qfC != null && (interfaceC1563530qgG = c1562870qfC.LJFF) != null) {
            HybridService.LIZJ.getClass();
            C1563860qgn.LIZIZ().LIZ("hybridkit_default_bid", InterfaceC1563480qgB.class, new C1563210qfk(interfaceC1563530qgG));
        }
        C1562870qfC c1562870qfC2 = LIZ;
        if (c1562870qfC2 != null && (interfaceC1562250qeC = c1562870qfC2.LIZLLL) != null) {
            if (interfaceC1562250qeC instanceof C1562160qe3) {
                HybridService.LIZJ.getClass();
                HybridService hybridServiceLIZIZ = C1563860qgn.LIZIZ();
                HybridEnvironment.LJI.getClass();
                C1562410qeS c1562410qeS = new C1562410qeS(C1562830qf8.LIZ().LIZ());
                c1562410qeS.init(interfaceC1562250qeC);
                hybridServiceLIZIZ.LIZ("hybridkit_default_bid", IResourceService.class, c1562410qeS);
            } else if (interfaceC1562250qeC instanceof C1562090qdw) {
                HybridService.LIZJ.getClass();
                HybridService hybridServiceLIZIZ2 = C1563860qgn.LIZIZ();
                HybridEnvironment.LJI.getClass();
                hybridServiceLIZIZ2.LIZ("hybridkit_default_bid", C1562180qe5.class, new C1562180qe5(C1562830qf8.LIZ().LIZ(), (C1562090qdw) interfaceC1562250qeC));
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(new AndroidRuntimeException("Hybrid Not Work Because Of ResourceConfig invalid."));
            }
        }
        C1562870qfC c1562870qfC3 = LIZ;
        if (c1562870qfC3 != null && c1562870qfC3.LIZIZ != null) {
            HybridMultiMonitor hybridMultiMonitor = HybridMultiMonitor.getInstance();
            HybridEnvironment.LJI.getClass();
            hybridMultiMonitor.init(C1562830qf8.LIZ().LIZ());
            HybridSettingInitConfig.Builder builder = new HybridSettingInitConfig.Builder();
            builder.setHost("https://mon.zijieapi.com");
            C1562870qfC c1562870qfC4 = LIZ;
            if (c1562870qfC4 != null && (baseInfoConfig = c1562870qfC4.LIZ) != null) {
                builder.setChannel((String) baseInfoConfig.get((Object) "channel"));
                builder.setAid(baseInfoConfig.getAppId());
                builder.setDeviceId(baseInfoConfig.getDid());
                builder.setVersionCode((String) baseInfoConfig.get((Object) "appVersion"));
                builder.setUpdateVersionCode((String) baseInfoConfig.get((Object) "updateVersionCode"));
                builder.setRegion(baseInfoConfig.getRegion());
                builder.setLanguage((String) baseInfoConfig.get((Object) "language"));
                builder.LJIIIZ = null;
            }
            HybridMultiMonitor.getInstance().setConfig(builder.build());
        }
        C1562870qfC c1562870qfC5 = LIZ;
        if (c1562870qfC5 != null && (c0nei = c1562870qfC5.LJI) != null) {
            InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
            C595820NIj.LIZ = c0nei.LIZ;
        }
    }
}
