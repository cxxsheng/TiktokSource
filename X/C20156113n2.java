package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.13n2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20156113n2 {
    public final List<String> LIZ = C5737025k.LIZ();
    public long LIZIZ = 0;
    public int LIZJ = 0;
    public int LIZLLL = 0;
    public int LJ = 0;
    public int LJFF = 0;
    public int LJI = 0;
    public int LJII = 0;
    public int LJIIIIZZ = 0;
    public int LJIIIZ = 0;
    public int LJIIJ = 0;
    public float LJIIJJI = 0.0f;
    public float LJIIL = 0.0f;
    public float LJIILIIL = 0.0f;
    public float LJIILJJIL = 0.0f;
    public final HashMap<String, Float> LJIILL = new HashMap<>();
    public final HashMap<String, Integer> LJIILLIIL = new HashMap<>();
    public final HashMap<Integer, Integer> LJIIZILJ = new HashMap<>();
    public int LJIJ = 0;
    public int LJIJI = 0;
    public final int[] LJIJJ = {5, 10, 15, 20, 25, 30, 35, 40, 45, 50, 55, 60, 65, 70, 75, 80, 85, 90, 95, 100, 105};
    public final /* synthetic */ C20153113mY LJIJJLI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SessionStatInfo{careScene=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", collectCnt=");
        sb.append(this.LIZJ);
        sb.append(", chargingCnt=");
        sb.append(this.LIZLLL);
        sb.append(", thermalMidCnt=");
        sb.append(this.LJ);
        sb.append(", currentValidCnt=");
        sb.append(this.LJFF);
        sb.append(", startBatteryLevel=");
        sb.append(this.LJI);
        sb.append(", lastStatBatteryLevel=");
        sb.append(this.LJII);
        sb.append(", batteryDecreaseCharging=");
        sb.append(this.LJIIIIZZ);
        sb.append(", batteryIncreaseCharging=");
        sb.append(this.LJIIIZ);
        sb.append(", batteryDecreaseNoCharging=");
        sb.append(this.LJIIJ);
        sb.append(", current=");
        sb.append(this.LJIIJJI);
        sb.append(", batteryTemperature=");
        sb.append(this.LJIIL);
        sb.append(", cpuUsage=");
        sb.append(this.LJIILIIL);
        sb.append(", cpuSpeed=");
        sb.append(this.LJIILJJIL);
        sb.append(", cpuByScene=");
        sb.append(this.LJIILL);
        sb.append(", cpuBySceneCnt=");
        sb.append(this.LJIILLIIL);
        sb.append(", cpuByRangeCnt=");
        sb.append(this.LJIIZILJ);
        sb.append(", brightness=");
        sb.append(this.LJIJ);
        sb.append(", volume=");
        sb.append(this.LJIJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20156113n2(C20153113mY c20153113mY) {
        this.LJIJJLI = c20153113mY;
    }
}
