package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.166g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C207623166g {

    @SerializedName("next_page")
    public int LIZ;

    @SerializedName("aweme_struct")
    public List<String> LIZIZ;

    @SerializedName("has_more")
    public Boolean LIZJ;

    @SerializedName("total_count")
    public int LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C207623166g)) {
            return false;
        }
        C207623166g c207623166g = (C207623166g) obj;
        return this.LIZ == c207623166g.LIZ && Intrinsics.areEqual(this.LIZIZ, c207623166g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c207623166g.LIZJ) && this.LIZLLL == c207623166g.LIZLLL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        return ((iHashCode + (bool != null ? bool.hashCode() : 0)) * 31) + this.LIZLLL;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoPageStruct(nextPage=");
        sb.append(this.LIZ);
        sb.append(", videoInfo=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", totalCount=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C207623166g() {
        this(0, null, null, 0);
    }

    public C207623166g(int i, List<String> list, Boolean bool, int i2) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = bool;
        this.LIZLLL = i2;
    }
}
