package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVM, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVM {
    public final Integer LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVM)) {
            return false;
        }
        C0CVM c0cvm = (C0CVM) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0cvm.LIZIZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContentStyle(customTagTextColor=");
        sb.append(this.LIZ);
        sb.append(", customTagBackgroundColor=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVM(Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
    }
}
