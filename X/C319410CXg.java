package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CXg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319410CXg {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319410CXg)) {
            return false;
        }
        C319410CXg c319410CXg = (C319410CXg) obj;
        return this.LIZ == c319410CXg.LIZ && Intrinsics.areEqual(this.LIZIZ, c319410CXg.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StickerTabInfo(index=");
        sb.append(this.LIZ);
        sb.append(", name=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319410CXg() {
        this(-1, null);
    }

    public C319410CXg(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
