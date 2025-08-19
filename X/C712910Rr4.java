package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.operate.filter.FilterParamsNewType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rr4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712910Rr4 {
    public final FilterParamsNewType LIZ;
    public String LIZIZ;
    public long LIZJ;
    public long LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public final String LJII;
    public String LJIIIIZZ;
    public float LJIIIZ;
    public String LJIIJ;

    public C712910Rr4() {
        this(null, 2047);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C712910Rr4)) {
            return false;
        }
        C712910Rr4 c712910Rr4 = (C712910Rr4) obj;
        return this.LIZ == c712910Rr4.LIZ && Intrinsics.areEqual(this.LIZIZ, c712910Rr4.LIZIZ) && this.LIZJ == c712910Rr4.LIZJ && this.LIZLLL == c712910Rr4.LIZLLL && Intrinsics.areEqual(this.LJ, c712910Rr4.LJ) && Intrinsics.areEqual(this.LJFF, c712910Rr4.LJFF) && Intrinsics.areEqual(this.LJI, c712910Rr4.LJI) && Intrinsics.areEqual(this.LJII, c712910Rr4.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c712910Rr4.LJIIIIZZ) && Float.compare(this.LJIIIZ, c712910Rr4.LJIIIZ) == 0 && Intrinsics.areEqual(this.LJIIJ, c712910Rr4.LJIIJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str2 = this.LJ;
        int iHashCode3 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIIIZZ.hashCode()) * 31) + Float.floatToIntBits(this.LJIIIZ)) * 31;
        String str6 = this.LJIIJ;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("type:");
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LJIIJ);
        sb.append(" slotId:");
        sb.append(this.LIZIZ);
        sb.append(", filterId:");
        sb.append(this.LJFF);
        sb.append(", intensity:");
        sb.append(this.LJIIIZ);
        sb.append(", resourcePath:");
        sb.append(this.LJ);
        sb.append(' ');
        return StringBuilderCache.release(sb);
    }

    public static C712910Rr4 LIZ(C712910Rr4 c712910Rr4, String str) {
        FilterParamsNewType type = c712910Rr4.LIZ;
        long j = c712910Rr4.LIZJ;
        long j2 = c712910Rr4.LIZLLL;
        String str2 = c712910Rr4.LJ;
        String str3 = c712910Rr4.LJFF;
        String str4 = c712910Rr4.LJI;
        String str5 = c712910Rr4.LJII;
        String tag = c712910Rr4.LJIIIIZZ;
        float f = c712910Rr4.LJIIIZ;
        String str6 = c712910Rr4.LJIIJ;
        c712910Rr4.getClass();
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        return new C712910Rr4(type, str, j, j2, str2, str3, str4, str5, tag, f, str6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C712910Rr4(FilterParamsNewType filterParamsNewType, int i) {
        long j;
        String str;
        float f;
        FilterParamsNewType filterParamsNewType2 = (i & 1) != 0 ? FilterParamsNewType.UNKNOWN : filterParamsNewType;
        if ((i & 4) != 0) {
            j = -1;
        } else {
            j = 0;
        }
        long j2 = (i & 8) == 0 ? 0L : -1L;
        if ((i & 256) != 0) {
            str = "Filter_intensity";
        } else {
            str = null;
        }
        if ((i & 512) != 0) {
            f = 0.8f;
        } else {
            f = 0.0f;
        }
        this(filterParamsNewType2, null, j, j2, null, null, null, null, str, f, null);
    }

    public C712910Rr4(FilterParamsNewType type, String str, long j, long j2, String str2, String str3, String str4, String str5, String tag, float f, String str6) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.LIZ = type;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = j2;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = tag;
        this.LJIIIZ = f;
        this.LJIIJ = str6;
    }
}
