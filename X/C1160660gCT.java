package X;

import android.hardware.Sensor;
import android.hardware.SensorManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0gCT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1160660gCT {
    public SensorManager LIZ;
    public boolean LIZIZ;
    public volatile int LIZJ;
    public volatile boolean LIZLLL;
    public InterfaceC1160280gBr LJ;
    public InterfaceC1160910gCs LJFF;
    public String LJI = "success";

    public static boolean LIZ(SensorManager sensorManager, C1160610gCO c1160610gCO, Sensor sensor) {
        if (HeliosOptimize.shouldSkip(100700, sensorManager)) {
            return sensorManager.registerListener(c1160610gCO, sensor, 0);
        }
        Object[] objArr = {c1160610gCO, sensor, 0};
        if (HeliosOptimize.shouldSkip(100700, sensorManager, objArr)) {
            return sensorManager.registerListener(c1160610gCO, sensor, 0);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/hardware/SensorEventListener;Landroid/hardware/Sensor;I)Z");
        extraInfo.setHashTokenValue(-809860724);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100700, "android/hardware/SensorManager", "registerListener", sensorManager, objArr, "boolean", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Boolean) resultPreInvoke.getReturnValue()).booleanValue() : sensorManager.registerListener(c1160610gCO, sensor, 0);
    }
}
