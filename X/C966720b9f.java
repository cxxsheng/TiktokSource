package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b9f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966720b9f {

    @SerializedName("pre_goods_detail")
    public final boolean LIZ;

    @SerializedName("within_goods_detail")
    public final boolean LIZIZ;

    @SerializedName("schemes")
    public final String[] LIZJ;

    @SerializedName("pre_schemes")
    public final String[] LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C966720b9f)) {
            return false;
        }
        C966720b9f c966720b9f = (C966720b9f) obj;
        return this.LIZ == c966720b9f.LIZ && this.LIZIZ == c966720b9f.LIZIZ && Intrinsics.areEqual(this.LIZJ, c966720b9f.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c966720b9f.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        String[] strArr = this.LIZJ;
        int iHashCode = (i + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.LIZLLL;
        return iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeliverGoodsDetailPreloadStrategy(preGoodsDetail=");
        sb.append(this.LIZ);
        sb.append(", withinGoodsDetail=");
        sb.append(this.LIZIZ);
        sb.append(", schemes=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", preSchemes=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String[] LIZ() {
        return this.LIZJ;
    }

    public C966720b9f() {
        this(false, false, null, null);
    }

    public C966720b9f(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = strArr;
        this.LIZLLL = strArr2;
    }
}
