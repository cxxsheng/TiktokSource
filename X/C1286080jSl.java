package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0jSl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1286080jSl {
    public long LIZ = -1;
    public long LIZIZ = -1;
    public long LIZJ = -1;
    public long LIZLLL = -1;
    public double LJ = -1.0d;
    public long LJFF = -1;
    public long LJI = -1;
    public double LJII = -1.0d;
    public double LJIIIIZZ = -1.0d;
    public double LJIIIZ = -1.0d;
    public long LJIIJ = -1;
    public long LJIIJJI = -1;
    public long LJIIL = -1;
    public long LJIILIIL = -1;
    public List<String> LJIILJJIL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LaunchTraceData{gcCount=");
        sb.append(this.LIZ);
        sb.append(", gcTime=");
        sb.append(this.LIZIZ);
        sb.append(", blockGcCount=");
        sb.append(this.LIZJ);
        sb.append(", blockGcTime=");
        sb.append(this.LIZLLL);
        sb.append(", cpuTime=");
        sb.append(this.LJ);
        sb.append(", voluntarySwitches=");
        sb.append(this.LJFF);
        sb.append(", inVoluntarySwitches=");
        sb.append(this.LJI);
        sb.append(", iowaitTime=");
        sb.append(this.LJII);
        sb.append(", runnableTime=");
        sb.append(this.LJIIIIZZ);
        sb.append(", sleepTime=");
        sb.append(this.LJIIIZ);
        sb.append(", minorFault=");
        sb.append(this.LJIIJJI);
        sb.append(", majorFault=");
        sb.append(this.LJIIL);
        sb.append(", allThreadCount=");
        sb.append(this.LJIILIIL);
        sb.append(", javaThreadNameList=");
        sb.append(this.LJIILJJIL);
        sb.append(", lockTime=");
        sb.append(-1L);
        sb.append(", binderTime=");
        sb.append(this.LJIIJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
