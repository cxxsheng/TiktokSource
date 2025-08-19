package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OH, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OH {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OH)) {
            return false;
        }
        C01OH c01oh = (C01OH) obj;
        return this.LIZ == c01oh.LIZ && Intrinsics.areEqual(this.LIZIZ, c01oh.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C01OH() {
        this(-1, null);
    }

    public C01OH(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
