package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YIO, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YIO {
    public final int LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0YIO)) {
            return false;
        }
        C0YIO c0yio = (C0YIO) obj;
        return this.LIZ == c0yio.LIZ && Intrinsics.areEqual(this.LIZIZ, c0yio.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HorizontalEnterInfo(offset=");
        sb.append(this.LIZ);
        sb.append(", awemeId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0YIO() {
        this(0, null);
    }

    public C0YIO(int i, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
    }
}
