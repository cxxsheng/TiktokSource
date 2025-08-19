package X;

import android.os.Process;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdkapi.performance.IPowerPerfManager;
import com.bytedance.common.jato.Jato;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14CX, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14CX implements IPowerPerfManager {
    public C1281950jM6 c;
    public final Boolean a = new SSettingKey<Boolean>() { // from class: X.0Oos
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public final Boolean b = new SSettingKey<Boolean>() { // from class: X.0Oog
        {
            Boolean bool = Boolean.TRUE;
        }
    }.getValue();
    public int d = -1;
    public int e = -1;

    @Override // com.bytedance.android.livesdkapi.performance.IPowerPerfManager
    public final void doJatoBigCore() {
        if (this.b.booleanValue()) {
            Jato.bindBigCore();
        }
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPowerPerfManager
    public final void doJatoRestCore() {
        if (this.b.booleanValue()) {
            Jato.resetCoreBind();
        }
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPowerPerfManager
    public final void threadPerfStart() {
        if (!this.a.booleanValue()) {
            return;
        }
        C1281950jM6 c1281950jM6 = this.c;
        if (c1281950jM6 == null) {
            C1281970jM8 c1281970jM8 = new C1281970jM8();
            c1281970jM8.LIZJ = true;
            c1281970jM8.LJFF = true;
            C1281950jM6 c1281950jM6LIZIZ = C1282060jMH.LIZIZ(C442650HHg.LIZ(), c1281970jM8);
            this.c = c1281950jM6LIZIZ;
            if (c1281950jM6LIZIZ != null) {
                c1281950jM6LIZIZ.start();
                return;
            }
            return;
        }
        Intrinsics.checkNotNull(c1281950jM6);
        c1281950jM6.LJIIJJI();
    }

    @Override // com.bytedance.android.livesdkapi.performance.IPowerPerfManager
    public final void doJatoBoostCpu(long j) {
        if (this.b.booleanValue()) {
            Jato.tryCpuBoost(j);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdkapi.performance.IPowerPerfManager
    public final HashMap<String, Double> threadPerfStop(HashMap<String, Integer> config) {
        C1281950jM6 c1281950jM6;
        boolean z;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(config, "config");
        if (!this.a.booleanValue() || (c1281950jM6 = this.c) == null) {
            return null;
        }
        try {
            Intrinsics.checkNotNull(c1281950jM6);
            c1281950jM6.LJIIJJI();
            z = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.pe.PowerPerfManager", "threadPerfStop", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            z = false;
        }
        if (!z) {
            return null;
        }
        if (this.d < 0) {
            this.d = Process.myPid();
        }
        if (this.e < 0 && TTLiveSDKContext.getHostService() != null) {
            this.e = ((C1486070ofK) TTLiveSDKContext.getHostService()).LJFF().getRenderThreadId();
        }
        int i = this.d;
        if (i > 0) {
            config.put("main_cpu_rate", Integer.valueOf(i));
        }
        int i2 = this.e;
        if (i2 > 0) {
            config.put("render_cpu_rate", Integer.valueOf(i2));
        }
        HashMap<String, Double> map = new HashMap<>();
        Set<String> setKeySet = config.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "<get-keys>(...)");
        for (Object obj : setKeySet) {
            ALogger.e("wujl", "id:" + config.get(obj));
            Integer num = config.get(obj);
            if (num != null) {
                numValueOf = Integer.valueOf(num.intValue());
            } else {
                numValueOf = null;
            }
            if (numValueOf != null) {
                C1281950jM6 c1281950jM62 = this.c;
                Intrinsics.checkNotNull(c1281950jM62);
                double dLJIJI = c1281950jM62.LJIJI(numValueOf.intValue());
                ALogger.e("wujl", "cpuUsage:" + dLJIJI);
                map.put(obj, Double.valueOf(dLJIJI));
            }
        }
        return map;
    }
}
