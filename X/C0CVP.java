package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CVP, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CVP {
    public final String LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CVP)) {
            return false;
        }
        C0CVP c0cvp = (C0CVP) obj;
        return Intrinsics.areEqual(this.LIZ, c0cvp.LIZ) && this.LIZIZ == c0cvp.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabKitPrefetchMatchResult(requestId=");
        sb.append(this.LIZ);
        sb.append(", matchStatus=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CVP() {
        this(null, 0);
    }

    public C0CVP(String str, int i) {
        this.LIZ = str;
        this.LIZIZ = i;
    }
}
