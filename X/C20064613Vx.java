package X;

import android.os.Looper;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.unitm.api.IThermalStatusManager;
import com.bytedance.unitm.api.ThermalStatusConfig;
import com.bytedance.unitm.core.UniteThermal;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.13Vx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20064613Vx {
    public final IThermalStatusManager LIZ;
    public final C13W0 LIZIZ;
    public String LIZJ = "";

    public C20064613Vx(final Looper looper) {
        if (!ABManager.getInstance().getBooleanValue(true, "thermal_logger_enable", 31744, false)) {
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(looper) { // from class: X.13W0
        };
        QmiHandler.setName2(transmitHandler, "ThermalLogger_<init>_mHandler");
        this.LIZIZ = (C13W0) transmitHandler;
        IThermalStatusManager thermalStatusManager = UniteThermal.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getThermalStatusManager();
        this.LIZ = thermalStatusManager;
        if (thermalStatusManager != null) {
            ThermalStatusConfig thermalStatusConfig = new ThermalStatusConfig();
            thermalStatusConfig.enableStatusSourceOem = true;
            thermalStatusManager.updateConfig(thermalStatusConfig);
            thermalStatusManager.addThermalStatusDetailListener(new C20064713Vy(this));
            C20152713mU.LJI().LJIIIIZZ(new InterfaceC20037813Lp() { // from class: X.13W1
                @Override // X.InterfaceC20037813Lp
                public final void LIZJ(String str, String str2) {
                    this.a.LIZJ = str;
                }
            });
        }
    }
}
