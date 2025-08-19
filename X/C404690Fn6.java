package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fn6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404690Fn6 {

    @SerializedName("openResultCode")
    public final int LIZ;

    @SerializedName("count")
    public final int LIZIZ;

    @SerializedName("errorCode")
    public final Integer LIZJ;

    @SerializedName("errorMsg")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C404690Fn6)) {
            return false;
        }
        C404690Fn6 c404690Fn6 = (C404690Fn6) obj;
        return this.LIZ == c404690Fn6.LIZ && this.LIZIZ == c404690Fn6.LIZIZ && Intrinsics.areEqual(this.LIZJ, c404690Fn6.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c404690Fn6.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Data(openResultCode=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(", errorMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C404690Fn6() {
        this(0, 0, null, null);
    }

    public C404690Fn6(int i, int i2, Integer num, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = str;
    }
}
