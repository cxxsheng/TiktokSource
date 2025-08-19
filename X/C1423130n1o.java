package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0n1o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423130n1o {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1423130n1o)) {
            return false;
        }
        C1423130n1o c1423130n1o = (C1423130n1o) obj;
        return this.LIZ == c1423130n1o.LIZ && Intrinsics.areEqual(this.LIZIZ, c1423130n1o.LIZIZ) && this.LIZJ == c1423130n1o.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1423130n1o.LIZLLL) && Intrinsics.areEqual(this.LJ, c1423130n1o.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31;
        String str = this.LIZLLL;
        return ((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MagicGestureActivityEvent(status=");
        sb.append(this.LIZ);
        sb.append(", effectId=");
        sb.append(this.LIZIZ);
        sb.append(", actionType=");
        sb.append(this.LIZJ);
        sb.append(", actionSchema=");
        sb.append(this.LIZLLL);
        sb.append(", bizId=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1423130n1o(int i, String effectId, int i2, String str, String bizId) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        Intrinsics.checkNotNullParameter(bizId, "bizId");
        this.LIZ = i;
        this.LIZIZ = effectId;
        this.LIZJ = i2;
        this.LIZLLL = str;
        this.LJ = bizId;
    }
}
