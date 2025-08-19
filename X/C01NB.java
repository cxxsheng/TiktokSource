package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01NB, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01NB {

    @SerializedName("get_cell_info_list_req_body")
    public final C01NA LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C01NB) && Intrinsics.areEqual(this.LIZ, ((C01NB) obj).LIZ);
    }

    public final int hashCode() {
        C01NA c01na = this.LIZ;
        if (c01na == null) {
            return 0;
        }
        return c01na.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BizCellInfoRequest(cellInfoList=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01NB() {
        this(null);
    }

    public C01NB(C01NA c01na) {
        this.LIZ = c01na;
    }
}
