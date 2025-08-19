package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01ed, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C427201ed {

    @SerializedName("StatusMessage")
    public final String LIZ;

    @SerializedName("StatusCode")
    public final Long LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C427201ed)) {
            return false;
        }
        C427201ed c427201ed = (C427201ed) obj;
        return Intrinsics.areEqual(this.LIZ, c427201ed.LIZ) && Intrinsics.areEqual(this.LIZIZ, c427201ed.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseResp(statusMessage=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C427201ed() {
        this(null, null);
    }

    public C427201ed(String str, Long l) {
        this.LIZ = str;
        this.LIZIZ = l;
    }
}
