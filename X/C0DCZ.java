package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DCZ, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DCZ {
    public final Boolean LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DCZ)) {
            return false;
        }
        C0DCZ c0dcz = (C0DCZ) obj;
        return Intrinsics.areEqual(this.LIZ, c0dcz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dcz.LIZIZ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AppointModel(isAppoint=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DCZ() {
        this(null, null);
    }

    public C0DCZ(Boolean bool, String str) {
        this.LIZ = bool;
        this.LIZIZ = str;
    }
}
