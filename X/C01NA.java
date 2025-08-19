package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NA, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NA {

    @SerializedName("need_pull")
    public final boolean LIZ;

    @SerializedName("cell_types")
    public final List<String> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01NA)) {
            return false;
        }
        C01NA c01na = (C01NA) obj;
        return this.LIZ == c01na.LIZ && Intrinsics.areEqual(this.LIZIZ, c01na.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<String> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizCellInfoRequestBody(needPull=");
        sb.append(this.LIZ);
        sb.append(", cellTypes=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NA() {
        this(false, null);
    }

    public C01NA(boolean z, List<String> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
