package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.093v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C23532093v {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("nick_name")
    public final String LIZIZ;

    @SerializedName("desc")
    public final String LIZJ;

    @SerializedName("avatar")
    public final String LIZLLL;

    @SerializedName("identity")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("enter_text")
    public final String LJI;

    @SerializedName("bdp_log_extra")
    public final Map<String, String> LJII;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C23532093v)) {
            return false;
        }
        C23532093v c23532093v = (C23532093v) obj;
        return Intrinsics.areEqual(this.LIZ, c23532093v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c23532093v.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c23532093v.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c23532093v.LIZLLL) && Intrinsics.areEqual(this.LJ, c23532093v.LJ) && Intrinsics.areEqual(this.LJFF, c23532093v.LJFF) && Intrinsics.areEqual(this.LJI, c23532093v.LJI) && Intrinsics.areEqual(this.LJII, c23532093v.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c23532093v.LJIIIIZZ);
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
        Map<String, String> map = this.LJII;
        int iHashCode8 = (iHashCode7 + (map == null ? 0 : map.hashCode())) * 31;
        Map<String, String> map2 = this.LJIIIIZZ;
        return iHashCode8 + (map2 != null ? map2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PrivateMsgEntranceInfo(text=");
        sb.append(this.LIZ);
        sb.append(", nickName=");
        sb.append(this.LIZIZ);
        sb.append(", desc=");
        sb.append(this.LIZJ);
        sb.append(", avatar=");
        sb.append(this.LIZLLL);
        sb.append(", identity=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", enterText=");
        sb.append(this.LJI);
        sb.append(", bdpLogExtra=");
        sb.append(this.LJII);
        sb.append(", extra=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LJI;
    }

    public final Map<String, String> LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public C23532093v() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C23532093v(String str, String str2, String str3, String str4, String str5, String str6, String str7, Map<String, String> map, Map<String, String> map2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = map;
        this.LJIIIIZZ = map2;
    }
}
