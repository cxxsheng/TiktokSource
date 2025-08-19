package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XOT, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XOT {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final String LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0XOT)) {
            return false;
        }
        C0XOT c0xot = (C0XOT) obj;
        return Intrinsics.areEqual(this.LIZ, c0xot.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0xot.LIZIZ) && this.LIZJ == c0xot.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0xot.LIZLLL) && this.LJ == c0xot.LJ;
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL.hashCode()) * 31;
        long j = this.LJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LastAnimConfig(businessId=");
        sb.append(this.LIZ);
        sb.append(", itemId=");
        sb.append(this.LIZIZ);
        sb.append(", needShowBubble=");
        sb.append(this.LIZJ);
        sb.append(", cellBubbleContent=");
        sb.append(this.LIZLLL);
        sb.append(", showTimeStamp=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0XOT(String businessId, String str, boolean z, String cellBubbleContent, long j) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(cellBubbleContent, "cellBubbleContent");
        this.LIZ = businessId;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = cellBubbleContent;
        this.LJ = j;
    }
}
