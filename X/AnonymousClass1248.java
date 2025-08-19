package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1248, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1248 {

    @SerializedName("is_auto_login")
    public final Boolean LIZ;

    @SerializedName("is_first_login")
    public final Boolean LIZIZ;

    @SerializedName("is_success")
    public final Boolean LIZJ;

    @SerializedName("fail_status")
    public final Integer LIZLLL;

    @SerializedName("fail_msg")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1248)) {
            return false;
        }
        AnonymousClass1248 anonymousClass1248 = (AnonymousClass1248) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1248.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1248.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1248.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1248.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1248.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GPLoginEvent(isAutoLogin=");
        sb.append(this.LIZ);
        sb.append(", isFirstLogin=");
        sb.append(this.LIZIZ);
        sb.append(", isSuccess=");
        sb.append(this.LIZJ);
        sb.append(", errorCode=");
        sb.append(this.LIZLLL);
        sb.append(", errorMsg=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AnonymousClass1248() {
        this(Boolean.FALSE, Boolean.FALSE, Boolean.TRUE, 0, "");
    }

    public AnonymousClass1248(Boolean bool) {
        this(bool, Boolean.FALSE, Boolean.TRUE, 0, "");
    }

    public AnonymousClass1248(Boolean bool, Boolean bool2) {
        this(bool, bool2, Boolean.TRUE, 0, "");
    }

    public AnonymousClass1248(Boolean bool, Boolean bool2, Boolean bool3) {
        this(bool, bool2, bool3, 0, "");
    }

    public AnonymousClass1248(Boolean bool, Boolean bool2, Boolean bool3, Integer num) {
        this(bool, bool2, bool3, num, "");
    }

    public AnonymousClass1248(Boolean bool, Boolean bool2, Boolean bool3, Integer num, String str) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
        this.LIZLLL = num;
        this.LJ = str;
    }
}
