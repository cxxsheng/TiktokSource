package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TqQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C763470TqQ {
    public final int LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final boolean LJFF;
    public final int LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C763470TqQ)) {
            return false;
        }
        C763470TqQ c763470TqQ = (C763470TqQ) obj;
        return this.LIZ == c763470TqQ.LIZ && Intrinsics.areEqual(this.LIZIZ, c763470TqQ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c763470TqQ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c763470TqQ.LIZLLL) && Intrinsics.areEqual(this.LJ, c763470TqQ.LJ) && this.LJFF == c763470TqQ.LJFF && this.LJI == c763470TqQ.LJI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return ((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237)) * 31) + this.LJI;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionEditTextParam(type=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", id=");
        sb.append(this.LIZJ);
        sb.append(", secUid=");
        sb.append(this.LIZLLL);
        sb.append(", atUserType=");
        sb.append(this.LJ);
        sb.append(", isStarAtlas=");
        sb.append(this.LJFF);
        sb.append(", followStatus=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C763470TqQ() {
        this(0, "", "", 0, false, "", "");
    }

    public C763470TqQ(int i, String str, String str2, int i2, boolean z, String str3, String str4) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = z;
        this.LJI = i2;
    }
}
