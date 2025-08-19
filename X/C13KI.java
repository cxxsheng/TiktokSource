package X;

import com.ss.android.ugc.aweme.player.sdk.smart.IProfileSignal;
import com.ss.android.ugc.aweme.player.sdk.smart.PerfLevel;
import com.ss.android.ugc.aweme.video.simplayer.IPowerThermalTransmitter;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayerService;
import com.ss.android.ugc.playerkit.exp.model.CommonCondition;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13KI, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13KI {
    public static final C13MA LIZJ = new C13MA();
    public static C13KI LIZLLL;
    public volatile double LIZ = 1.0d;
    public volatile int LIZIZ = 1;

    public final int LIZ(CommonCondition condition) {
        boolean zLIZ;
        int iLJIIJ;
        Intrinsics.checkNotNullParameter(condition, "condition");
        IProfileSignal.Companion.getClass();
        float deviceScore = C20017513Du.LIZ().getDeviceScore();
        float cpuScore = C20017513Du.LIZ().getCpuScore();
        float gpuScore = C20017513Du.LIZ().getGpuScore();
        float mainProfile = C20017513Du.LIZ().getMainProfile(PerfLevel.INSTANT);
        Float fValueOf = Float.valueOf(deviceScore);
        if (fValueOf.floatValue() >= condition.getMinDeviceScore() && 0 == 0) {
            Float fValueOf2 = Float.valueOf(cpuScore);
            if (fValueOf2.floatValue() < condition.getMinDeviceCpuScore()) {
                fValueOf2.floatValue();
                return 8;
            }
            Float fValueOf3 = Float.valueOf(gpuScore);
            if (fValueOf3.floatValue() < condition.getMinDeviceGpuScore()) {
                fValueOf3.floatValue();
                return 9;
            }
            Float fValueOf4 = Float.valueOf(mainProfile);
            if (fValueOf4.floatValue() < condition.getMinRunTimeScore()) {
                fValueOf4.floatValue();
                return 10;
            }
            ISimPlayerService.Companion companion = ISimPlayerService.Companion;
            IPowerThermalTransmitter powerThermalTransmitter = companion.get().getPowerThermalTransmitter();
            if (powerThermalTransmitter != null) {
                zLIZ = powerThermalTransmitter.LIZ();
            } else {
                zLIZ = false;
            }
            IPowerThermalTransmitter powerThermalTransmitter2 = companion.get().getPowerThermalTransmitter();
            if (powerThermalTransmitter2 != null) {
                powerThermalTransmitter2.LJ();
            }
            IPowerThermalTransmitter powerThermalTransmitter3 = companion.get().getPowerThermalTransmitter();
            int iLIZIZ = -1;
            if (powerThermalTransmitter3 != null) {
                iLJIIJ = powerThermalTransmitter3.LJIIJ();
            } else {
                iLJIIJ = -1;
            }
            IPowerThermalTransmitter powerThermalTransmitter4 = companion.get().getPowerThermalTransmitter();
            if (powerThermalTransmitter4 != null) {
                iLIZIZ = powerThermalTransmitter4.LIZIZ();
            }
            Integer numValueOf = Integer.valueOf(iLJIIJ);
            if (numValueOf.intValue() > condition.getMaxTemperatureStatus()) {
                numValueOf.intValue();
                return 11;
            }
            Integer numValueOf2 = Integer.valueOf(iLIZIZ);
            int iIntValue = numValueOf2.intValue();
            if (!zLIZ && iIntValue > condition.getMaxBatteryTemperature()) {
                numValueOf2.intValue();
                return 13;
            }
            Integer numValueOf3 = Integer.valueOf(iLIZIZ);
            int iIntValue2 = numValueOf3.intValue();
            if (zLIZ && iIntValue2 > condition.getMaxBatteryTemperatureCharging()) {
                numValueOf3.intValue();
                return 14;
            }
            Double dValueOf = Double.valueOf(this.LIZ);
            if (dValueOf.doubleValue() < condition.getMinBattery()) {
                dValueOf.doubleValue();
                if (zLIZ && condition.getConsiderCharging()) {
                    return 100;
                }
                dValueOf.doubleValue();
                return 3;
            }
            return 100;
        }
        fValueOf.floatValue();
        return 7;
    }
}
