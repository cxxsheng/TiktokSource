package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.021J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C021J {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("scroll_interval")
    public final Integer LIZIZ;

    @SerializedName("items")
    public final List<Object> LIZJ;

    @SerializedName("is_show_dot")
    public final int LIZLLL;

    @SerializedName("type")
    public final int LJ;

    @SerializedName("show_name")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C021J)) {
            return false;
        }
        C021J c021j = (C021J) obj;
        return Intrinsics.areEqual(this.LIZ, c021j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c021j.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c021j.LIZJ) && this.LIZLLL == c021j.LIZLLL && this.LJ == c021j.LJ && Intrinsics.areEqual(this.LJFF, c021j.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<Object> list = this.LIZJ;
        int iHashCode3 = (((((iHashCode2 + (list == null ? 0 : list.hashCode())) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str2 = this.LJFF;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NearbyLifeCardBillboard(title=");
        sb.append(this.LIZ);
        sb.append(", scrollInterval=");
        sb.append(this.LIZIZ);
        sb.append(", items=");
        sb.append(this.LIZJ);
        sb.append(", isShowDot=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(", showName=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Object> LIZ() {
        return this.LIZJ;
    }

    public C021J() {
        this(null, null, null, 0, 0, "");
    }

    public C021J(String str, Integer num, List<Object> list, int i, int i2, String str2) {
        this.LIZ = str;
        this.LIZIZ = num;
        this.LIZJ = list;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = str2;
    }
}
