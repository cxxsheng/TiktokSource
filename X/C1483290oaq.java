package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1483290oaq {
    public final String LIZ;
    public String LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public final boolean LJ;

    public C1483290oaq() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1483290oaq)) {
            return false;
        }
        C1483290oaq c1483290oaq = (C1483290oaq) obj;
        return Intrinsics.areEqual(this.LIZ, c1483290oaq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1483290oaq.LIZIZ) && this.LIZJ == c1483290oaq.LIZJ && this.LIZLLL == c1483290oaq.LIZLLL && this.LJ == c1483290oaq.LJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31) + (this.LJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DeviceInfo(carrier=");
        sb.append(this.LIZ);
        sb.append(", deviceId=");
        sb.append(this.LIZIZ);
        sb.append(", isPad=");
        sb.append(this.LIZJ);
        sb.append(", isFoldScreen=");
        sb.append(this.LIZLLL);
        sb.append(", isDigHoleScreen=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1483290oaq(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = false;
    }
}
