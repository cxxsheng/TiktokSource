package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUL, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUL {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUL)) {
            return false;
        }
        C0UUL c0uul = (C0UUL) obj;
        return Intrinsics.areEqual(this.LIZ, c0uul.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0uul.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommerceCommentEvent(aid=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUL() {
        this(null, null);
    }

    public C0UUL(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
