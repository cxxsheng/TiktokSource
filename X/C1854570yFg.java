package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yFg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854570yFg {

    @SerializedName("self_send_title")
    public final String LIZ;

    @SerializedName("peer_send_title")
    public final String LIZIZ;

    @SerializedName("self_send_subtitle")
    public final String LIZJ;

    @SerializedName("peer_send_subtitle")
    public final String LIZLLL;

    @SerializedName("self_send_btn")
    public final String LJ;

    @SerializedName("peer_send_btn")
    public final String LJFF;

    @SerializedName("self_sub_title_schema")
    public final String LJI;

    @SerializedName("peer_sub_title_schema")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1854570yFg)) {
            return false;
        }
        C1854570yFg c1854570yFg = (C1854570yFg) obj;
        return Intrinsics.areEqual(this.LIZ, c1854570yFg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1854570yFg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1854570yFg.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1854570yFg.LIZLLL) && Intrinsics.areEqual(this.LJ, c1854570yFg.LJ) && Intrinsics.areEqual(this.LJFF, c1854570yFg.LJFF) && Intrinsics.areEqual(this.LJI, c1854570yFg.LJI) && Intrinsics.areEqual(this.LJII, c1854570yFg.LJII);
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
        sb.append("IMSinglgIncentiveCardItem(selfSendTitle=");
        sb.append(this.LIZ);
        sb.append(", peerSendTitle=");
        sb.append(this.LIZIZ);
        sb.append(", selfSendSubTitle=");
        sb.append(this.LIZJ);
        sb.append(", peerSendSubTitle=");
        sb.append(this.LIZLLL);
        sb.append(", selfSendBtn=");
        sb.append(this.LJ);
        sb.append(", peerSendBtn=");
        sb.append(this.LJFF);
        sb.append(", selfSubTitleSchema=");
        sb.append(this.LJI);
        sb.append(", peerSubTitleSchema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public C1854570yFg() {
        this(null, null, null, null, null, null, null, null);
    }

    public C1854570yFg(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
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
