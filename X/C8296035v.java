package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.035v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8296035v {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("error_code_list")
    public final List<Integer> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8296035v)) {
            return false;
        }
        C8296035v c8296035v = (C8296035v) obj;
        return this.LIZ == c8296035v.LIZ && Intrinsics.areEqual(this.LIZIZ, c8296035v.LIZIZ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<Integer> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedRetryErrorCodeConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", errorCodeList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final List<Integer> LIZIZ() {
        return this.LIZIZ;
    }

    public C8296035v() {
        this(false, null);
    }

    public C8296035v(boolean z, List<Integer> list) {
        this.LIZ = z;
        this.LIZIZ = list;
    }
}
