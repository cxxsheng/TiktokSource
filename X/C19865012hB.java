package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.12hB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19865012hB {
    public int LIZLLL;
    public int LJ;
    public String LIZ = "unknown";
    public String LIZIZ = "unknown";
    public String LIZJ = "unknown";
    public final int LJFF = -1;
    public double LJI = -1.0d;
    public String LJII = "unknown";

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GPUInfo{renderer='");
        sb.append(this.LIZ);
        sb.append("', version='");
        sb.append(this.LIZIZ);
        sb.append("', vendor='");
        sb.append(this.LIZJ);
        sb.append("', maxFreq=");
        sb.append(this.LIZLLL);
        sb.append(", minFreq=");
        sb.append(this.LJ);
        sb.append(", glVer=");
        sb.append(this.LJFF);
        sb.append(", alusOrThroughput=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }
}
