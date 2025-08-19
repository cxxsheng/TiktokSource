package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966890b9w {

    @SerializedName("lru_max_size")
    public final Integer LIZ;

    @SerializedName("activities")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966890b9w)) {
            return false;
        }
        C966890b9w c966890b9w = (C966890b9w) obj;
        return Intrinsics.areEqual(this.LIZ, c966890b9w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966890b9w.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String[] strArr = this.LIZIZ;
        return iHashCode + (strArr != null ? Arrays.hashCode(strArr) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodsDetailPreloadStrategy(lruMaxSize=");
        sb.append(this.LIZ);
        sb.append(", activities=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public C966890b9w() {
        this(1, new String[0]);
    }

    public C966890b9w(Integer num, String[] strArr) {
        this.LIZ = num;
        this.LIZIZ = strArr;
    }
}
