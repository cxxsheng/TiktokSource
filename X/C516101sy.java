package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01sy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C516101sy {
    public final String LIZ;
    public final Integer LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C516101sy)) {
            return false;
        }
        C516101sy c516101sy = (C516101sy) obj;
        return Intrinsics.areEqual(this.LIZ, c516101sy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c516101sy.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TabAnchorInfo(anchorTag=");
        sb.append(this.LIZ);
        sb.append(", anchorIndex=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C516101sy() {
        this(null, null);
    }

    public C516101sy(String str, Integer num) {
        this.LIZ = str;
        this.LIZIZ = num;
    }
}
