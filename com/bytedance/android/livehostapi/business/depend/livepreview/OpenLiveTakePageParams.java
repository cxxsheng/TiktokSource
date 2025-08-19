package com.bytedance.android.livehostapi.business.depend.livepreview;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class OpenLiveTakePageParams {
    public final String LIZ;
    public Boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Boolean LJFF;
    public Boolean LJI;
    public final Boolean LJII;

    public OpenLiveTakePageParams() {
        this(null, null, null, null, null, null, null, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OpenLiveTakePageParams)) {
            return false;
        }
        OpenLiveTakePageParams openLiveTakePageParams = (OpenLiveTakePageParams) obj;
        return Intrinsics.areEqual(this.LIZ, openLiveTakePageParams.LIZ) && Intrinsics.areEqual(this.LIZIZ, openLiveTakePageParams.LIZIZ) && Intrinsics.areEqual(this.LIZJ, openLiveTakePageParams.LIZJ) && Intrinsics.areEqual(this.LIZLLL, openLiveTakePageParams.LIZLLL) && Intrinsics.areEqual(this.LJ, openLiveTakePageParams.LJ) && Intrinsics.areEqual(this.LJFF, openLiveTakePageParams.LJFF) && Intrinsics.areEqual(this.LJI, openLiveTakePageParams.LJI) && Intrinsics.areEqual(this.LJII, openLiveTakePageParams.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJI;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJII;
        return iHashCode7 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenLiveTakePageParams(sourceParams=");
        sb.append(this.LIZ);
        sb.append(", recordTabOnly=");
        sb.append(this.LIZIZ);
        sb.append(", refer=");
        sb.append(this.LIZJ);
        sb.append(", previousPage=");
        sb.append(this.LIZLLL);
        sb.append(", shootWay=");
        sb.append(this.LJ);
        sb.append(", banShowClearDialog=");
        sb.append(this.LJFF);
        sb.append(", disablePreFetch=");
        sb.append(this.LJI);
        sb.append(", enableInitCameraEarly=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public OpenLiveTakePageParams(String str, Boolean bool, String str2, String str3, String str4, Boolean bool2, Boolean bool3, int i) {
        str = (i & 1) != 0 ? null : str;
        bool = (i & 2) != 0 ? Boolean.FALSE : bool;
        str2 = (i & 4) != 0 ? "" : str2;
        str3 = (i & 8) != 0 ? "" : str3;
        str4 = (i & 16) != 0 ? "" : str4;
        bool2 = (i & 32) != 0 ? null : bool2;
        Boolean bool4 = (i & 64) != 0 ? Boolean.FALSE : null;
        bool3 = (i & 128) != 0 ? Boolean.TRUE : bool3;
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = bool2;
        this.LJI = bool4;
        this.LJII = bool3;
    }
}
