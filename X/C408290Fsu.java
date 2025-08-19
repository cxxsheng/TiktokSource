package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408290Fsu {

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
        if (!(obj instanceof C408290Fsu)) {
            return false;
        }
        C408290Fsu c408290Fsu = (C408290Fsu) obj;
        return Intrinsics.areEqual(this.LIZ, c408290Fsu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408290Fsu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c408290Fsu.LIZJ);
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

    public C408290Fsu() {
        this(Boolean.FALSE, null, null);
    }

    public C408290Fsu(Boolean bool, Integer num, String str) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
