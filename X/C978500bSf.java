package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bSf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C978500bSf {
    public final boolean LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C978500bSf)) {
            return false;
        }
        C978500bSf c978500bSf = (C978500bSf) obj;
        return this.LIZ == c978500bSf.LIZ && this.LIZIZ == c978500bSf.LIZIZ && Intrinsics.areEqual(this.LIZJ, c978500bSf.LIZJ);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        return i + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AroundInfo(isRight=");
        sb.append(this.LIZ);
        sb.append(", sideItemIndex=");
        sb.append(this.LIZIZ);
        sb.append(", bottomItemIndex=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C978500bSf(int i, boolean z, Integer num) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = num;
    }
}
