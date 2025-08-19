package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01dh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C421401dh {

    @SerializedName("fatal_item_ids")
    public final List<Object> LIZ;

    @SerializedName("logid")
    public final String LIZIZ;

    @SerializedName("now")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C421401dh)) {
            return false;
        }
        C421401dh c421401dh = (C421401dh) obj;
        return Intrinsics.areEqual(this.LIZ, c421401dh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c421401dh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c421401dh.LIZJ);
    }

    public final int hashCode() {
        List<Object> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(itemIds=");
        sb.append(this.LIZ);
        sb.append(", logId=");
        sb.append(this.LIZIZ);
        sb.append(", now=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C421401dh() {
        this(null, null, null);
    }

    public C421401dh(List<? extends Object> list, String str, Long l) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = l;
    }
}
