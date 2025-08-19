package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Evo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2301331Evo {
    public static C2301331Evo LJ;
    public int LIZ;
    public int LIZIZ;
    public float LIZJ;
    public String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2301331Evo)) {
            return false;
        }
        C2301331Evo c2301331Evo = (C2301331Evo) obj;
        return this.LIZ == c2301331Evo.LIZ && this.LIZIZ == c2301331Evo.LIZIZ && Float.compare(this.LIZJ, c2301331Evo.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c2301331Evo.LIZLLL);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((((this.LIZ * 31) + this.LIZIZ) * 31) + Float.floatToIntBits(this.LIZJ)) * 31;
        String str = this.LIZLLL;
        return iFloatToIntBits + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECommerceIMCompileInfoEvent(type=");
        sb.append(this.LIZ);
        sb.append(", ext=");
        sb.append(this.LIZIZ);
        sb.append(", f=");
        sb.append(this.LIZJ);
        sb.append(", msg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2301331Evo() {
        this(0, 0, 0.0f, null);
    }

    public C2301331Evo(int i, int i2, float f, String str) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = f;
        this.LIZLLL = str;
    }
}
