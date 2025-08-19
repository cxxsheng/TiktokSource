package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11HN, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11HN {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11HN)) {
            return false;
        }
        C11HN c11hn = (C11HN) obj;
        return Intrinsics.areEqual(this.LIZ, c11hn.LIZ) && this.LIZIZ == c11hn.LIZIZ && this.LIZJ == c11hn.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextFormat(color=");
        sb.append(this.LIZ);
        sb.append(", begin=");
        sb.append(this.LIZIZ);
        sb.append(", length=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C11HN(String str, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
