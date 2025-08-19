package X;

import com.GlobalProxyLancet;
import com.ttnet.org.chromium.base.Reflect;
import com.ttnet.org.chromium.net.TTAppSecurityManager;
import org.chromium.CronetAppProviderManager;

/* renamed from: X.1Hw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377891Hw0 implements TTAppSecurityManager.ITTSystemApiSandbox {
    public static volatile C2377891Hw0 LIZ;

    public static C2377891Hw0 LIZ() {
        if (LIZ == null) {
            synchronized (C2377891Hw0.class) {
                if (LIZ == null) {
                    LIZ = new C2377891Hw0();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ttnet.org.chromium.net.TTAppSecurityManager.ITTSystemApiSandbox
    public final String getNetworkOperator() {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                return (String) Reflect.on(obj).call("getNetworkOperator").get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return "";
    }

    @Override // com.ttnet.org.chromium.net.TTAppSecurityManager.ITTSystemApiSandbox
    public final String getSimOperator() {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                return (String) Reflect.on(obj).call("getSimOperator").get();
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return "";
    }

    @Override // com.ttnet.org.chromium.net.TTAppSecurityManager.ITTSystemApiSandbox
    public final int getWifiFrequency() {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        int iIntValue = 0;
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                iIntValue = ((Integer) Reflect.on(obj).call("getWifiFrequency").get()).intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return iIntValue;
    }

    @Override // com.ttnet.org.chromium.net.TTAppSecurityManager.ITTSystemApiSandbox
    public final int getWifiRssi() {
        CronetAppProviderManager cronetAppProviderManagerInst = CronetAppProviderManager.inst();
        cronetAppProviderManagerInst.getClass();
        int iIntValue = 0;
        try {
            Object obj = cronetAppProviderManagerInst.LIZ;
            if (obj != null) {
                iIntValue = ((Integer) Reflect.on(obj).call("getWifiRssi").get()).intValue();
                return iIntValue;
            }
        } catch (Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
        return iIntValue;
    }
}
