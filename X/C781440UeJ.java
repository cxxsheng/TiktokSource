package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C781440UeJ {

    @SerializedName("expression")
    public final C0UY5 LIZ;

    @SerializedName("strategy")
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C781440UeJ)) {
            return false;
        }
        C781440UeJ c781440UeJ = (C781440UeJ) obj;
        return Intrinsics.areEqual(this.LIZ, c781440UeJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c781440UeJ.LIZIZ);
    }

    public final int hashCode() {
        C0UY5 c0uy5 = this.LIZ;
        int iHashCode = (c0uy5 == null ? 0 : c0uy5.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AtomicTaskRunExpression(expression=");
        sb.append(this.LIZ);
        sb.append(", strategy=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0UY5 LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C781440UeJ() {
        this(null, "DISCARD");
    }

    public C781440UeJ(C0UY5 c0uy5, String str) {
        this.LIZ = c0uy5;
        this.LIZIZ = str;
    }
}
