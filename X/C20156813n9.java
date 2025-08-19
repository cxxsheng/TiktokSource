package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.13n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20156813n9 {
    public float LIZJ;
    public boolean LJ;
    public float LJFF;
    public float LJI;
    public float LJII;
    public float LJIIIZ;
    public float LJIIJ;
    public int LJIIL;
    public String LIZ = "";
    public String LIZIZ = "";
    public int LIZLLL = -1;
    public float LJIIIIZZ = -1.0f;
    public List<C1282000jMB> LJIIJJI = new ArrayList();
    public final Map<String, Object> LJIILIIL = new LinkedHashMap();

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PowerCollectInfo{scene=");
        sb.append(this.LIZ);
        sb.append(", activity=");
        sb.append(this.LIZIZ);
        sb.append(", current=");
        sb.append(this.LIZJ);
        sb.append(", batteryLevel=");
        sb.append(this.LIZLLL);
        sb.append(", isCharging=");
        sb.append(this.LJ);
        sb.append(", batteryTemperature:");
        sb.append(this.LJFF);
        sb.append("}, cpuUsage=");
        sb.append(this.LJI);
        sb.append(", cpuSpeed=");
        sb.append(this.LJII);
        sb.append("},threadCount:");
        sb.append(this.LJIIL);
        return StringBuilderCache.release(sb);
    }
}
