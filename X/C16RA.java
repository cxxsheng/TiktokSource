package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16RA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16RA {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final C16RC LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16RA)) {
            return false;
        }
        C16RA c16ra = (C16RA) obj;
        return this.LIZ == c16ra.LIZ && this.LIZIZ == c16ra.LIZIZ && this.LIZJ == c16ra.LIZJ && Intrinsics.areEqual(this.LIZLLL, c16ra.LIZLLL);
    }

    public final int hashCode() {
        int i = (((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        C16RC c16rc = this.LIZLLL;
        return i + (c16rc == null ? 0 : c16rc.hashCode());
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

    public C16RA(boolean z, boolean z2, int i, C16RC c16rc) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = c16rc;
    }
}
