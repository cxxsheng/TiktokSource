package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JkO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C504930JkO {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C504930JkO)) {
            return false;
        }
        C504930JkO c504930JkO = (C504930JkO) obj;
        return this.LIZ == c504930JkO.LIZ && Intrinsics.areEqual(this.LIZIZ, c504930JkO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c504930JkO.LIZJ);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EstablishedRelationsChangeEvent(changeAll=");
        sb.append(this.LIZ);
        sb.append(", conversationId=");
        sb.append(this.LIZIZ);
        sb.append(", source=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C504930JkO() {
        this(true, null, "coldStart");
    }

    public C504930JkO(boolean z, String str, String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = source;
    }
}
