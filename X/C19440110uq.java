package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10uq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19440110uq {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;
    public final String LJ;
    public final int LJFF;

    /* JADX WARN: Illegal instructions before constructor call */
    public C19440110uq() {
        String str = null;
        this(0, str, str, str, str, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19440110uq)) {
            return false;
        }
        C19440110uq c19440110uq = (C19440110uq) obj;
        return Intrinsics.areEqual(this.LIZ, c19440110uq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19440110uq.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19440110uq.LIZJ) && this.LIZLLL == c19440110uq.LIZLLL && Intrinsics.areEqual(this.LJ, c19440110uq.LJ) && this.LJFF == c19440110uq.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LIZLLL) * 31;
        String str4 = this.LJ;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJFF;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnackBarMobParams(eventName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", toUserId=");
        sb.append(this.LIZJ);
        sb.append(", isPrivate=");
        sb.append(this.LIZLLL);
        sb.append(", enterMethod=");
        sb.append(this.LJ);
        sb.append(", followStatus=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19440110uq(int i, int i2, String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = str4;
        this.LJFF = i2;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C19440110uq(int i, String str, String str2, String str3, String str4, int i2) {
        int i3;
        int i4 = i;
        String str5 = str3;
        String str6 = str2;
        String str7 = (i2 & 1) != 0 ? null : str;
        str6 = (i2 & 2) != 0 ? null : str6;
        str5 = (i2 & 4) != 0 ? null : str5;
        i4 = (i2 & 8) != 0 ? 0 : i4;
        String str8 = (i2 & 16) == 0 ? str4 : null;
        if ((i2 & 32) != 0) {
            i3 = -1;
        } else {
            i3 = 0;
        }
        this(i4, i3, str7, str6, str5, str8);
    }
}
