package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KjS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529830KjS {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ = Boolean.FALSE;
    public Integer LIZLLL;
    public Integer LJ;
    public Long LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GenerateArchivesCompareResult(selfNoData=");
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
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
