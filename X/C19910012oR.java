package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12oR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C19910012oR {
    public final String LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19910012oR)) {
            return false;
        }
        C19910012oR c19910012oR = (C19910012oR) obj;
        return Intrinsics.areEqual(this.LIZ, c19910012oR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19910012oR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19910012oR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19910012oR.LIZLLL) && Intrinsics.areEqual(this.LJ, c19910012oR.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MannorMaskElement(learnMoreButtonText=");
        sb.append((Object) this.LIZ);
        sb.append(", learnMoreButtonColor=");
        sb.append(this.LIZIZ);
        sb.append(", maskDesc=");
        sb.append((Object) this.LIZJ);
        sb.append(", maskIcon=");
        sb.append((Object) this.LIZLLL);
        sb.append(", maskName=");
        sb.append((Object) this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19910012oR() {
        this(null, null, null, null, null);
    }

    public C19910012oR(String str, Integer num, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
