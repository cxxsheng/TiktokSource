package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0daI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1060110daI {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public String LIZLLL;
    public final int LJ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1060110daI() {
        String str = null;
        this(str, str, str, 0, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1060110daI)) {
            return false;
        }
        C1060110daI c1060110daI = (C1060110daI) obj;
        return Intrinsics.areEqual(this.LIZ, c1060110daI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1060110daI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1060110daI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1060110daI.LIZLLL) && this.LJ == c1060110daI.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Story2SpanUserItem(uid=");
        sb.append(this.LIZ);
        sb.append(", secUid=");
        sb.append(this.LIZIZ);
        sb.append(", nickName=");
        sb.append(this.LIZJ);
        sb.append(", remarkName=");
        sb.append(this.LIZLLL);
        sb.append(", interactionType=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1060110daI(String str, String str2, String str3, String str4, int i) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
    }

    public /* synthetic */ C1060110daI(String str, String str2, String str3, int i, int i2) {
        this((i2 & 1) != 0 ? null : str, (i2 & 2) != 0 ? null : str2, (i2 & 4) != 0 ? null : str3, (String) null, (i2 & 16) != 0 ? 0 : i);
    }
}
