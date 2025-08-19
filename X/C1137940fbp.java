package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fbp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1137940fbp {

    @SerializedName("redirect_task_key")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    @SerializedName("expand_scene")
    public final String LIZJ;

    @SerializedName("lucky_bag_scene")
    public final String LIZLLL;

    @SerializedName("redirect_task_id")
    public final Integer LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final Map<String, String> LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1137940fbp)) {
            return false;
        }
        C1137940fbp c1137940fbp = (C1137940fbp) obj;
        return Intrinsics.areEqual(this.LIZ, c1137940fbp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1137940fbp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1137940fbp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1137940fbp.LIZLLL) && Intrinsics.areEqual(this.LJ, c1137940fbp.LJ) && Intrinsics.areEqual(this.LJFF, c1137940fbp.LJFF);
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
        Integer num = this.LJ;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Map<String, String> map = this.LJFF;
        return iHashCode5 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Jump(redirectTaskKey=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(", expandScene=");
        sb.append(this.LIZJ);
        sb.append(", luckyBagScene=");
        sb.append(this.LIZLLL);
        sb.append(", redirectTaskId=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Map<String, String> LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZLLL;
    }

    public final Integer LIZLLL() {
        return this.LJ;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZIZ;
    }

    public C1137940fbp() {
        this(null, null, null, null, null, null);
    }

    public C1137940fbp(String str, String str2, String str3, String str4, Integer num, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = num;
        this.LJFF = map;
    }
}
