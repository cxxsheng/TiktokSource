package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ddH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1061960ddH {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Integer LJIIIIZZ;
    public final Integer LJIIIZ;
    public final Map<String, Object> LJIIJ;

    public C1061960ddH() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1061960ddH)) {
            return false;
        }
        C1061960ddH c1061960ddH = (C1061960ddH) obj;
        return Intrinsics.areEqual(this.LIZ, c1061960ddH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1061960ddH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1061960ddH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1061960ddH.LIZLLL) && Intrinsics.areEqual(this.LJ, c1061960ddH.LJ) && Intrinsics.areEqual(this.LJFF, c1061960ddH.LJFF) && Intrinsics.areEqual(this.LJI, c1061960ddH.LJI) && Intrinsics.areEqual(this.LJII, c1061960ddH.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1061960ddH.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1061960ddH.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1061960ddH.LJIIJ);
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
        Integer num = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "EnqueueEventParam(event=" + this.LIZ + ", eventName=" + this.LIZIZ + ", itemId=" + this.LIZJ + ", state=" + this.LIZLLL + ", cid=" + this.LJ + ", closeMethod=" + this.LJFF + ", containerId=" + this.LJI + ", commonId=" + this.LJII + ", height=" + this.LJIIIIZZ + ", showInDialog=" + this.LJIIIZ + ", businessParams=" + this.LJIIJ + ')';
    }

    public C1061960ddH(String event, String eventName, String str, String str2, String str3, String str4, String str5, String str6, Integer num, Integer num2, Map map, int i) {
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        str3 = (i & 16) != 0 ? null : str3;
        str4 = (i & 32) != 0 ? null : str4;
        str5 = (i & 64) != 0 ? null : str5;
        str6 = (i & 128) != 0 ? null : str6;
        num = (i & 256) != 0 ? null : num;
        num2 = (i & 512) != 0 ? null : num2;
        map = (i & 1024) != 0 ? null : map;
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.LIZ = event;
        this.LIZIZ = eventName;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = num;
        this.LJIIIZ = num2;
        this.LJIIJ = map;
    }
}
