package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SeJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C730480SeJ {
    public final Boolean LIZ;
    public final float LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C730480SeJ)) {
            return false;
        }
        C730480SeJ c730480SeJ = (C730480SeJ) obj;
        return Intrinsics.areEqual(this.LIZ, c730480SeJ.LIZ) && Float.compare(this.LIZIZ, c730480SeJ.LIZIZ) == 0 && this.LIZJ == c730480SeJ.LIZJ && this.LIZLLL == c730480SeJ.LIZLLL;
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        return ((((((bool == null ? 0 : bool.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterState(enter=");
        sb.append(this.LIZ);
        sb.append(", enterRatio=");
        sb.append(this.LIZIZ);
        sb.append(", showGuide=");
        sb.append(this.LIZJ);
        sb.append(", animeSlide=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C730480SeJ(Boolean bool, boolean z, boolean z2, float f) {
        this.LIZ = bool;
        this.LIZIZ = f;
        this.LIZJ = z;
        this.LIZLLL = z2;
    }

    public static C730480SeJ LIZ(C730480SeJ c730480SeJ, Boolean bool, float f, int i) {
        boolean z;
        if ((i & 1) != 0) {
            bool = c730480SeJ.LIZ;
        }
        if ((i & 2) != 0) {
            f = c730480SeJ.LIZIZ;
        }
        boolean z2 = false;
        if ((i & 4) != 0) {
            z = c730480SeJ.LIZJ;
        } else {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = c730480SeJ.LIZLLL;
        }
        c730480SeJ.getClass();
        return new C730480SeJ(bool, z, z2, f);
    }
}
