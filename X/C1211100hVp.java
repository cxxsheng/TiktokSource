package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hVp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211100hVp {

    @SerializedName("search_keyword")
    public final String LIZ;

    @SerializedName("search_id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1211100hVp)) {
            return false;
        }
        C1211100hVp c1211100hVp = (C1211100hVp) obj;
        return Intrinsics.areEqual(this.LIZ, c1211100hVp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1211100hVp.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchParams(searchKeyword=");
        sb.append(this.LIZ);
        sb.append(", searchId=");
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

    public C1211100hVp() {
        this(null, null);
    }

    public C1211100hVp(String str) {
        this(str, null);
    }

    public C1211100hVp(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
