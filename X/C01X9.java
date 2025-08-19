package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01X9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01X9 {

    @SerializedName("card_type")
    public final Integer LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01X9)) {
            return false;
        }
        C01X9 c01x9 = (C01X9) obj;
        return Intrinsics.areEqual(this.LIZ, c01x9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01x9.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MallCardImpression(cardType=");
        sb.append(this.LIZ);
        sb.append(", id=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01X9() {
        this(null, null);
    }

    public C01X9(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
