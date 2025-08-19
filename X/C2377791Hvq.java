package X;

import android.os.Handler;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Hvq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2377791Hvq implements InterfaceC658902au {
    public final C2377801Hvr LIZ;
    public boolean LIZIZ = true;
    public int LIZJ;
    public boolean LIZLLL;

    public C2377791Hvq(C2377801Hvr c2377801Hvr) {
        this.LIZ = c2377801Hvr;
    }

    @Override // X.InterfaceC658902au
    public final boolean LIZ(Message message, long j, Handler handler) {
        String str;
        boolean z = false;
        if (this.LIZIZ) {
            this.LIZIZ = false;
        }
        if (!this.LIZLLL || handler == null) {
            return false;
        }
        int i = this.LIZJ + 1;
        this.LIZJ = i;
        C2377801Hvr c2377801Hvr = this.LIZ;
        if (c2377801Hvr.LJ.LIZJ == 1) {
            long jUptimeMillis = SystemClock.uptimeMillis();
            long j2 = jUptimeMillis - j;
            C2377781Hvp c2377781Hvp = c2377801Hvr.LJ;
            if (j2 >= c2377781Hvp.LIZLLL) {
                C2377821Hvt c2377821Hvt = c2377801Hvr.LIZIZ;
                int i2 = c2377821Hvt.LIZIZ + 1;
                c2377821Hvt.LIZIZ = i2;
                int i3 = c2377781Hvp.LJFF;
                int i4 = c2377781Hvp.LJII;
                long j3 = c2377781Hvp.LJIIIIZZ;
                if (i2 > i3 && i - c2377821Hvt.LIZLLL > i4 && jUptimeMillis - c2377821Hvt.LJ > j3) {
                    C2377851Hvw c2377851Hvw = c2377801Hvr.LIZLLL;
                    int i5 = c2377781Hvp.LJ;
                    long j4 = c2377781Hvp.LJIIIZ;
                    c2377851Hvw.getClass();
                    if (i5 != 1) {
                        if (i5 != 2) {
                            if (i5 != 3) {
                                z = false;
                            } else {
                                handler.sendMessageAtTime(message, Math.min(j, j4));
                            }
                        } else {
                            handler.sendMessageAtFrontOfQueue(message);
                        }
                    } else {
                        handler.sendMessageAtTime(message, Math.max(0L, j - j4));
                    }
                    z = true;
                    C2377821Hvt c2377821Hvt2 = c2377801Hvr.LIZIZ;
                    c2377821Hvt2.LIZLLL = i;
                    c2377821Hvt2.LJ = jUptimeMillis;
                    c2377821Hvt2.LIZJ++;
                } else {
                    z = false;
                }
                if (c2377801Hvr.LIZ) {
                    StringBuilder sb = StringBuilderCache.get();
                    if (z) {
                        str = "sch";
                    } else {
                        str = "***";
                    }
                    sb.append(str);
                    sb.append("[F: ");
                    sb.append(i);
                    sb.append("][latency: ");
                    sb.append(j2);
                    sb.append("]->");
                    sb.append(c2377801Hvr.LJ);
                    sb.append("->");
                    C2377821Hvt c2377821Hvt3 = c2377801Hvr.LIZIZ;
                    c2377821Hvt3.getClass();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("l=");
                    sb2.append(c2377821Hvt3.LIZIZ);
                    sb2.append(" sch=");
                    sb2.append(c2377821Hvt3.LIZJ);
                    sb2.append(" lF=");
                    sb2.append(c2377821Hvt3.LIZLLL);
                    sb2.append(" lT=");
                    sb2.append(c2377821Hvt3.LJ);
                    sb.append(StringBuilderCache.release(sb2));
                    StringBuilderCache.release(sb);
                }
            }
        }
        return z;
    }
}
