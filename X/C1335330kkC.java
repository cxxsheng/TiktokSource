package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kkC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1335330kkC {

    @SerializedName("trends_name")
    public String LIZ;

    @SerializedName("trends_id")
    public Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1335330kkC)) {
            return false;
        }
        C1335330kkC c1335330kkC = (C1335330kkC) obj;
        return Intrinsics.areEqual(this.LIZ, c1335330kkC.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1335330kkC.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrendsInfoExt(trendsName=");
        sb.append(this.LIZ);
        sb.append(", trendsId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1335330kkC() {
        this(null, null);
    }

    public C1335330kkC(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
