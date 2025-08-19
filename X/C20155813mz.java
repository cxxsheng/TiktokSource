package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;

/* renamed from: X.13mz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20155813mz {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public float LIZLLL;
    public float LJ;
    public int LJFF;
    public double LJII;
    public double LJIIIIZZ;
    public int LJI = -1;
    public int LJIIIZ = -1;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;
    public int LJIIL = -1;
    public int LJIILIIL = -1;
    public int LJIILJJIL = -1;
    public String LJIILL = "";
    public float LJIILLIIL = -1.0f;
    public String LJIIZILJ = "";
    public long LJIJ = -1;
    public double LJIJI = -1.0d;
    public double LJIJJ = -1.0d;
    public double LJIJJLI = -1.0d;
    public double LJIL = -1.0d;
    public double LJJ = -1.0d;
    public double LJJI = -1.0d;
    public double LJJIFFI = -1.0d;
    public double LJJII = -1.0d;
    public double LJJIII = -1.0d;
    public double LJJIIJ = -1.0d;
    public double LJJIIJZLJL = -1.0d;
    public double LJJIIZ = -1.0d;
    public int LJJIIZI = -1;
    public final HashMap<String, Object> LJJIJ = new HashMap<>();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerCollectionInfo{scene='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", sub_scene='");
        sb.append(this.LIZIZ);
        sb.append('\'');
        sb.append(", activityName='");
        sb.append(this.LIZJ);
        sb.append('\'');
        sb.append(", current=");
        sb.append(this.LIZLLL);
        sb.append(", batteryTemperature=");
        sb.append(this.LJ);
        sb.append(", thermalStatus=");
        sb.append(this.LJFF);
        sb.append(", extraThermalStatus=");
        sb.append(this.LJI);
        sb.append(", cpuUsage=");
        sb.append(this.LJII);
        sb.append(", cpuSpeed=");
        sb.append(this.LJIIIIZZ);
        sb.append(", charging=");
        sb.append(this.LJIIIZ);
        sb.append(", isFirstCharging=");
        sb.append(this.LJIIJ);
        sb.append(", batteryLevel=");
        sb.append(this.LJIIJJI);
        sb.append(", sessionTime=");
        sb.append(this.LJIIL);
        sb.append(", batteryLevelDelta=");
        sb.append(this.LJIILIIL);
        sb.append(", powersaving=");
        sb.append(this.LJIILJJIL);
        sb.append(", powersavingReason=");
        sb.append(this.LJIIZILJ);
        sb.append(", extraInfo='");
        sb.append(this.LJIILL);
        sb.append('\'');
        sb.append(", powerAnxiety=");
        sb.append(this.LJIILLIIL);
        sb.append(", duration=");
        sb.append(this.LJIJ);
        sb.append(", powerTotal=");
        sb.append(this.LJIJI);
        sb.append(", powerAudio=");
        sb.append(this.LJIJJ);
        sb.append(", powerBle=");
        sb.append(this.LJIJJLI);
        sb.append(", powerCamera=");
        sb.append(this.LJIL);
        sb.append(", powerCpu=");
        sb.append(this.LJJ);
        sb.append(", powerDisplay=");
        sb.append(this.LJJI);
        sb.append(", powerGps=");
        sb.append(this.LJJIFFI);
        sb.append(", powerModem=");
        sb.append(this.LJJII);
        sb.append(", powerSensor=");
        sb.append(this.LJJIII);
        sb.append(", powerWifi=");
        sb.append(this.LJJIIJ);
        sb.append(", powerGpu=");
        sb.append(this.LJJIIJZLJL);
        sb.append(", powerOthers=");
        sb.append(this.LJJIIZ);
        sb.append(", extraMap:");
        sb.append(this.LJJIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C20155813mz(String str, String str2) {
        this.LIZ = str;
        this.LIZJ = str2;
    }
}
