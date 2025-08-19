package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.087D, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C087D {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("methods")
    public final String[] LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C087D)) {
            return false;
        }
        C087D c087d = (C087D) obj;
        return this.LIZ == c087d.LIZ && Intrinsics.areEqual(this.LIZIZ, c087d.LIZIZ);
    }

    public final int hashCode() {
        return ((this.LIZ ? 1231 : 1237) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ArrayIndexOOBConfig(enable=");
        sb.append(this.LIZ);
        sb.append(", methods=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final String[] LIZIZ() {
        return this.LIZIZ;
    }

    public C087D() {
        this(true, new String[]{""});
    }

    public C087D(boolean z, String[] methods) {
        Intrinsics.checkNotNullParameter(methods, "methods");
        this.LIZ = z;
        this.LIZIZ = methods;
    }
}
