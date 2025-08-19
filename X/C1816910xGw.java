package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xGw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1816910xGw {
    public static final /* synthetic */ int LJIIIZ = 0;

    @SerializedName("r:voip_entrance")
    public String LIZ;

    @SerializedName("r:share_small_window")
    public String LIZIZ;

    @SerializedName("r:mic_status")
    public String LIZJ;

    @SerializedName("r:from_page")
    public String LIZLLL;

    @SerializedName("r:use_voip_send_message")
    public String LJ;

    @SerializedName("r:is_new_conv")
    public String LJFF;

    @SerializedName("r:together_webcast_room_id")
    public String LJI;

    @SerializedName("r:voip_invoke_source")
    public String LJII;

    @SerializedName("r:ab_param")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1816910xGw)) {
            return false;
        }
        C1816910xGw c1816910xGw = (C1816910xGw) obj;
        return Intrinsics.areEqual(this.LIZ, c1816910xGw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1816910xGw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1816910xGw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1816910xGw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1816910xGw.LJ) && Intrinsics.areEqual(this.LJFF, c1816910xGw.LJFF) && Intrinsics.areEqual(this.LJI, c1816910xGw.LJI) && Intrinsics.areEqual(this.LJII, c1816910xGw.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1816910xGw.LJIIIIZZ);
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
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        return iHashCode8 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("XrRoomExt(voip_entrance=");
        sb.append(this.LIZ);
        sb.append(", share_small_window=");
        sb.append(this.LIZIZ);
        sb.append(", mic_on=");
        sb.append(this.LIZJ);
        sb.append(", fromPage=");
        sb.append(this.LIZLLL);
        sb.append(", useRTMSendMsg=");
        sb.append(this.LJ);
        sb.append(", is_new_conv=");
        sb.append(this.LJFF);
        sb.append(", together_room_id=");
        sb.append(this.LJI);
        sb.append(", invoke_source=");
        sb.append(this.LJII);
        sb.append(", room_ab=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJIIIIZZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final String LJII() {
        return this.LJFF;
    }

    public C1816910xGw() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C1816910xGw(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
    }
}
