package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0clB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1028420clB {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1028420clB)) {
            return false;
        }
        C1028420clB c1028420clB = (C1028420clB) obj;
        return Intrinsics.areEqual(this.LIZ, c1028420clB.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1028420clB.LIZIZ) && this.LIZJ == c1028420clB.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1028420clB.LIZLLL) && Intrinsics.areEqual(this.LJ, c1028420clB.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.LIZJ) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShopRichAnchorParams(eventType=");
        sb.append(this.LIZ);
        sb.append(", previousPage=");
        sb.append(this.LIZIZ);
        sb.append(", position=");
        sb.append(this.LIZJ);
        sb.append(", searchParams=");
        sb.append(this.LIZLLL);
        sb.append(", pageFrom=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1028420clB() {
        this(null, null, 0, null, null);
    }

    public C1028420clB(String str, String str2, int i, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = i;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
