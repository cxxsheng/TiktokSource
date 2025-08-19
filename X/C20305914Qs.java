package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14Qs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20305914Qs {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20305914Qs)) {
            return false;
        }
        C20305914Qs c20305914Qs = (C20305914Qs) obj;
        return this.LIZ == c20305914Qs.LIZ && this.LIZIZ == c20305914Qs.LIZIZ && this.LIZJ == c20305914Qs.LIZJ && Intrinsics.areEqual(this.LIZLLL, c20305914Qs.LIZLLL);
    }

    public final int hashCode() {
        int i = ((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        Integer num = this.LIZLLL;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaddingParams(leftPadding=");
        sb.append(this.LIZ);
        sb.append(", topPadding=");
        sb.append(this.LIZIZ);
        sb.append(", rightPadding=");
        sb.append(this.LIZJ);
        sb.append(", bottomPadding=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20305914Qs(int i, int i2, Integer num, int i3) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = num;
    }
}
