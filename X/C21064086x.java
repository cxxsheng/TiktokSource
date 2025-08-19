package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.086x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21064086x {

    @SerializedName("has_set")
    public final Boolean LIZ;

    @SerializedName(MiPushMessage.KEY_DESC)
    public final String LIZIZ;

    @SerializedName("error_code")
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21064086x)) {
            return false;
        }
        C21064086x c21064086x = (C21064086x) obj;
        return Intrinsics.areEqual(this.LIZ, c21064086x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21064086x.LIZIZ) && this.LIZJ == c21064086x.LIZJ;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return ((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QueryUserPasswordSetStatusData(hasSet=");
        sb.append(this.LIZ);
        sb.append(", description=");
        sb.append(this.LIZIZ);
        sb.append(", errorCode=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZIZ() {
        return this.LIZ;
    }

    public C21064086x(Boolean bool, String str, int i) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = i;
    }
}
