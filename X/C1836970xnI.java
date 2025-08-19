package X;

import android.content.Context;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1836970xnI {
    public final Context LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final Integer LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Map<String, String> LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1836970xnI)) {
            return false;
        }
        C1836970xnI c1836970xnI = (C1836970xnI) obj;
        return Intrinsics.areEqual(this.LIZ, c1836970xnI.LIZ) && this.LIZIZ == c1836970xnI.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1836970xnI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1836970xnI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1836970xnI.LJ) && Intrinsics.areEqual(this.LJFF, c1836970xnI.LJFF) && Intrinsics.areEqual(this.LJI, c1836970xnI.LJI) && Intrinsics.areEqual(this.LJII, c1836970xnI.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1836970xnI.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1836970xnI.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1836970xnI.LJIIJ);
    }

    public final int hashCode() {
        Context context = this.LIZ;
        int iHashCode = (((context == null ? 0 : context.hashCode()) * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Map<String, String> map = this.LJIIJ;
        return iHashCode9 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        return "ShowImEnterGroupDialogParams(context=" + this.LIZ + ", secretType=" + this.LIZIZ + ", ticket=" + this.LIZJ + ", sourceType=" + this.LIZLLL + ", enterFrom=" + this.LJ + ", tokenType=" + this.LJFF + ", secUid=" + this.LJI + ", inflowType=" + this.LJII + ", groupApplyEnterMethod=" + this.LJIIIIZZ + ", groupApplyEnterFrom=" + this.LJIIIZ + ", groupApplyMobExt=" + this.LJIIJ + ')';
    }

    public C1836970xnI(Context context, int i, String str, Integer num, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, String> map) {
        this.LIZ = context;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = num;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = map;
    }
}
