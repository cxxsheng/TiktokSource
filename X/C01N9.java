package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01N9, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01N9 {

    @SerializedName("exp_list")
    public final List<C647602Xv> LIZ;

    @SerializedName("op_list")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01N9)) {
            return false;
        }
        C01N9 c01n9 = (C01N9) obj;
        return Intrinsics.areEqual(this.LIZ, c01n9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c01n9.LIZIZ);
    }

    public final int hashCode() {
        List<C647602Xv> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FilterExpressionsWithOp(expList=");
        sb.append(this.LIZ);
        sb.append(", opList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C647602Xv> LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C01N9(List<C647602Xv> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
