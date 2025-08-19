package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXI, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CXI {

    @SerializedName("share_list")
    public final List<C1843720xyB> LIZ;

    @SerializedName("activity_header_bg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CXI)) {
            return false;
        }
        C0CXI c0cxi = (C0CXI) obj;
        return Intrinsics.areEqual(this.LIZ, c0cxi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cxi.LIZIZ);
    }

    public final int hashCode() {
        List<C1843720xyB> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OutShareInfo(list=");
        sb.append(this.LIZ);
        sb.append(", headerBg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public final List<C1843720xyB> LIZIZ() {
        return this.LIZ;
    }

    public C0CXI() {
        this(null, null);
    }

    public C0CXI(List<C1843720xyB> list, String str) {
        this.LIZ = list;
        this.LIZIZ = str;
    }
}
