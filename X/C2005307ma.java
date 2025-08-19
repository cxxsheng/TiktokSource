package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07ma, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2005307ma {
    public final Pair<Integer, String> LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2005307ma)) {
            return false;
        }
        C2005307ma c2005307ma = (C2005307ma) obj;
        return Intrinsics.areEqual(this.LIZ, c2005307ma.LIZ) && this.LIZIZ == c2005307ma.LIZIZ;
    }

    public final int hashCode() {
        Pair<Integer, String> pair = this.LIZ;
        return ((pair == null ? 0 : pair.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NetStartInfo(tabPair=");
        sb.append(this.LIZ);
        sb.append(", usePreLoad=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2005307ma() {
        this(false, new Pair(-1, ""));
    }

    public C2005307ma(boolean z, Pair pair) {
        this.LIZ = pair;
        this.LIZIZ = z;
    }
}
