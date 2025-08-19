package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0L8S, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0L8S {

    @SerializedName("item_id")
    public final Long LIZ;

    @SerializedName("cover_uri")
    public final String LIZIZ;

    @SerializedName("cover_height")
    public final Long LIZJ;

    @SerializedName("cover_width")
    public final Long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0L8S)) {
            return false;
        }
        C0L8S c0l8s = (C0L8S) obj;
        return Intrinsics.areEqual(this.LIZ, c0l8s.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0l8s.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0l8s.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0l8s.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        return iHashCode3 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateCoverOptimizationBody(itemId=");
        sb.append(this.LIZ);
        sb.append(", coverUri=");
        sb.append(this.LIZIZ);
        sb.append(", coverHeight=");
        sb.append(this.LIZJ);
        sb.append(", coverWidth=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0L8S() {
        this(null, null, null, null);
    }

    public C0L8S(Long l, String str, Long l2, Long l3) {
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = l2;
        this.LIZLLL = l3;
    }
}
