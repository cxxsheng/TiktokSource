package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0woY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1799310woY {
    public double LIZ;
    public double LIZIZ;
    public double LIZJ;
    public double LIZLLL;
    public double LJ;
    public double LJFF;
    public double LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GyroscopeResult(x=");
        sb.append(this.LIZ);
        sb.append(", y=");
        sb.append(this.LIZIZ);
        sb.append(", z=");
        sb.append(this.LIZJ);
        sb.append(", roll=");
        sb.append(this.LIZLLL);
        sb.append(", pitch=");
        sb.append(this.LJ);
        sb.append(", yaw=");
        sb.append(this.LJFF);
        sb.append(", time=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
