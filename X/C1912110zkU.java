package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zkU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1912110zkU {
    public static final /* synthetic */ int LIZJ = 0;
    public final int LIZ;
    public final String LIZIZ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1912110zkU)) {
            return false;
        }
        C1912110zkU c1912110zkU = (C1912110zkU) obj;
        return this.LIZ == c1912110zkU.LIZ && Intrinsics.areEqual(this.LIZIZ, c1912110zkU.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return i + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DitoNodeOpResp(state=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1912110zkU(int i) {
        this.LIZ = i;
    }
}
