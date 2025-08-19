package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.music.service.Copyright;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l5O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1348470l5O {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final Copyright LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1348470l5O)) {
            return false;
        }
        C1348470l5O c1348470l5O = (C1348470l5O) obj;
        return Intrinsics.areEqual(this.LIZ, c1348470l5O.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1348470l5O.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1348470l5O.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1348470l5O.LIZLLL) && Intrinsics.areEqual(this.LJ, c1348470l5O.LJ) && Intrinsics.areEqual(this.LJFF, c1348470l5O.LJFF) && Intrinsics.areEqual(this.LJI, c1348470l5O.LJI) && this.LJII == c1348470l5O.LJII;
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
        Copyright copyright = this.LJII;
        return iHashCode7 + (copyright != null ? copyright.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EventShowParams(musicId=");
        sb.append(this.LIZ);
        sb.append(", musicOwnerId=");
        sb.append(this.LIZIZ);
        sb.append(", songId=");
        sb.append(this.LIZJ);
        sb.append(", groupId=");
        sb.append(this.LIZLLL);
        sb.append(", authorId=");
        sb.append(this.LJ);
        sb.append(", eventFrom=");
        sb.append(this.LJFF);
        sb.append(", enterMethod=");
        sb.append(this.LJI);
        sb.append(", copyright=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1348470l5O() {
        this("", "", "", "", "", "", "", null);
    }

    public C1348470l5O(String str, String str2, String str3, String str4, String str5, String str6, String str7, Copyright copyright) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = copyright;
    }
}
