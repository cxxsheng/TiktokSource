package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084Y, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084Y {

    @SerializedName("cover_url")
    public final String LIZ;

    @SerializedName("schema")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084Y)) {
            return false;
        }
        C084Y c084y = (C084Y) obj;
        return Intrinsics.areEqual(this.LIZ, c084y.LIZ) && Intrinsics.areEqual(this.LIZIZ, c084y.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StaticCardSpecific(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", schema=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C084Y() {
        this(null, null);
    }

    public C084Y(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
