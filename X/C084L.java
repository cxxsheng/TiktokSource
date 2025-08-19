package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.084L, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C084L {

    @SerializedName("data")
    public final C21056086p LIZ;

    @SerializedName("message")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C084L)) {
            return false;
        }
        C084L c084l = (C084L) obj;
        return Intrinsics.areEqual(this.LIZ, c084l.LIZ) && Intrinsics.areEqual(this.LIZIZ, c084l.LIZIZ);
    }

    public final int hashCode() {
        C21056086p c21056086p = this.LIZ;
        int iHashCode = (c21056086p == null ? 0 : c21056086p.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TwiceResponse(twiceData=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C21056086p LIZ() {
        return this.LIZ;
    }

    public C084L() {
        this(null, "");
    }

    public C084L(C21056086p c21056086p, String str) {
        this.LIZ = c21056086p;
        this.LIZIZ = str;
    }
}
