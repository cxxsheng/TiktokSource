package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Je2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500990Je2 {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;
    public String LIZLLL;

    public C500990Je2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C500990Je2)) {
            return false;
        }
        C500990Je2 c500990Je2 = (C500990Je2) obj;
        return Intrinsics.areEqual(this.LIZ, c500990Je2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c500990Je2.LIZIZ) && this.LIZJ == c500990Je2.LIZJ && Intrinsics.areEqual(this.LIZLLL, c500990Je2.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedAwemeGroup(lastGroupId=");
        sb.append(this.LIZ);
        sb.append(", originalGroupId=");
        sb.append(this.LIZIZ);
        sb.append(", originalGidDistance=");
        sb.append(this.LIZJ);
        sb.append(", lastGidFrom=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C500990Je2(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LIZLLL = null;
    }
}
