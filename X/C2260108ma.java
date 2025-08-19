package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2260108ma {
    public final CharSequence LIZ;
    public final CharSequence LIZIZ;

    public C2260108ma() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2260108ma)) {
            return false;
        }
        C2260108ma c2260108ma = (C2260108ma) obj;
        return Intrinsics.areEqual(this.LIZ, c2260108ma.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2260108ma.LIZIZ);
    }

    public final int hashCode() {
        CharSequence charSequence = this.LIZ;
        int iHashCode = (charSequence == null ? 0 : charSequence.hashCode()) * 31;
        CharSequence charSequence2 = this.LIZIZ;
        return iHashCode + (charSequence2 != null ? charSequence2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshTextConfig(pullText=");
        sb.append((Object) this.LIZ);
        sb.append(", loadingText=");
        sb.append((Object) this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2260108ma(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
    }
}
