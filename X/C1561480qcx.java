package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561480qcx {
    public final int LIZ;
    public final String LIZIZ;
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1561480qcx)) {
            return false;
        }
        C1561480qcx c1561480qcx = (C1561480qcx) obj;
        return this.LIZ == c1561480qcx.LIZ && Intrinsics.areEqual(this.LIZIZ, c1561480qcx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1561480qcx.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdHybridInteractionPreloadResult(canvasType=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(", path=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1561480qcx() {
        this(-1, null, null);
    }

    public C1561480qcx(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
