package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0coi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030610coi {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030610coi)) {
            return false;
        }
        C1030610coi c1030610coi = (C1030610coi) obj;
        return Intrinsics.areEqual(this.LIZ, c1030610coi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1030610coi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030610coi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030610coi.LIZLLL) && Intrinsics.areEqual(this.LJ, c1030610coi.LJ) && Intrinsics.areEqual(this.LJFF, c1030610coi.LJFF);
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
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceInnerVideoRequest(pageName=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", ecomSceneId=");
        sb.append(this.LIZJ);
        sb.append(", ids=");
        sb.append(this.LIZLLL);
        sb.append(", idsWithPrefix=");
        sb.append(this.LJ);
        sb.append(", tracker=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1030610coi() {
        this(null, null, null, null, null, null);
    }

    public C1030610coi(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
