package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jO6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283190jO6 {
    public long LIZ;
    public long LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public long LJII;
    public long LJIIIIZZ;
    public long LJIIIZ;
    public long LJIIJ;
    public boolean LJIIJJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryCollectInfo{gcCount=");
        sb.append(this.LIZ);
        sb.append(", gcTime=");
        sb.append(this.LIZIZ);
        sb.append(", blockingGcCount=");
        sb.append(this.LIZJ);
        sb.append(", blockingGcTime=");
        sb.append(this.LIZLLL);
        sb.append(", background=");
        sb.append(this.LJ);
        sb.append(", nativePss=");
        sb.append(this.LJFF);
        sb.append(", totalPss=");
        sb.append(this.LJI);
        sb.append(", javaUsedMemory=");
        sb.append(this.LJII);
        sb.append(", dalvikUsedSize=");
        sb.append(this.LJIIIIZZ);
        sb.append(", graphics=");
        sb.append(this.LJIIIZ);
        sb.append(", vmSize=");
        sb.append(this.LJIIJ);
        sb.append(", isMemoryReachTop=");
        sb.append(this.LJIIJJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
