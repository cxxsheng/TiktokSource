package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966640b9X {

    @SerializedName("schemes")
    public final String[] LIZ;

    @SerializedName("schemasV2")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966640b9X)) {
            return false;
        }
        C966640b9X c966640b9X = (C966640b9X) obj;
        return Intrinsics.areEqual(this.LIZ, c966640b9X.LIZ) && Intrinsics.areEqual(this.LIZIZ, c966640b9X.LIZIZ);
    }

    public final int hashCode() {
        String[] strArr = this.LIZ;
        int iHashCode = (strArr == null ? 0 : Arrays.hashCode(strArr)) * 31;
        String[] strArr2 = this.LIZIZ;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TripGoodsDetailPreloadStrategy(schemes=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", schemasV2=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZ;
    }

    public C966640b9X() {
        this(null, null);
    }

    public C966640b9X(String[] strArr, String[] strArr2) {
        this.LIZ = strArr;
        this.LIZIZ = strArr2;
    }
}
