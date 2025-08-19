package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.069j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C16032069j {
    public final String LIZ;
    public C067R<C061V> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16032069j)) {
            return false;
        }
        C16032069j c16032069j = (C16032069j) obj;
        return Intrinsics.areEqual(this.LIZ, c16032069j.LIZ) && Intrinsics.areEqual(this.LIZIZ, c16032069j.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C067R<C061V> c067r = this.LIZIZ;
        return iHashCode + (c067r == null ? 0 : c067r.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ListenerItem(key=");
        sb.append(this.LIZ);
        sb.append(", value=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16032069j() {
        this("", null);
    }

    public C16032069j(String key, C067R<C061V> c067r) {
        Intrinsics.checkNotNullParameter(key, "key");
        this.LIZ = key;
        this.LIZIZ = c067r;
    }
}
