package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XA {

    @SerializedName("type")
    public final Integer LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XA)) {
            return false;
        }
        C01XA c01xa = (C01XA) obj;
        return Intrinsics.areEqual(this.LIZ, c01xa.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01xa.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImpressionFeedItem(type=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01XA() {
        this(null, null);
    }

    public C01XA(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
