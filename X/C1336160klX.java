package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0klX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1336160klX {
    public final String LIZ;
    public final boolean LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1336160klX)) {
            return false;
        }
        C1336160klX c1336160klX = (C1336160klX) obj;
        return Intrinsics.areEqual(this.LIZ, c1336160klX.LIZ) && this.LIZIZ == c1336160klX.LIZIZ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestCollectEvent(id=");
        sb.append(this.LIZ);
        sb.append(", isCollected=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1336160klX(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
