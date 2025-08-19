package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543230LCc {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;

    public C543230LCc() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C543230LCc)) {
            return false;
        }
        C543230LCc c543230LCc = (C543230LCc) obj;
        return Intrinsics.areEqual(this.LIZ, c543230LCc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c543230LCc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c543230LCc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c543230LCc.LIZLLL) && Intrinsics.areEqual(this.LJ, c543230LCc.LJ) && Intrinsics.areEqual(this.LJFF, c543230LCc.LJFF) && Intrinsics.areEqual(this.LJI, c543230LCc.LJI);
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
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        return iHashCode6 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrossDiversionParamsForCapcut(mediaPaths=");
        sb.append(this.LIZ);
        sb.append(", topics=");
        sb.append(this.LIZIZ);
        sb.append(", activityVideoType=");
        sb.append(this.LIZJ);
        sb.append(", activityExtraJson=");
        sb.append(this.LIZLLL);
        sb.append(", blockToast=");
        sb.append(this.LJ);
        sb.append(", loginTitle=");
        sb.append(this.LJFF);
        sb.append(", logExtra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C543230LCc(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
    }
}
