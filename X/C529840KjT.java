package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0KjT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C529840KjT {
    public Boolean LIZ;
    public Boolean LIZIZ;
    public Boolean LIZJ = Boolean.FALSE;
    public Integer LIZLLL;
    public long LJ;
    public long LJFF;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomArchivesCompareResult(selfNoData=");
        sb.append(this.LIZ);
        sb.append(", oppositeHasData=");
        sb.append(this.LIZIZ);
        sb.append(", majorVersionNotMatch=");
        sb.append(this.LIZJ);
        sb.append(", algorithmVersionCompare=");
        sb.append(this.LIZLLL);
        sb.append(", selfCustomArchiveCompare=");
        sb.append(this.LJ);
        sb.append(", chatOppositeCustomArchiveCompare=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
