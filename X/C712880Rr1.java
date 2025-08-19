package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rr1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C712880Rr1 {
    public String LIZ;
    public String LIZIZ;
    public String LIZJ;
    public float LIZLLL;
    public String LJ;
    public final boolean LJFF;

    public C712880Rr1() {
        this(null, null, false, null, 0.0f, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C712880Rr1)) {
            return false;
        }
        C712880Rr1 c712880Rr1 = (C712880Rr1) obj;
        return Intrinsics.areEqual(this.LIZ, c712880Rr1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c712880Rr1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c712880Rr1.LIZJ) && Float.compare(this.LIZLLL, c712880Rr1.LIZLLL) == 0 && Intrinsics.areEqual(this.LJ, c712880Rr1.LJ) && this.LJFF == c712880Rr1.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31;
        String str4 = this.LJ;
        return ((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + (this.LJFF ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AdjustmentNode(name=");
        sb.append(this.LIZ);
        sb.append(", filterId=");
        sb.append(this.LIZIZ);
        sb.append(", resourcePath=");
        sb.append(this.LIZJ);
        sb.append(", intensity=");
        sb.append(this.LIZLLL);
        sb.append(", slotId=");
        sb.append(this.LJ);
        sb.append(", inMainTrack=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C712880Rr1(String str, String str2, boolean z, String str3, float f, int i) {
        str = (i & 1) != 0 ? null : str;
        str2 = (i & 2) != 0 ? null : str2;
        str3 = (i & 4) != 0 ? null : str3;
        f = (i & 8) != 0 ? 0.0f : f;
        z = (i & 32) != 0 ? true : z;
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = f;
        this.LJ = null;
        this.LJFF = z;
    }
}
