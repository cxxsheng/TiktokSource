package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.029D, reason: invalid class name */
/* loaded from: classes.dex */
public final class C029D {

    @SerializedName("ad_config_list")
    public List<C1695530u7A> LIZ;

    @SerializedName("has_more")
    public Boolean LIZIZ;

    @SerializedName("cursor")
    public Long LIZJ;

    @SerializedName("err_code")
    public Integer LIZLLL;

    @SerializedName("err_msg")
    public String LJ;

    @SerializedName("log_id")
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C029D)) {
            return false;
        }
        C029D c029d = (C029D) obj;
        return Intrinsics.areEqual(this.LIZ, c029d.LIZ) && Intrinsics.areEqual(this.LIZIZ, c029d.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c029d.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c029d.LIZLLL) && Intrinsics.areEqual(this.LJ, c029d.LJ) && Intrinsics.areEqual(this.LJFF, c029d.LJFF);
    }

    public final int hashCode() {
        List<C1695530u7A> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        return iHashCode5 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GetSendAwardConfigV2(awardConfigList=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", cursor=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", errMsg=");
        sb.append(this.LJ);
        sb.append(", logID=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C1695530u7A> LIZ() {
        return this.LIZ;
    }

    public final Long LIZIZ() {
        return this.LIZJ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final Boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C029D() {
        this(null, null, null, null, null, null);
    }

    public C029D(List<C1695530u7A> list, Boolean bool, Long l, Integer num, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = bool;
        this.LIZJ = l;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = str2;
    }
}
