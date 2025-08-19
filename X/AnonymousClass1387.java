package X;

import com.bytedance.android.ug.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.playerkit.radar.SimRadar;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.Map;

/* renamed from: X.1387, reason: invalid class name */
/* loaded from: classes36.dex */
public final class AnonymousClass1387 {
    public static void LIZ() {
        if (C138A.LIZJ) {
            return;
        }
        C138A.LIZJ = true;
        SimRadar.keyScan("DASP", "[DASP-SL] DaspSmartPowerStrategyPortraits register", new Object[0]);
        SmartService service = SmartServiceManager.Companion.instance().getService("smart_power_strategy_service");
        if (service != null) {
            service.LIZIZ(new InterfaceC19956812vz() { // from class: X.1388
                @Override // X.InterfaceC19956812vz
                public final void LJIIZILJ(SmartOutputData smartOutputData) {
                    Object obj;
                    Number number;
                    float fFloatValue;
                    Number number2;
                    if (smartOutputData != null && smartOutputData.success()) {
                        Map<String, Object> map = smartOutputData.LIZLLL;
                        Object obj2 = null;
                        if (map != null) {
                            obj = map.get("dasp_battry_score");
                        } else {
                            obj = null;
                        }
                        if (obj instanceof Number) {
                            number = (Number) obj;
                        } else {
                            number = null;
                        }
                        float fFloatValue2 = 1.0f;
                        if (number != null) {
                            fFloatValue = number.floatValue();
                        } else {
                            fFloatValue = 1.0f;
                        }
                        C138A.LIZ = fFloatValue;
                        Map<String, Object> map2 = smartOutputData.LIZLLL;
                        if (map2 != null) {
                            obj2 = map2.get("dasp_cpu_score");
                        }
                        if ((obj2 instanceof Number) && (number2 = (Number) obj2) != null) {
                            fFloatValue2 = number2.floatValue();
                        }
                        C138A.LIZIZ = fFloatValue2;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[DASP-SL] dasp_battry_score: ");
                        sb.append(C138A.LIZ);
                        Log.i("DaspSmartPowerStrategyPortraits", StringBuilderCache.release(sb));
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("[DASP-SL] dasp_cpu_score: ");
                        sb2.append(C138A.LIZIZ);
                        Log.i("DaspSmartPowerStrategyPortraits", StringBuilderCache.release(sb2));
                    }
                }
            });
        }
    }
}
