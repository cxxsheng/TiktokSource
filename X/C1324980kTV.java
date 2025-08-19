package X;

import android.app.Activity;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kTV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1324980kTV {
    public final String LIZ;
    public final Activity LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final Map<String, String> LJIIIIZZ;
    public final String LJIIIZ;
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1324980kTV)) {
            return false;
        }
        C1324980kTV c1324980kTV = (C1324980kTV) obj;
        return Intrinsics.areEqual(this.LIZ, c1324980kTV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1324980kTV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1324980kTV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1324980kTV.LIZLLL) && Intrinsics.areEqual(this.LJ, c1324980kTV.LJ) && Intrinsics.areEqual(this.LJFF, c1324980kTV.LJFF) && Intrinsics.areEqual(this.LJI, c1324980kTV.LJI) && Intrinsics.areEqual(this.LJII, c1324980kTV.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1324980kTV.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1324980kTV.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1324980kTV.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Activity activity = this.LIZIZ;
        int iHashCode2 = (iHashCode + (activity == null ? 0 : activity.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (map == null ? 0 : map.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        return iHashCode10 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "JumpToLvRequest(serverSchema=" + this.LIZ + ", activity=" + this.LIZIZ + ", templateId=" + this.LIZJ + ", awemeId=" + this.LIZLLL + ", topicId=" + this.LJ + ", scene=" + this.LJFF + ", enterFrom=" + this.LJI + ", callbackJson=" + this.LJII + ", extra=" + this.LJIIIIZZ + ", trendsId=" + this.LJIIIZ + ", shootEnterMethod=" + this.LJIIJ + ')';
    }

    public /* synthetic */ C1324980kTV(String str, Activity activity, String str2, String str3, String str4, String str5, String str6, String str7, Map map) {
        this(str, activity, str2, str3, str4, str5, str6, str7, map, null, null);
    }

    public C1324980kTV(String str, Activity activity, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, String> map, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = activity;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
        this.LJII = str7;
        this.LJIIIIZZ = map;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
    }
}
