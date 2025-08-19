package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RiE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C707430RiE<T> {
    public final List<T> LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C707430RiE)) {
            return false;
        }
        C707430RiE c707430RiE = (C707430RiE) obj;
        return Intrinsics.areEqual(this.LIZ, c707430RiE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c707430RiE.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        T t2 = this.LIZIZ;
        return iHashCode + (t2 == null ? 0 : t2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SlideHandleResult(showList=");
        sb.append(this.LIZ);
        sb.append(", defaultSelectModel=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C707430RiE(List<? extends T> showList, T t2) {
        Intrinsics.checkNotNullParameter(showList, "showList");
        this.LIZ = showList;
        this.LIZIZ = t2;
    }
}
