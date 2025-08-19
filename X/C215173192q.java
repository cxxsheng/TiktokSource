package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.192q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C215173192q {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;

    public C215173192q() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C215173192q)) {
            return false;
        }
        C215173192q c215173192q = (C215173192q) obj;
        return Intrinsics.areEqual(this.LIZ, c215173192q.LIZ) && Intrinsics.areEqual(this.LIZIZ, c215173192q.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c215173192q.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c215173192q.LIZLLL) && Intrinsics.areEqual(this.LJ, c215173192q.LJ) && this.LJFF == c215173192q.LJFF && this.LJI == c215173192q.LJI;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        return ((((iHashCode4 + (str5 != null ? str5.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ButtonDataModel(imageUrl=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(", buttonText=");
        sb.append(this.LIZLLL);
        sb.append(", backgroundColor=");
        sb.append(this.LJ);
        sb.append(", showButtonSeconds=");
        sb.append(this.LJFF);
        sb.append(", showButtonColorSeconds=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C215173192q(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = 0;
        this.LJI = 0;
    }
}
