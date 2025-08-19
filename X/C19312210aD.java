package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10aD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19312210aD {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19312210aD)) {
            return false;
        }
        C19312210aD c19312210aD = (C19312210aD) obj;
        return Intrinsics.areEqual(this.LIZ, c19312210aD.LIZ) && this.LIZIZ == c19312210aD.LIZIZ && Intrinsics.areEqual(this.LIZJ, c19312210aD.LIZJ) && this.LIZLLL == c19312210aD.LIZLLL && Intrinsics.areEqual(this.LJ, c19312210aD.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str3 = this.LJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DialogSubmitResult(remarkName=");
        sb.append(this.LIZ);
        sb.append(", remarkNameSource=");
        sb.append(this.LIZIZ);
        sb.append(", applyMessage=");
        sb.append(this.LIZJ);
        sb.append(", needRecordApply=");
        sb.append(this.LIZLLL);
        sb.append(", postscriptType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19312210aD(String str, int i, String str2, boolean z, String str3) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = z;
        this.LJ = str3;
    }
}
