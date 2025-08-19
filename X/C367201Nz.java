package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C367201Nz {

    @SerializedName("code")
    public final Integer LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C367201Nz)) {
            return false;
        }
        C367201Nz c367201Nz = (C367201Nz) obj;
        return Intrinsics.areEqual(this.LIZ, c367201Nz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c367201Nz.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CoinTaskResult(code=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C367201Nz() {
        this(null, null);
    }

    public C367201Nz(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
