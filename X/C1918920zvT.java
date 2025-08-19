package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918920zvT {

    @SerializedName("bar_req")
    public C1918930zvU LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1918920zvT) && Intrinsics.areEqual(this.LIZ, ((C1918920zvT) obj).LIZ);
    }

    public final int hashCode() {
        C1918930zvU c1918930zvU = this.LIZ;
        if (c1918930zvU == null) {
            return 0;
        }
        return c1918930zvU.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BarRequestBody(info=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1918920zvT() {
        this(null);
    }

    public final void LIZ(C1918930zvU c1918930zvU) {
        this.LIZ = c1918930zvU;
    }

    public C1918920zvT(C1918930zvU c1918930zvU) {
        this.LIZ = c1918930zvU;
    }
}
