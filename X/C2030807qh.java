package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2030807qh {

    @SerializedName("data")
    public final C1578440r4J LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C2030807qh) && Intrinsics.areEqual(this.LIZ, ((C2030807qh) obj).LIZ);
    }

    public final int hashCode() {
        C1578440r4J c1578440r4J = this.LIZ;
        if (c1578440r4J == null) {
            return 0;
        }
        return c1578440r4J.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NormalResult(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2030807qh(C1578440r4J c1578440r4J) {
        this.LIZ = c1578440r4J;
    }
}
