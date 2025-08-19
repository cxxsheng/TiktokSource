package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Cz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2122208Cz {

    @SerializedName("cid")
    public final Long LIZ;

    @SerializedName("ad_id")
    public final Long LIZIZ;

    @SerializedName("item_ids")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2122208Cz)) {
            return false;
        }
        C2122208Cz c2122208Cz = (C2122208Cz) obj;
        return Intrinsics.areEqual(this.LIZ, c2122208Cz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2122208Cz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2122208Cz.LIZJ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractiveVideoRequestBody(cid=");
        sb.append(this.LIZ);
        sb.append(", adid=");
        sb.append(this.LIZIZ);
        sb.append(", itemIds=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2122208Cz() {
        this(null, null, null);
    }

    public C2122208Cz(Long l, Long l2, List<String> list) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = list;
    }
}
