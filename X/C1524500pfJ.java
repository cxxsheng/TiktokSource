package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524500pfJ {

    @SerializedName("expr")
    public final String LIZ;

    @SerializedName("expr_md5")
    public final String LIZIZ;

    @SerializedName("b_md5")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524500pfJ)) {
            return false;
        }
        C1524500pfJ c1524500pfJ = (C1524500pfJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1524500pfJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1524500pfJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1524500pfJ.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StrategyRuleInfo(expr=");
        sb.append(this.LIZ);
        sb.append(", exprMd5=");
        sb.append(this.LIZIZ);
        sb.append(", byteCodeMd5=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C1524500pfJ() {
        this(null, null, null);
    }

    public C1524500pfJ(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
