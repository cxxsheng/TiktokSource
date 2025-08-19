package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m1G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1384350m1G {

    @SerializedName("exp_info")
    public final Integer LIZ;

    @SerializedName("address_book_access")
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1384350m1G)) {
            return false;
        }
        C1384350m1G c1384350m1G = (C1384350m1G) obj;
        return Intrinsics.areEqual(this.LIZ, c1384350m1G.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1384350m1G.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrangerBizInfo(expInfo=");
        sb.append(this.LIZ);
        sb.append(", addressBookAccess=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1384350m1G() {
        this(null, null);
    }

    public C1384350m1G(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
