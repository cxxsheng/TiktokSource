package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319260CWr {

    @SerializedName("amount_num")
    public final Integer LIZ;

    @SerializedName("text")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319260CWr)) {
            return false;
        }
        C319260CWr c319260CWr = (C319260CWr) obj;
        return Intrinsics.areEqual(this.LIZ, c319260CWr.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319260CWr.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPackToast(amountNum=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C319260CWr() {
        this(null, null);
    }

    public C319260CWr(Integer num, String str) {
        this.LIZ = num;
        this.LIZIZ = str;
    }
}
