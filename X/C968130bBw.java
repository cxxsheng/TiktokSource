package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968130bBw {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968130bBw)) {
            return false;
        }
        C968130bBw c968130bBw = (C968130bBw) obj;
        return Intrinsics.areEqual(this.LIZ, c968130bBw.LIZ) && this.LIZIZ == c968130bBw.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockCommonStatus(uid=");
        sb.append(this.LIZ);
        sb.append(", status=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968130bBw() {
        this(null, 0);
    }

    public C968130bBw(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
