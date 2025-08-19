package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Os, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C369101Os {

    @SerializedName("status")
    public final String LIZ;

    @SerializedName("data")
    public final List<C289450BGa> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C369101Os)) {
            return false;
        }
        C369101Os c369101Os = (C369101Os) obj;
        return Intrinsics.areEqual(this.LIZ, c369101Os.LIZ) && Intrinsics.areEqual(this.LIZIZ, c369101Os.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<C289450BGa> list = this.LIZIZ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdReportResponse(status=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C289450BGa> LIZ() {
        return this.LIZIZ;
    }

    public C369101Os() {
        this(null, null);
    }

    public C369101Os(String str, List<C289450BGa> list) {
        this.LIZ = str;
        this.LIZIZ = list;
    }
}
