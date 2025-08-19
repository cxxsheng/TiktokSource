package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qvP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1572920qvP {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1572920qvP() {
        String str = null;
        this(str, str, str, str, str, str, str, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1572920qvP)) {
            return false;
        }
        C1572920qvP c1572920qvP = (C1572920qvP) obj;
        return Intrinsics.areEqual(this.LIZ, c1572920qvP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1572920qvP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1572920qvP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1572920qvP.LIZLLL) && Intrinsics.areEqual(this.LJ, c1572920qvP.LJ) && Intrinsics.areEqual(this.LJFF, c1572920qvP.LJFF) && Intrinsics.areEqual(this.LJI, c1572920qvP.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdTraceLogModel(tag=");
        sb.append(this.LIZ);
        sb.append(", label=");
        sb.append(this.LIZIZ);
        sb.append(", creativeId=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(", groupId=");
        sb.append(this.LJ);
        sb.append(", sessionId=");
        sb.append(this.LJFF);
        sb.append(", refer=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C1572920qvP LIZ(C1572920qvP c1572920qvP, String label) {
        String tag = c1572920qvP.LIZ;
        String str = c1572920qvP.LIZJ;
        String str2 = c1572920qvP.LIZLLL;
        String str3 = c1572920qvP.LJ;
        String str4 = c1572920qvP.LJFF;
        String str5 = c1572920qvP.LJI;
        c1572920qvP.getClass();
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        return new C1572920qvP(tag, label, str, str2, str3, str4, str5);
    }

    public C1572920qvP(String tag, String label, String str, String str2, String str3, String str4, String str5) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(label, "label");
        this.LIZ = tag;
        this.LIZIZ = label;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
    }

    public /* synthetic */ C1572920qvP(String str, String str2, String str3, String str4, String str5, String str6, String str7, int i) {
        this((i & 1) != 0 ? "" : str, (i & 2) == 0 ? str2 : "", (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : str5, (i & 32) != 0 ? null : str6, (i & 64) == 0 ? str7 : null);
    }
}
