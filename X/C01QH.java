package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01QH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01QH {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01QH)) {
            return false;
        }
        C01QH c01qh = (C01QH) obj;
        return this.LIZ == c01qh.LIZ && Intrinsics.areEqual(this.LIZIZ, c01qh.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AiProfileUpdateModelResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C01QH() {
        this(-1, null);
    }

    public C01QH(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
