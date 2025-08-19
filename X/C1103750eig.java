package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103750eig {

    @SerializedName("toast")
    public final String LIZ;

    @SerializedName("frequency")
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1103750eig)) {
            return false;
        }
        C1103750eig c1103750eig = (C1103750eig) obj;
        return Intrinsics.areEqual(this.LIZ, c1103750eig.LIZ) && this.LIZIZ == c1103750eig.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActionToast(toast=");
        sb.append(this.LIZ);
        sb.append(", frequency=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZIZ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public C1103750eig() {
        this(null, 1);
    }

    public C1103750eig(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
