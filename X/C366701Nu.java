package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Nu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C366701Nu {

    @SerializedName("promotion_type")
    public final Integer LIZ;

    @SerializedName("data")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C366701Nu)) {
            return false;
        }
        C366701Nu c366701Nu = (C366701Nu) obj;
        return Intrinsics.areEqual(this.LIZ, c366701Nu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c366701Nu.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PromotionHeaderInfoDTO(promotionType=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C366701Nu() {
        this(null, null);
    }

    public C366701Nu(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
