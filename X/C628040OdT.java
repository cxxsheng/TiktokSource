package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0OdT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C628040OdT {
    public Integer LIZ;
    public Integer LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Integer LJ;
    public Integer LJFF;
    public Integer LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Params(siti=");
        sb.append(this.LIZ);
        sb.append(", enableBpsAdjust=");
        sb.append(this.LIZIZ);
        sb.append(", enableFpsAdjust=");
        sb.append(this.LIZJ);
        sb.append(", videoDenoise=");
        sb.append(this.LIZLLL);
        sb.append(", bFrameBitrateRatio=");
        sb.append(this.LJ);
        sb.append(", ge1080pRatio=");
        sb.append(this.LJFF);
        sb.append(", lt1080pRatio=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
