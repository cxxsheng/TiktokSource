package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RLy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C698670RLy {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final String LIZLLL;
    public final boolean LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C698670RLy)) {
            return false;
        }
        C698670RLy c698670RLy = (C698670RLy) obj;
        return this.LIZ == c698670RLy.LIZ && this.LIZIZ == c698670RLy.LIZIZ && Intrinsics.areEqual(this.LIZJ, c698670RLy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c698670RLy.LIZLLL) && this.LJ == c698670RLy.LJ && this.LJFF == c698670RLy.LJFF;
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (((i + (num == null ? 0 : num.hashCode())) * 31) + this.LIZLLL.hashCode()) * 31;
        int i2 = this.LJ ? 1231 : 1237;
        long j = this.LJFF;
        return ((iHashCode + i2) * 31) + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HDPhotoResultEvent(width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append(", iso=");
        sb.append(this.LIZJ);
        sb.append(", filePath=");
        sb.append(this.LIZLLL);
        sb.append(", isGlCache=");
        sb.append(this.LJ);
        sb.append(", startTime=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C698670RLy(int i, int i2, long j, Integer num, String filePath, boolean z) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = filePath;
        this.LJ = z;
        this.LJFF = j;
    }
}
