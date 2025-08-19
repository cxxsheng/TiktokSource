package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OI, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OI {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OI)) {
            return false;
        }
        C01OI c01oi = (C01OI) obj;
        return this.LIZ == c01oi.LIZ && Intrinsics.areEqual(this.LIZIZ, c01oi.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PastMemoryShowRecordResponse(status_code=");
        sb.append(this.LIZ);
        sb.append(", status_msg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public C01OI() {
        this(-1, null);
    }

    public C01OI(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
