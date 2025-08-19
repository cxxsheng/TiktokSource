package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01XZ, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01XZ {

    @SerializedName("code")
    public final int LIZ;

    @SerializedName("msg")
    public final String LIZIZ;

    @SerializedName("data")
    public final C427501eg LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01XZ)) {
            return false;
        }
        C01XZ c01xz = (C01XZ) obj;
        return this.LIZ == c01xz.LIZ && Intrinsics.areEqual(this.LIZIZ, c01xz.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01xz.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LVTaskResponseWrapper(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C427501eg LIZ() {
        return this.LIZJ;
    }

    public C01XZ(int i, String str, C427501eg data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = data;
    }
}
