package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1824650xTQ {

    @SerializedName("callee")
    public final C1827570xY8 LIZ;

    @SerializedName("caller")
    public final C1827570xY8 LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1824650xTQ)) {
            return false;
        }
        C1824650xTQ c1824650xTQ = (C1824650xTQ) obj;
        return Intrinsics.areEqual(this.LIZ, c1824650xTQ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1824650xTQ.LIZIZ);
    }

    public final int hashCode() {
        C1827570xY8 c1827570xY8 = this.LIZ;
        int iHashCode = (c1827570xY8 == null ? 0 : c1827570xY8.hashCode()) * 31;
        C1827570xY8 c1827570xY82 = this.LIZIZ;
        return iHashCode + (c1827570xY82 != null ? c1827570xY82.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BusyDialogs(callee=");
        sb.append(this.LIZ);
        sb.append(", caller=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1827570xY8 LIZ() {
        return this.LIZ;
    }

    public final C1827570xY8 LIZIZ() {
        return this.LIZIZ;
    }

    public C1824650xTQ(C1827570xY8 c1827570xY8, C1827570xY8 c1827570xY82) {
        this.LIZ = c1827570xY8;
        this.LIZIZ = c1827570xY82;
    }
}
