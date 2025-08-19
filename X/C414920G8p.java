package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G8p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C414920G8p {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("is_show")
    public final Boolean LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    @SerializedName("sub_title")
    public final String LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C414920G8p)) {
            return false;
        }
        C414920G8p c414920G8p = (C414920G8p) obj;
        return this.LIZ == c414920G8p.LIZ && Intrinsics.areEqual(this.LIZIZ, c414920G8p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c414920G8p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c414920G8p.LIZLLL) && Intrinsics.areEqual(this.LJ, c414920G8p.LJ) && Intrinsics.areEqual(this.LJFF, c414920G8p.LJFF) && Intrinsics.areEqual(this.LJI, c414920G8p.LJI);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CooperationItemResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", isShow=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
        sb.append(", subtitle=");
        sb.append(this.LJ);
        sb.append(", schema=");
        sb.append(this.LJFF);
        sb.append(", extra=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZJ;
    }

    public C414920G8p() {
        this(0, null, Boolean.FALSE, null, null, null, null);
    }

    public C414920G8p(int i, String str, Boolean bool, String str2, String str3, String str4, String str5) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = bool;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
    }
}
