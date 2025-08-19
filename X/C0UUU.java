package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UUU, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UUU {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0UUU)) {
            return false;
        }
        C0UUU c0uuu = (C0UUU) obj;
        return this.LIZ == c0uuu.LIZ && Intrinsics.areEqual(this.LIZIZ, c0uuu.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FansGroupData(type=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0UUU() {
        this(-1, null);
    }

    public C0UUU(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
