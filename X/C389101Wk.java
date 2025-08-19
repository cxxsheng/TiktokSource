package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Wk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C389101Wk {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("resource_status")
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C389101Wk)) {
            return false;
        }
        C389101Wk c389101Wk = (C389101Wk) obj;
        return this.LIZ == c389101Wk.LIZ && Intrinsics.areEqual(this.LIZIZ, c389101Wk.LIZIZ) && this.LIZJ == c389101Wk.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryCouponResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", resStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZJ;
    }

    public C389101Wk() {
        this(-1, null, -1);
    }

    public C389101Wk(int i, String str, int i2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
    }
}
