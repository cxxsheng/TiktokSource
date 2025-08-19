package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OE, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OE {

    @SerializedName("status_code")
    public final Integer LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OE)) {
            return false;
        }
        C01OE c01oe = (C01OE) obj;
        return Intrinsics.areEqual(this.LIZ, c01oe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01oe.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrendsReturn(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01OE() {
        this(null, null);
    }

    public C01OE(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
