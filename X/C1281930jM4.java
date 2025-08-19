package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.watson.assist.utils.DebugLog;

/* renamed from: X.0jM4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1281930jM4 implements InterfaceC967510bAw {
    public String LIZ;
    public String LIZJ;
    public long LIZLLL;
    public long LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public long LJIIL;
    public long LJIILIIL;
    public double LJIILJJIL;
    public double LJIILL;
    public double LJIILLIIL;
    public double LJIIZILJ;
    public double LJIJ;
    public int LIZIZ = -1;
    public int LJIIJ = -1;
    public int LJIIJJI = -1;

    public String toString() {
        return "proc_stat:{pid=" + this.LIZIZ + " process_name:" + this.LIZ + " minFlt:" + this.LIZLLL + " cminFlt:" + this.LJ + " majFlt:" + this.LJFF + " cmajFlt:" + this.LJI + " cpuTime:" + this.LJII + " priority:" + this.LJIIIIZZ + " nice:" + this.LJIIIZ + " delta cpu_time:" + this.LJIIL + " cpu_usage:" + (this.LJIILJJIL * 100.0d) + "% cpu_usage_normalized:" + (this.LJIILLIIL * 100.0d) + "% cpu_rate:" + this.LJIILL + "} cpu_rate_normalized:" + this.LJIIZILJ + "}";
    }

    public final void LIZ(double d) {
        this.LJIJ = d;
        this.LJIILLIIL = this.LJIILJJIL * d;
        this.LJIIZILJ = this.LJIILL * d;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("apply normalized ratio:");
        sb.append(d);
        DebugLog.LIZJ(StringBuilderCache.release(sb));
    }
}
