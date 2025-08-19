package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01f3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C429801f3 {

    @SerializedName("auth_flag")
    public final Long LIZ;

    @SerializedName("user_id")
    public final Long LIZIZ;

    @SerializedName("status_code")
    public final Integer LIZJ;

    @SerializedName("status_msg")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C429801f3)) {
            return false;
        }
        C429801f3 c429801f3 = (C429801f3) obj;
        return Intrinsics.areEqual(this.LIZ, c429801f3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c429801f3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c429801f3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c429801f3.LIZLLL);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZLLL;
        return iHashCode3 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AuthStatusResponseDTO(authFlag=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZJ);
        sb.append(", statusMsg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C429801f3() {
        this(0L, 0L, 0, "");
    }

    public C429801f3(Long l, Long l2, Integer num, String str) {
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = num;
        this.LIZLLL = str;
    }
}
