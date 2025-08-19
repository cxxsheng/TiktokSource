package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408300Fsv {

    @SerializedName("is_authorized")
    public final Boolean LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408300Fsv)) {
            return false;
        }
        C408300Fsv c408300Fsv = (C408300Fsv) obj;
        return Intrinsics.areEqual(this.LIZ, c408300Fsv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408300Fsv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408300Fsv.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AgreementConfirmResponse(isAuthorized=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C408300Fsv() {
        this(Boolean.FALSE, null, null);
    }

    public C408300Fsv(Boolean bool, Integer num, String str) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
