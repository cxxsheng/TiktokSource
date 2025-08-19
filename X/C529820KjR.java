package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KjR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529820KjR {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ = Boolean.FALSE;
    public Integer LIZLLL;
    public Integer LJ;
    public Long LJFF;
    public Long LJI;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopicsCompareResult(selfNoData=");
        sb.append(this.LIZ);
        sb.append(", oppositeHasData=");
        sb.append(this.LIZIZ);
        sb.append(", majorVersionNotMatch=");
        sb.append(this.LIZJ);
        sb.append(", algorithmVersionCompare=");
        sb.append(this.LIZLLL);
        sb.append(", validMinorVersionCompare=");
        sb.append(this.LJ);
        sb.append(", dataCompare=");
        sb.append(this.LJFF);
        sb.append(", deleteVersionCompare=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
