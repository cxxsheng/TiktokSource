package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16PD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16PD {

    @SerializedName("mall")
    public final C787970Uoq[] LIZ;

    @SerializedName("poi")
    public final C787970Uoq[] LIZIZ;

    @SerializedName("goodsDetail")
    public final C787970Uoq[] LIZJ;

    @SerializedName("confirmOrderPage")
    public final C787970Uoq[] LIZLLL;

    @SerializedName("tradeOrderDetail")
    public final C787970Uoq[] LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16PD)) {
            return false;
        }
        C16PD c16pd = (C16PD) obj;
        return Intrinsics.areEqual(this.LIZ, c16pd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16pd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16pd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c16pd.LIZLLL) && Intrinsics.areEqual(this.LJ, c16pd.LJ);
    }

    public final int hashCode() {
        C787970Uoq[] c787970UoqArr = this.LIZ;
        int iHashCode = (c787970UoqArr == null ? 0 : Arrays.hashCode(c787970UoqArr)) * 31;
        C787970Uoq[] c787970UoqArr2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c787970UoqArr2 == null ? 0 : Arrays.hashCode(c787970UoqArr2))) * 31;
        C787970Uoq[] c787970UoqArr3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c787970UoqArr3 == null ? 0 : Arrays.hashCode(c787970UoqArr3))) * 31;
        C787970Uoq[] c787970UoqArr4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c787970UoqArr4 == null ? 0 : Arrays.hashCode(c787970UoqArr4))) * 31;
        C787970Uoq[] c787970UoqArr5 = this.LJ;
        return iHashCode4 + (c787970UoqArr5 != null ? Arrays.hashCode(c787970UoqArr5) : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OptStrategy(mall=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", poi=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(", goodsDetail=");
        sb.append(Arrays.toString(this.LIZJ));
        sb.append(", confirmOrderPage=");
        sb.append(Arrays.toString(this.LIZLLL));
        sb.append(", tradeOrderDetail=");
        sb.append(Arrays.toString(this.LJ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C787970Uoq[] LIZ() {
        return this.LIZLLL;
    }

    public final C787970Uoq[] LIZIZ() {
        return this.LIZJ;
    }

    public final C787970Uoq[] LIZJ() {
        return this.LIZ;
    }

    public final C787970Uoq[] LIZLLL() {
        return this.LIZIZ;
    }

    public final C787970Uoq[] LJ() {
        return this.LJ;
    }

    public C16PD() {
        this(null, null, null, null, null);
    }

    public C16PD(C787970Uoq[] c787970UoqArr, C787970Uoq[] c787970UoqArr2, C787970Uoq[] c787970UoqArr3, C787970Uoq[] c787970UoqArr4, C787970Uoq[] c787970UoqArr5) {
        this.LIZ = c787970UoqArr;
        this.LIZIZ = c787970UoqArr2;
        this.LIZJ = c787970UoqArr3;
        this.LIZLLL = c787970UoqArr4;
        this.LJ = c787970UoqArr5;
    }
}
