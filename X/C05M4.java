package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05M4, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05M4 {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05M4)) {
            return false;
        }
        C05M4 c05m4 = (C05M4) obj;
        return Intrinsics.areEqual(this.LIZ, c05m4.LIZ) && this.LIZIZ == c05m4.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcludeTitle(title=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05M4(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
