package com.bytedance.android.ec.common.api.abilities;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class PDPPassThough {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PDPPassThough)) {
            return false;
        }
        PDPPassThough pDPPassThough = (PDPPassThough) obj;
        return Intrinsics.areEqual(this.LIZ, pDPPassThough.LIZ) && Intrinsics.areEqual(this.LIZIZ, pDPPassThough.LIZIZ) && Intrinsics.areEqual(this.LIZJ, pDPPassThough.LIZJ) && Intrinsics.areEqual(this.LIZLLL, pDPPassThough.LIZLLL) && Intrinsics.areEqual(this.LJ, pDPPassThough.LJ) && Intrinsics.areEqual(this.LJFF, pDPPassThough.LJFF) && Intrinsics.areEqual(this.LJI, pDPPassThough.LJI) && Intrinsics.areEqual(this.LJII, pDPPassThough.LJII);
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
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPPassThough(whichAccount=");
        sb.append(this.LIZ);
        sb.append(", recommendInfo=");
        sb.append(this.LIZIZ);
        sb.append(", requestId=");
        sb.append(this.LIZJ);
        sb.append(", labelNameFromLive=");
        sb.append(this.LIZLLL);
        sb.append(", baseVerifiedCategory=");
        sb.append(this.LJ);
        sb.append(", labelNameLive=");
        sb.append(this.LJFF);
        sb.append(", transitionTrackerData=");
        sb.append(this.LJI);
        sb.append(", threeDLogData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBaseVerifiedCategory() {
        return this.LJ;
    }

    public final String getLabelNameFromLive() {
        return this.LIZLLL;
    }

    public final String getLabelNameLive() {
        return this.LJFF;
    }

    public final String getRecommendInfo() {
        return this.LIZIZ;
    }

    public final String getRequestId() {
        return this.LIZJ;
    }

    public final String getThreeDLogData() {
        return this.LJII;
    }

    public final String getTransitionTrackerData() {
        return this.LJI;
    }

    public final String getWhichAccount() {
        return this.LIZ;
    }

    public PDPPassThough() {
        this(null, null, null, null, null, null, null, null);
    }

    public PDPPassThough(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
    }
}
