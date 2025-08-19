package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.136g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C199979136g {
    public final long LIZ;
    public final long LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final float LJII;
    public final boolean LJIIIIZZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StatResult{startTime=");
        sb.append(this.LIZ);
        sb.append(", endTime=");
        sb.append(this.LIZIZ);
        sb.append(", processCpuUsage=");
        sb.append(this.LIZJ);
        sb.append(", processCpuSpeed=");
        sb.append(this.LIZLLL);
        sb.append(", powerSaveMode=");
        sb.append(this.LJ);
        sb.append(", thermalStatus=");
        sb.append(this.LJFF);
        sb.append(", batteryLevel=");
        sb.append(this.LJI);
        sb.append(", batteryTemp=");
        sb.append(this.LJII);
        sb.append(", isCharging=");
        sb.append(this.LJIIIIZZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C199979136g(C199980136h c199980136h) {
        this.LJI = -1;
        this.LJII = -1.0f;
        this.LIZ = c199980136h.LIZ;
        this.LIZIZ = c199980136h.LIZIZ;
        this.LIZJ = c199980136h.LIZJ;
        this.LIZLLL = c199980136h.LIZLLL;
        this.LJ = c199980136h.LJ;
        this.LJFF = c199980136h.LJFF;
        this.LJI = c199980136h.LJI;
        this.LJII = c199980136h.LJII;
        this.LJIIIIZZ = c199980136h.LJIIIIZZ;
    }
}
