package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918790zvG {

    @SerializedName("out_cover_custom_cache")
    public final String LIZ;

    @SerializedName("detail_cover_custom_cache")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918790zvG)) {
            return false;
        }
        C1918790zvG c1918790zvG = (C1918790zvG) obj;
        return Intrinsics.areEqual(this.LIZ, c1918790zvG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918790zvG.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoverCachePreloadConfig(outCoverCustomCache=");
        sb.append(this.LIZ);
        sb.append(", detailCoverCustomCache=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1918790zvG() {
        this(null, null);
    }

    public C1918790zvG(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
