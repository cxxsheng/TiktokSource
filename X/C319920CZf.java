package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319920CZf {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("size")
    public Integer LIZIZ;

    @SerializedName("white_list")
    public List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319920CZf)) {
            return false;
        }
        C319920CZf c319920CZf = (C319920CZf) obj;
        return Intrinsics.areEqual(this.LIZ, c319920CZf.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319920CZf.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319920CZf.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackerConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", size=");
        sb.append(this.LIZIZ);
        sb.append(", whiteList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZJ;
    }

    public C319920CZf() {
        this(null, null, null);
    }

    public C319920CZf(Boolean bool, Integer num, List<String> list) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = list;
    }
}
