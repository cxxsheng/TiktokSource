package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AWm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184971AWm {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2184971AWm)) {
            return false;
        }
        C2184971AWm c2184971AWm = (C2184971AWm) obj;
        return Intrinsics.areEqual(this.LIZ, c2184971AWm.LIZ) && this.LIZIZ == c2184971AWm.LIZIZ && this.LIZJ == c2184971AWm.LIZJ && this.LIZLLL == c2184971AWm.LIZLLL && this.LJ == c2184971AWm.LJ && Intrinsics.areEqual(this.LJFF, c2184971AWm.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SendGoldEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", isSuccess=");
        sb.append(this.LIZIZ);
        sb.append(", isFree=");
        sb.append(this.LIZJ);
        sb.append(", effectId=");
        sb.append(this.LIZLLL);
        sb.append(", amount=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2184971AWm(String str, int i, boolean z, boolean z2, String str2, int i2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str2;
    }
}
