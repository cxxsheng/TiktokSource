package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Heu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C450570Heu {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public String LJFF;
    public long LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AliveData{startElapsedRealTime=");
        sb.append(this.LIZ);
        sb.append(", startTs=");
        sb.append(this.LIZIZ);
        sb.append(", endTs=");
        sb.append(this.LIZJ);
        sb.append(", endElapsedRealTime=");
        sb.append(this.LIZLLL);
        sb.append(", isBackground=");
        sb.append(this.LJ);
        sb.append(", session='");
        sb.append(this.LJFF);
        sb.append('\'');
        sb.append(", delay=");
        sb.append(this.LJI);
        sb.append(", isForeground=");
        sb.append(this.LJII);
        sb.append(", isScreenOn=");
        sb.append(this.LJIIIIZZ);
        sb.append(", isUsbCharging=");
        sb.append(this.LJIIIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
