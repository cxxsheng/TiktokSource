package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IPG, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IPG<T> {

    @SerializedName("value")
    public final T LIZ;

    @SerializedName("required")
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0IPG)) {
            return false;
        }
        C0IPG c0ipg = (C0IPG) obj;
        return Intrinsics.areEqual(this.LIZ, c0ipg.LIZ) && this.LIZIZ == c0ipg.LIZIZ;
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        return ((t2 == null ? 0 : t2.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CrossTalkMappingField(value=");
        sb.append(this.LIZ);
        sb.append(", require=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZIZ;
    }

    public final T LIZIZ() {
        return this.LIZ;
    }

    public C0IPG() {
        this(null, false);
    }

    public C0IPG(T t2, boolean z) {
        this.LIZ = t2;
        this.LIZIZ = z;
    }
}
