package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i0R, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1230080i0R {
    public final String LIZ;
    public String LIZIZ;

    public C1230080i0R() {
        this(null, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1230080i0R)) {
            return false;
        }
        C1230080i0R c1230080i0R = (C1230080i0R) obj;
        return Intrinsics.areEqual(this.LIZ, c1230080i0R.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1230080i0R.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2PageExitParams(nextPage=");
        sb.append(this.LIZ);
        sb.append(", exitMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1230080i0R(String str, int i) {
        str = (i & 2) != 0 ? null : str;
        this.LIZ = null;
        this.LIZIZ = str;
    }
}
