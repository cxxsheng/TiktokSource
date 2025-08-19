package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16R9, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16R9 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final C16RB LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16R9)) {
            return false;
        }
        C16R9 c16r9 = (C16R9) obj;
        return this.LIZ == c16r9.LIZ && this.LIZIZ == c16r9.LIZIZ && this.LIZJ == c16r9.LIZJ && Intrinsics.areEqual(this.LIZLLL, c16r9.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        C16RB c16rb = this.LIZLLL;
        return i + (c16rb == null ? 0 : c16rb.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CollectResult(success=");
        sb.append(this.LIZ);
        sb.append(", toCollect=");
        sb.append(this.LIZIZ);
        sb.append(", from=");
        sb.append(this.LIZJ);
        sb.append(", originResponse=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C16R9(boolean z, boolean z2, int i, C16RB c16rb) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = c16rb;
    }
}
