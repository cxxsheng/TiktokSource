package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iRb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1246920iRb {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final Object LIZLLL;
    public final Object[] LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1246920iRb)) {
            return false;
        }
        C1246920iRb c1246920iRb = (C1246920iRb) obj;
        return this.LIZ == c1246920iRb.LIZ && Intrinsics.areEqual(this.LIZIZ, c1246920iRb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1246920iRb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1246920iRb.LIZLLL) && Intrinsics.areEqual(this.LJ, c1246920iRb.LJ) && Intrinsics.areEqual(this.LJFF, c1246920iRb.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str != null ? str.hashCode() : 0)) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31;
        Object obj = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (obj != null ? obj.hashCode() : 0)) * 31;
        Object[] objArr = this.LJ;
        int iHashCode4 = (iHashCode3 + (objArr != null ? Arrays.hashCode(objArr) : 0)) * 31;
        String str3 = this.LJFF;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ApiArgs(id=");
        sb.append(this.LIZ);
        sb.append(", className=");
        sb.append(this.LIZIZ);
        sb.append(", memberName=");
        sb.append(this.LIZJ);
        sb.append(", thisOrClass=");
        sb.append(this.LIZLLL);
        sb.append(", parameters=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(", returnType=");
        sb.append(this.LJFF);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public C1246920iRb(int i, String str, String str2, Object obj, Object[] objArr, String str3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = obj;
        this.LJ = objArr;
        this.LJFF = str3;
    }
}
