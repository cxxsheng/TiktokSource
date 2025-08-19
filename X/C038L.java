package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.038L, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C038L {

    @SerializedName("aweme_detail_guide_schema")
    public final String LIZ;

    @SerializedName("pkg_list")
    public final C038K LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C038L)) {
            return false;
        }
        C038L c038l = (C038L) obj;
        return Intrinsics.areEqual(this.LIZ, c038l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c038l.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C038K c038k = this.LIZIZ;
        return iHashCode + (c038k != null ? c038k.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SearchAppURIData(uri=");
        sb.append(this.LIZ);
        sb.append(", pkgData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C038K LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C038L() {
        this(null, null);
    }

    public C038L(String str, C038K c038k) {
        this.LIZ = str;
        this.LIZIZ = c038k;
    }
}
