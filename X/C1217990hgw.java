package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hgw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1217990hgw {

    @SerializedName("react_id")
    public final String LIZ;

    @SerializedName("aweme_id")
    public final String LIZIZ;
    public final Integer LIZJ;

    @SerializedName("enter_from")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    @SerializedName("new_log_extra")
    public final C1218000hgx LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1217990hgw)) {
            return false;
        }
        C1217990hgw c1217990hgw = (C1217990hgw) obj;
        return Intrinsics.areEqual(this.LIZ, c1217990hgw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1217990hgw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1217990hgw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1217990hgw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1217990hgw.LJ) && Intrinsics.areEqual(this.LJFF, c1217990hgw.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C1218000hgx c1218000hgx = this.LJFF;
        return iHashCode5 + (c1218000hgx != null ? c1218000hgx.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OpenAwemeParams(reactId=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(", initIndex=");
        sb.append(this.LIZJ);
        sb.append(", enterFrom=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", searchParams=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1217990hgw() {
        this(null, null, 0, "search_middle_page", null, null);
    }

    public C1217990hgw(String str, String str2, Integer num, String str3, String str4, C1218000hgx c1218000hgx) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = num;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = c1218000hgx;
    }
}
