package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FCh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390400FCh extends AbstractC390430FCk {
    public final float LIZ;
    public final float LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final InterfaceC369410ETo LJ;

    public final int hashCode() {
        int iHashCode;
        int iFloatToIntBits = ((((((Float.floatToIntBits(this.LIZ) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        InterfaceC369410ETo interfaceC369410ETo = this.LJ;
        if (interfaceC369410ETo != null) {
            iHashCode = interfaceC369410ETo.hashCode();
        } else {
            iHashCode = 0;
        }
        return iFloatToIntBits + iHashCode;
    }

    public final String toString() {
        boolean z;
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Stroke(width=");
        sb.append(this.LIZ);
        sb.append(", miter=");
        sb.append(this.LIZIZ);
        sb.append(", cap=");
        int i = this.LIZJ;
        if (i == 0) {
            z = true;
        } else {
            z = false;
        }
        String str2 = "Unknown";
        if (z) {
            str = "Butt";
        } else if (i == 1) {
            str = "Round";
        } else if (i != 2) {
            str = "Unknown";
        } else {
            str = "Square";
        }
        sb.append((Object) str);
        sb.append(", join=");
        int i2 = this.LIZLLL;
        if (i2 == 0) {
            str2 = "Miter";
        } else if (i2 == 1) {
            str2 = "Round";
        } else if (i2 == 2) {
            str2 = "Bevel";
        }
        sb.append((Object) str2);
        sb.append(", pathEffect=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C390400FCh)) {
            return false;
        }
        C390400FCh c390400FCh = (C390400FCh) obj;
        if (this.LIZ == c390400FCh.LIZ && this.LIZIZ == c390400FCh.LIZIZ && this.LIZJ == c390400FCh.LIZJ && this.LIZLLL == c390400FCh.LIZLLL && Intrinsics.areEqual(this.LJ, c390400FCh.LJ)) {
            return true;
        }
        return false;
    }

    public C390400FCh(float f, float f2, int i, int i2, int i3) {
        f = (i3 & 1) != 0 ? 0.0f : f;
        f2 = (i3 & 2) != 0 ? 4.0f : f2;
        i = (i3 & 4) != 0 ? 0 : i;
        i2 = (i3 & 8) != 0 ? 0 : i2;
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = null;
    }
}
