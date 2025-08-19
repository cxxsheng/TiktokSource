package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0fMN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1128360fMN {
    public C1132990fTq LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public int LJFF;
    public boolean LJI;
    public long LJII;

    public C1128360fMN() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("needStartCycle:");
        sb.append(this.LIZJ);
        sb.append(" currentLoopDuration ");
        sb.append(this.LJII);
        sb.append(" isInPreloadPeriod");
        sb.append(this.LJ);
        sb.append(" curShowTimes");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    public C1128360fMN(int i) {
        boolean z;
        if (C1131490fRQ.LJII != 0) {
            z = true;
        } else {
            z = false;
        }
        long j = C1131490fRQ.LJII;
        this.LIZ = null;
        this.LIZIZ = true;
        this.LIZJ = z;
        this.LIZLLL = false;
        this.LJ = false;
        this.LJFF = 0;
        this.LJI = false;
        this.LJII = j;
    }
}
