package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Can, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237341Can {
    public static final /* synthetic */ int LJIIL = 0;
    public String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final Integer LJIIIZ;
    public final String LJIIJ;
    public final Map<String, Object> LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2237341Can)) {
            return false;
        }
        C2237341Can c2237341Can = (C2237341Can) obj;
        return Intrinsics.areEqual(this.LIZ, c2237341Can.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2237341Can.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2237341Can.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2237341Can.LIZLLL) && Intrinsics.areEqual(this.LJ, c2237341Can.LJ) && Intrinsics.areEqual(this.LJFF, c2237341Can.LJFF) && Intrinsics.areEqual(this.LJI, c2237341Can.LJI) && Intrinsics.areEqual(this.LJII, c2237341Can.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2237341Can.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2237341Can.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2237341Can.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2237341Can.LJIIJJI);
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
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        String str8 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJJI;
        return iHashCode10 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "TraceMeta(eventType=" + this.LIZ + ", businessType=" + this.LIZIZ + ", traceId=" + this.LIZJ + ", logId=" + this.LIZLLL + ", productId=" + this.LJ + ", step=" + this.LJFF + ", roomId=" + this.LJI + ", anchorId=" + this.LJII + ", userId=" + this.LJIIIIZZ + ", statusCode=" + this.LJIIIZ + ", statusMsg=" + this.LJIIJ + ", index=" + this.LJIIJJI + ')';
    }

    public C2237341Can() {
        this("", "", null, null, null, null, null, null, null, null, null, null);
    }

    public C2237341Can(String eventType, String businessType, String str, String str2, String str3, String str4, String str5, String str6, String str7, Integer num, String str8, Map<String, Object> map) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = eventType;
        this.LIZIZ = businessType;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = num;
        this.LJIIJ = str8;
        this.LJIIJJI = map;
    }
}
