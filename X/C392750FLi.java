package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Function;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FLi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C392750FLi<T extends Function<? extends Boolean>> {
    public final String LIZ;
    public final T LIZIZ;

    public final int hashCode() {
        int iHashCode;
        String str = this.LIZ;
        int iHashCode2 = 0;
        if (str != null) {
            iHashCode = str.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        T t2 = this.LIZIZ;
        if (t2 != null) {
            iHashCode2 = t2.hashCode();
        }
        return i + iHashCode2;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccessibilityAction(label=");
        sb.append(this.LIZ);
        sb.append(", action=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C392750FLi)) {
            return false;
        }
        C392750FLi c392750FLi = (C392750FLi) obj;
        if (Intrinsics.areEqual(this.LIZ, c392750FLi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c392750FLi.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C392750FLi(String str, T t2) {
        this.LIZ = str;
        this.LIZIZ = t2;
    }
}
