package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Zkb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C912740Zkb extends AbstractC912750Zkc {
    public final String LIZ;
    public final Object LIZIZ;

    public C912740Zkb() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C912740Zkb)) {
            return false;
        }
        C912740Zkb c912740Zkb = (C912740Zkb) obj;
        return Intrinsics.areEqual(this.LIZ, c912740Zkb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c912740Zkb.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Object obj = this.LIZIZ;
        return iHashCode + (obj == null ? 0 : obj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Success(message=");
        sb.append(this.LIZ);
        sb.append(", data=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C912740Zkb(String message, int i) {
        message = (i & 1) != 0 ? "" : message;
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = message;
        this.LIZIZ = null;
    }
}
