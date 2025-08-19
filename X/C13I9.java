package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.power.powersave.PowerSavingMode;
import com.ss.ugc.clientai.core.api.SmartOutputData;
import com.ss.ugc.clientai.core.api.SmartService;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.13I9, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13I9 {
    public static C13I9 LIZJ;
    public static boolean LIZLLL;
    public final boolean LIZ;
    public C1757570vjE LIZIZ;

    public static C13I9 LIZIZ() {
        if (LIZJ == null) {
            synchronized (PowerSavingMode.class) {
                if (LIZJ == null) {
                    LIZJ = new C13I9();
                }
            }
        }
        return LIZJ;
    }

    public C13I9() {
        if (C13LX.LJIIZILJ == -1) {
            C13LX.LJIIZILJ = ABManager.getInstance().getIntValue(true, "ai_power_mode_enable", 31744, 0);
        }
        this.LIZ = C13LX.LJIIZILJ == 1;
        this.LIZIZ = null;
    }

    public final void LIZ() {
        if (LIZLLL) {
            return;
        }
        LIZLLL = true;
        if (this.LIZ) {
            if (this.LIZIZ == null) {
                if (C13LX.LJ == null && C13LY.LJ()) {
                    C13LY.LIZIZ();
                    C13LX.LJ = C13LY.LIZIZ.get("ai_power_save_degrade_config");
                }
                this.LIZIZ = new C1757570vjE(7, C13LX.LJ);
            }
            List<C13LZ> list = this.LIZIZ.LIZJ;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    C13LZ c13lz = (C13LZ) it.next();
                    if ((c13lz.LJ & 32) > 0) {
                        C20014313Co c20014313CoLIZ = C20014313Co.LIZ();
                        String str = c13lz.LIZIZ;
                        synchronized (c20014313CoLIZ.LIZ) {
                            c20014313CoLIZ.LIZ.put(str, Float.valueOf(1.0f));
                        }
                    }
                }
                this.LIZIZ.LIZ(true);
            }
            final C20014313Co c20014313CoLIZ2 = C20014313Co.LIZ();
            c20014313CoLIZ2.getClass();
            if (!C20014313Co.LIZJ) {
                C20014313Co.LIZJ = true;
                SmartService service = SmartServiceManager.LIZJ().getService("smart_power_strategy_service");
                if (service != null) {
                    service.LIZIZ(new InterfaceC19956812vz() { // from class: X.13Cn
                        @Override // X.InterfaceC19956812vz
                        public final void LJIIZILJ(SmartOutputData smartOutputData) {
                            if (smartOutputData != null && smartOutputData.success() && smartOutputData.LIZLLL != null) {
                                synchronized (c20014313CoLIZ2.LIZ) {
                                    for (Map.Entry<String, Float> entry : c20014313CoLIZ2.LIZ.entrySet()) {
                                        try {
                                            Float fValueOf = Float.valueOf(1.0f);
                                            Object extData = smartOutputData.getExtData(entry.getKey());
                                            if (extData != null) {
                                                if (extData instanceof Double) {
                                                    fValueOf = Float.valueOf(((Double) extData).floatValue());
                                                } else if (extData instanceof Float) {
                                                    fValueOf = (Float) extData;
                                                } else if (extData instanceof Integer) {
                                                    fValueOf = Float.valueOf(((Integer) extData).floatValue());
                                                }
                                            }
                                            entry.setValue(fValueOf);
                                        } catch (Exception e) {
                                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.pow4.PowerAiInterest$1", "onResultChanged", "java/lang/Exception", ProfileManager.VERSION);
                                        }
                                    }
                                    C1757560vjD.LIZ().LIZLLL(32);
                                }
                            }
                        }
                    });
                }
            }
        }
    }
}
