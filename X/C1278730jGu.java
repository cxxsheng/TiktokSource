package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1278730jGu {
    public final long LIZ;
    public final double LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MemoryConfig{memoryCollectionInterval=");
        sb.append(this.LIZ);
        sb.append(", memoryTopCheckThreshold=");
        sb.append(this.LIZIZ);
        sb.append(", isStopWhenBackground=");
        sb.append(this.LIZJ);
        sb.append(", isRealTimeMemEnable=");
        sb.append(this.LIZLLL);
        sb.append(", isUploadEnable=");
        sb.append(this.LJ);
        sb.append(", isApm6SampleEnable=");
        sb.append(this.LJFF);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1278730jGu(long j, double d, boolean z, boolean z2) {
        if (j <= 0) {
            this.LIZ = 120L;
        } else {
            this.LIZ = j;
        }
        this.LIZIZ = d;
        this.LJFF = z2;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = z;
    }
}
