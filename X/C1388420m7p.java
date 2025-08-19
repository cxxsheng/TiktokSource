package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0m7p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1388420m7p {
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1388420m7p)) {
            return false;
        }
        C1388420m7p c1388420m7p = (C1388420m7p) obj;
        return Intrinsics.areEqual(this.LIZ, c1388420m7p.LIZ) && Float.compare(this.LIZIZ, c1388420m7p.LIZIZ) == 0 && Float.compare(this.LIZJ, c1388420m7p.LIZJ) == 0 && this.LIZLLL == c1388420m7p.LIZLLL && this.LJ == c1388420m7p.LJ && Intrinsics.areEqual(this.LJFF, c1388420m7p.LJFF);
    }

    public final int hashCode() {
        int iHashCode = ((((((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31;
        String str = this.LJFF;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InfoSticker(effectId=");
        sb.append(this.LIZ);
        sb.append(", x=");
        sb.append(this.LIZIZ);
        sb.append(", y=");
        sb.append(this.LIZJ);
        sb.append(", startMillis=");
        sb.append(this.LIZLLL);
        sb.append(", endMillis=");
        sb.append(this.LJ);
        sb.append(", uuid=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1388420m7p(String effectId, float f, float f2, int i, int i2) {
        Intrinsics.checkNotNullParameter(effectId, "effectId");
        this.LIZ = effectId;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = null;
    }
}
